package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testCases.BaseClass;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


public class ExtentReportManager implements ITestListener
{
	public ExtentSparkReporter sparkreporter; //UI of the report
	public ExtentReports extent; //populate common info on the report
	public ExtentTest test;  //creating test case entries in the report and update status of the test methods
	
	String repName;
	
	public void onStart(ITestContext testcontext)
	{
		SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt = new Date();
		String currentdatetimestamp = df.format(dt);
		
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); //time stamp
		
		repName = "Test-Report-" + timestamp + ".html";
		sparkreporter = new ExtentSparkReporter(".\\reports\\" + repName);  //specify location of the report
		
		sparkreporter.config().setDocumentTitle("Opencart Automation Report"); //title of the report
		sparkreporter.config().setReportName("Testing Report");  //name of the report
		sparkreporter.config().setTheme(Theme.DARK); 
		
		extent = new ExtentReports();
		extent.attachReporter(sparkreporter);
		extent.setSystemInfo("Application", "opencart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("OS", "Windows11");
		extent.setSystemInfo("Browser Name", "Chrome");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");

		String os = testcontext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);
		
		String browser = testcontext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups = testcontext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty())
		{
			extent.setSystemInfo("Groups", includedGroups.toString());
		}
	
 	}
	
	public void onTestSuccess(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());  //to display groups in report
		//test = extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.PASS,result.getName()+" got successfully executed");  //update status p//s
		
	}
	
	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName()); //create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL,result.getName()+ " got failed");  //update status p//s
		test.log(Status.INFO,result.getThrowable().getMessage());  //update status p//s
		
		String impPath = new BaseClass().captureScreen(result.getName());
		test.addScreenCaptureFromPath(impPath);
	}		
		

	
	public void onTestSkipped(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName()); //create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, "Test case SKIPPED is:" + result.getName());  //update status p//s
		test.log(Status.INFO, result.getThrowable().getMessage());  //update status p//s

	}
	
	public void onFinish(ITestContext context)
	{
		extent.flush();
	}


	
}
