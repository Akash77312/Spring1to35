package in.akash.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import in.akash.config.AppConfig;
import in.akash.report.IReport;

@Service
public class reportService {

    private final AppConfig appConfig;
	
	@Autowired
	private IReport report;

    reportService(AppConfig appConfig) {
        this.appConfig = appConfig;
    }
	
	public void generate() {
		System.out.println("Injected :: "+report.getClass().getName());
		report.generateReport();  
	}
	
}
