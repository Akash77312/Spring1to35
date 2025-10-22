package in.akash.report;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class pdfReport implements IReport{
	public void generateReport() {
		System.out.println("pdf generating ...");
	}
}
