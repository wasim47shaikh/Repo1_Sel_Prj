package extentReports;

import java.time.LocalDateTime;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LearnExtentReport {
	@Test
	public void createReport()
	{
		String timestamp=LocalDateTime.now().toString().replace(":","-");
		//step1
		ExtentSparkReporter spark=new ExtentSparkReporter("./HTML_reports/ExtentReport_"+timestamp+".html");
		//step2
		ExtentReports eReport=new ExtentReports();
		//step3
		eReport.attachReporter(spark);//attchReporter is a static  method
		//step4 provide method name and createTest is a non static method
		ExtentTest test=eReport.createTest("createReport");
		
		//step5
		test.log(Status.PASS, "Message added into report");
		//step6
		eReport.flush();
		
		
	}

}
