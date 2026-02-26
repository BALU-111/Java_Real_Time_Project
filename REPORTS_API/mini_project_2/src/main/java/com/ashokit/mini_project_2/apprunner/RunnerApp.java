package com.ashokit.mini_project_2.apprunner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.ashokit.mini_project_2.entity.Reports;
import com.ashokit.mini_project_2.repo.ReportRepo;
@Component
public class RunnerApp implements ApplicationRunner {

	
	
	
	@Autowired
	private ReportRepo reportrepo;
	@Override
	public void run(ApplicationArguments args) throws Exception {
	
		Reports reports=new Reports();
		reports.setId(1);
		reports.setName("balaji");
		reports.setMobilenumber(1234567890);
		reports.setEmail("bojjabalaji2@gmail.com");
		reports.setGender("Male");
		reports.setPlanname("SNAP");
		reports.setPlanstatus("Approved");
		reports.setSsn((long) 724758);
		reportrepo.save(reports);
		
		Reports report1 = new Reports();
		report1.setId(2);
		report1.setName("namebalaji");
        report1.setMobilenumber(1234567810);		
        report1.setEmail("bojjabalaji2@gmail.com");
        report1.setGender("FEMALE");
        report1.setPlanname("Medicaid");
        report1.setPlanstatus("closed");
        report1.setSsn((long)132536);
        reportrepo.save(report1);
        
        Reports report2 = new Reports();
        report2.setId(3);
        report2.setName("balaji");
        report2.setMobilenumber(1234567888);
        report2.setEmail("bojjabalaji2@gmail.com");
        report2.setGender("MALE");
        report2.setPlanname("SNAP");
        report2.setPlanstatus("Approved");
        report2.setSsn((long)1234568);	
        reportrepo.save(report2);
        
        Reports report3 = new Reports();
        report3.setId(4);
        report3.setName("blaji");
        report3.setMobilenumber(1235673673);
        report3.setEmail("bojjabalaji2@gmail.com");
        report3.setGender("MALE");
        report3.setPlanname("MEDICAID");
        report3.setPlanstatus("Closed");
        report3.setSsn((long)12345);
        reportrepo.save(report3);
        
        Reports report4 = new Reports();
        report4.setId(5);
        report4.setName("balaji");
        report4.setMobilenumber(1234567890);
        report4.setEmail("bojjabaaji2@gmail.com");
        report4.setGender("FEMALE");
        report4.setPlanname("SNAP");
        report4.setPlanstatus("Approved");
        report4.setSsn((long)12345);
        reportrepo.save(report4);
		
	}

}
