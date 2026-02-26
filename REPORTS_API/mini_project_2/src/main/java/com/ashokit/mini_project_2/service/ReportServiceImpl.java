package com.ashokit.mini_project_2.service;

import java.awt.Color;


import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.ashokit.mini_project_2.entity.Reports;
import com.ashokit.mini_project_2.repo.ReportRepo;
import com.ashokit.mini_project_2.searchrequest.SearchRequest;
import com.ashokit.mini_project_2.searchresponse.SearchResponse;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class ReportServiceImpl implements ReportService {
	@Autowired
	ReportRepo reportrepo;

	@Override
	public List<String> uniquePlanNames() {
//     List<String> byPlanName = reportrepo.findByPlanName();
//		return byPlanName;
		return reportrepo.findByPlanName();
	}

	@Override
	public List<String> uniquePlanStatus() {
//     List<String> byPlanName = reportrepo.findByPlanStatus();
//		return byPlanName;
		return reportrepo.findByPlanStatus();
	}

	@Override
	public List<SearchResponse> searchRequest(SearchRequest request) {
		List<SearchResponse> searchresponse = new ArrayList<>();
		Reports reports = new Reports();
		String planName = request.getPlanName();
		if (planName != null && !planName.equals("")) {// here !=planname.equals is written because string may return
														// empty values also
			reports.setPlanname(planName);
		}
		String planStatus = request.getPlanStatus();
		if (planStatus != null && !planStatus.equals("")) {
			reports.setPlanstatus(planStatus);
		}
		LocalDate startDate = request.getStartDate();
		if (startDate != null) {
			reports.setStartdate(startDate);
		}
		LocalDate endDate = request.getEndDate();
		if (endDate != null) {
			reports.setEnddate(endDate);
		}

		Example<Reports> example = Example.of(reports);
		List<Reports> entities = reportrepo.findAll(example);
		SearchResponse response = new SearchResponse();
		entities.forEach(entity -> {
			BeanUtils.copyProperties(entity, response);
			searchresponse.add(response);
		});

		return searchresponse;
	}

	@Override
	public void generateExcel(HttpServletResponse response) throws Exception {
		List<Reports> all = reportrepo.findAll();
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFSheet sheet = workbook.createSheet();
		HSSFRow headerrow = sheet.createRow(0);
		headerrow.createCell(0).setCellValue("S.NO");
		headerrow.createCell(1).setCellValue("NAME");
		headerrow.createCell(2).setCellValue("EMAIL");
		headerrow.createCell(3).setCellValue("MOBILE NUMBER");
		headerrow.createCell(4).setCellValue("GENDER");
		headerrow.createCell(5).setCellValue("SSN");

		int i = 1;
		for (Reports entity : all) {
			HSSFRow datarow = sheet.createRow(i);
			datarow.createCell(0).setCellValue(entity.getId());
			datarow.createCell(1).setCellValue(entity.getName());
			datarow.createCell(2).setCellValue(entity.getEmail());
			datarow.createCell(3).setCellValue(entity.getMobilenumber());
			datarow.createCell(4).setCellValue(entity.getGender());
			datarow.createCell(5).setCellValue(entity.getSsn());
			i++;
		}
		
		ServletOutputStream outputStream = response.getOutputStream();// to send binary data to client
		workbook.write(outputStream);// we use it to convert text into binary by apache poi and give it to
										// outputstream
		workbook.close();
		outputStream.close();

	}

	@Override
	public void generatePdf(HttpServletResponse response) throws Exception {
		List<Reports> all = reportrepo.findAll();

		Document document = new Document(PageSize.A4);
		PdfWriter.getInstance(document, response.getOutputStream());// here the apche poi converts text into bytes and
																	// that data is sent to browser by outputstream
		document.open();

		Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
		font.setSize(18);
		font.setColor(Color.BLUE);

		Paragraph p = new Paragraph("REPORT DETAILS", font);
		p.setAlignment(Paragraph.ALIGN_CENTER);

		document.add(p);

		PdfPTable table = new PdfPTable(5);
		table.setWidthPercentage(100f);
		table.setWidths(new float[] { 1.5f, 3.5f, 3.0f, 3.0f, 1.5f });
		table.setSpacingBefore(10);// it is for space between pdf top border and pdf table

		PdfPCell cell = new PdfPCell();
		cell.setBackgroundColor(Color.BLUE);
		cell.setPadding(5);// it is for the space between cell border and cell content

		font = FontFactory.getFont(FontFactory.HELVETICA);
		font.setColor(Color.WHITE);

		cell.setPhrase(new Phrase("NAME", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("E-MAIL", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("PHNO", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("GENDER", font));
		table.addCell(cell);
		cell.setPhrase(new Phrase("SSN", font));
		table.addCell(cell);

		for (Reports reports : all) {// here we dont need to specify row numbers because when i specify columns the
										// cells will be created when cells created the rows will be created
										// automatically when i add cells sequentially
			table.addCell(reports.getName());
			table.addCell(reports.getEmail());
			table.addCell(String.valueOf(reports.getMobilenumber()));
			table.addCell(reports.getGender());
			table.addCell(String.valueOf(reports.getSsn()));// every value must be converted to string if not it is
															// string

		}
		document.add(table);
		document.close();

	}

}
