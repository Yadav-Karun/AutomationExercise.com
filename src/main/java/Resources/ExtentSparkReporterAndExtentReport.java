package Resources;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentSparkReporterAndExtentReport {
	public static ExtentReports extentReports;

	public static ExtentReports getReportObject() {
		String reportPath = System.getProperty("user.dir") + File.separator + "screenshot" + File.separator
				+ "AutomationExercise.html";

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
		sparkReporter.config().setReportName("AutomationExercise Report");
		sparkReporter.config().setDocumentTitle("AutomationExercise Report");

		extentReports = new ExtentReports();
		extentReports.attachReporter(sparkReporter);
		extentReports.setSystemInfo("Tester", "Karun Yadav");

		String windowsTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
		extentReports.setSystemInfo("Execution Time (Windows)", windowsTime);
		return extentReports;
	}
}
