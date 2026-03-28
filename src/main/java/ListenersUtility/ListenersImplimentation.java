package ListenersUtility;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BaseTest.BaseClass;

public class ListenersImplimentation implements ITestListener, ISuiteListener {

	 public ExtentSparkReporter spark;//globelly declaired
	 public ExtentReports report;//globelly declaired
	 public ExtentTest test;//globelly declaired
	
	
	public void onStart(ISuite suite) {
		Date d = new Date();//date from java util
		String newdate = d.toString().replace(" ", "_").replace(":", "_");//converting date into string
		
		spark=new ExtentSparkReporter("./AdvanceReports/report_"+newdate+".html");//object created
		spark.config().setDocumentTitle("CRM Test Results");//configurating (arranging)
		spark.config().setReportName("CRM Reports");
		spark.config().setTheme(Theme.DARK);
		
		
		report= new ExtentReports();
		report.attachReporter(spark);//congif applied to report
		report.setSystemInfo("OS", "Windows10");
		
		Reporter.log("Report config",true);
	}

	public void onFinish(ISuite suite) {
		
		report.flush();//storing report
		Reporter.log("Report backup",true);
	}

	public void onTestStart(ITestResult result) {
		
	String testname = result.getMethod().getMethodName();//this 2 method help to find test which is started 
	test= report.createTest(testname);//testname pass in report
	
	test.log(Status.INFO,"==="+testname+"Execution START===");//status pass in report
	
	
		Reporter.log("==="+testname+"Execution STARTED===",true);
	}

	public void onTestSuccess(ITestResult result) {
       String testname = result.getMethod().getMethodName();
		
		
		test.log(Status.PASS,"==="+testname+"Execution SUCCESS===");
		
	}

	public void onTestFailure(ITestResult result) {
		
		String testname = result.getMethod().getMethodName();
		
		
		//taking screenshot
		Date d = new Date();//date from java util
		String newdate = d.toString().replace(" ", "_").replace(":", "_");//converting date into string
		
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		String temp = ts.getScreenshotAs(OutputType.BASE64);//screenshot save in BASE64 format
		test.addScreenCaptureFromBase64String(temp);//screen shot added in report
		
		
		test.log(Status.FAIL,"==="+testname+"Execution SUCCESS===");
	}

	public void onTestSkipped(ITestResult result) {
        String testname = result.getMethod().getMethodName();
		
        test.log(Status.SKIP,"==="+testname+"Execution SUCCESS===");
	}

}
