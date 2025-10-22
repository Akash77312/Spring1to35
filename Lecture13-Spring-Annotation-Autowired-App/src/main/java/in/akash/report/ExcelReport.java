package in.akash.report;
import org.springframework.stereotype.Component;

@Component
public class ExcelReport implements IReport	{
	public void generateReport() {
		System.out.println("Excel Generating Report...");
	}
}
