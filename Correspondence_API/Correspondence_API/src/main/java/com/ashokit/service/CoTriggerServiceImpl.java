package com.ashokit.service;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.binding.CoResponse;
import com.ashokit.entity.CitizenAppEntity;
import com.ashokit.entity.CoTriggerEntity;
import com.ashokit.entity.DcCases_Entity;
import com.ashokit.entity.EligDtlsEntity;
import com.ashokit.repo.CitizenAppRepository;
import com.ashokit.repo.CoTriggerRepository;
import com.ashokit.repo.Dc_Cases_Repo;
import com.ashokit.repo.EligDtlsRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class CoTriggerServiceImpl implements CoTriggersService {

	@Autowired
	private CoTriggerRepository coRepo;
	@Autowired
	private EligDtlsRepository eligDtlsRepo;
	@Autowired
	private Dc_Cases_Repo dcCaseRepo;
	@Autowired
	private CitizenAppRepository citizenRepo;
	@Autowired
	private com.ashokit.util.EmailUtils email;

	@Override
	public CoResponse processPendingTriggers() throws Exception {
		CoResponse response = new CoResponse();
		List<CoTriggerEntity> pendingTrigs = coRepo.findByTrgStatus("pending");
		response.setTotalTriggers(Long.valueOf(pendingTrigs.size()));
		for (CoTriggerEntity entity : pendingTrigs) {
			EligDtlsEntity eligDtlsEntity = eligDtlsRepo.findByCaseNum(entity.getCaseNum());
			CitizenAppEntity citizenAppEntity = null;

			Optional<DcCases_Entity> byId = dcCaseRepo.findById(entity.getCaseNum());
			if (byId.isPresent()) {
				DcCases_Entity dcCases_Entity = byId.get();
				Integer appId = dcCases_Entity.getAppId();
				Optional<CitizenAppEntity> appEntity = citizenRepo.findById(appId);
				if (appEntity.isPresent()) {
					citizenAppEntity = appEntity.get();

				}
			}

			Long failed = 0l;
			Long success = 0l;

			try {
				generatePdf(eligDtlsEntity, citizenAppEntity);
				success++;
			} catch (Exception e) {
				e.printStackTrace();
				failed++;
			}
			response.setFailedTriggers(failed);
			response.setSuccTriggers(success);
		}
		return response;
	}

	private void generatePdf(EligDtlsEntity eligDtlsEntity, CitizenAppEntity citizenAppEntity) throws Exception {

		Document pdf = new Document(PageSize.A4);
		// FileOutputStream fos = new FileOutputStream(new
		// File(eligDtlsEntity.getCaseNum() + ".pdf"));
		File file = new File(eligDtlsEntity.getCaseNum() + ".pdf");
		FileOutputStream fos = null;
		try {
			fos = new FileOutputStream(file);
		} catch (Exception e) {
			e.printStackTrace();
		}
		PdfWriter.getInstance(pdf, fos);

		pdf.open();

		Font font = FontFactory.getFont(FontFactory.HELVETICA);
		font.setSize(18);
		font.setColor(Color.BLUE);

		Paragraph p = new Paragraph("Eligibility Report", font);
		p.setAlignment(Paragraph.ALIGN_CENTER);

		pdf.add(p);

		PdfPTable table = new PdfPTable(7);
		table.setWidthPercentage(100f);// its table width 100f means 100 percentage of page width
		table.setWidths(new float[] { 3.5f, 3.5f, 3.0f, 3.0f, 3.0f, 5.0f, 5.0f });// it is each columns width
																					// width for all columns if same
																					// width for all columns then this
																					// line of code is not required

		table.setSpacingBefore(10);

		PdfPCell cell = new PdfPCell();
		cell.setBackgroundColor(Color.BLUE);
		cell.setPadding(5);

		font = FontFactory.getFont(FontFactory.HELVETICA);
		font.setColor(Color.WHITE);
		cell.setPhrase(new Phrase("CITIZEN NAME", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("PLAN NAME", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("PLAN STATUS", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("PLAN START DATE", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("PLAN END DATE", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("BENEFIT AMOUNT", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("DENIALREASON", font));
		table.addCell(cell);

		table.addCell(eligDtlsEntity.getHolderName());
		table.addCell(eligDtlsEntity.getPlanName());
		table.addCell(eligDtlsEntity.getPlanStatus());
		table.addCell(String.valueOf(eligDtlsEntity.getStartDate()));
		table.addCell(String.valueOf(eligDtlsEntity.getEndDate()));
		table.addCell(String.valueOf(eligDtlsEntity.getBenefitAmount()));
		table.addCell(eligDtlsEntity.getDenialReason());

		pdf.add(table);
		pdf.close();
		String subject = "Eligibility Info";
		String body = "Eligibility Report";
		email.sendMail(subject, citizenAppEntity.getEmailId(), body, file);
		updateTrigger(eligDtlsEntity.getCaseNum(), file);
	}

	private void updateTrigger(Long caseNum, File file) throws Exception {
		CoTriggerEntity byCaseNum = coRepo.findByCaseNum(caseNum);
		byte[] arr = new byte[(byte) file.length()];
		FileInputStream fis = new FileInputStream(file);

		fis.read(arr);
		byCaseNum.setCoPdf(arr);
		byCaseNum.setTrgStatus("completed");
		coRepo.save(byCaseNum);
		fis.close();
	}
}
