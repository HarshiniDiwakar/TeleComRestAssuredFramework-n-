package com.listeners;


	

	import java.text.SimpleDateFormat;
	import java.util.Date;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	public class extentManager {



	    private static ExtentReports extent;

	    public static ExtentReports getInstance() {

	        if (extent == null) {

	            String timeStamp =
	                    new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());

	            String reportPath =
	                    System.getProperty("user.dir")
	                    + "/Reports/API_Report_" + timeStamp + ".html";

	            ExtentSparkReporter spark =
	                    new ExtentSparkReporter(reportPath);

	            spark.config().setDocumentTitle("TeleComAPIRESTAssured Report");
	            spark.config().setReportName("API Automation Execution Report");

	            extent = new ExtentReports();
	            extent.attachReporter(spark);

	            extent.setSystemInfo("Tester", "Harsh");
	            extent.setSystemInfo("Framework", "REST Assured + TestNG");
	            extent.setSystemInfo("Java Version",
	                    System.getProperty("java.version"));
	            extent.setSystemInfo("OS",
	                    System.getProperty("os.name"));

	        }

	        return extent;
	    }

	}


