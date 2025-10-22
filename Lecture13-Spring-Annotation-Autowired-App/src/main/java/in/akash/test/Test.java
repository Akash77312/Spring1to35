package in.akash.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.akash.config.AppConfig;
import in.akash.service.reportService;

public class Test {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		reportService service = context.getBean(reportService.class);
		service.generate();
	}
}
