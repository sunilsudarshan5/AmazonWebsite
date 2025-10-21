package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtentReport {
	
	private static ExtentReports extent;
	
	public static ExtentReports getReport() {		
		if(extent == null) {
			String reportPath = System.getProperty("user.dir")+"/reports/HTMLReport/AmazonReport.html";		
			ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
			reporter.config().setReportName("Amazon Automation Test Result");
			reporter.config().setDocumentTitle("Test Execution Report");
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("QA Tester", "Sunil");
		}		
		return extent;
	}
}
