package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getReport() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ShopBotReport.html");
            spark.config().setReportName("ShopBot Automation Framework Report");
            spark.config().setDocumentTitle("ShopBot Test Report");
            spark.config().setTheme(Theme.DARK);
            spark.config().setTimeStampFormat("dd-MM-yyyy hh:mm:ss a");

            String css = ".badge-primary{background-color:#00b894;}"
                    + ".badge-success{background-color:#00b894;}"
                    + ".badge-danger{background-color:#d63031;}"
                    + ".test-content{font-size:14px;}"
                    + ".brand-logo{font-size:20px;}";
            spark.config().setCss(css);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "ShopBot Automation Framework");
            extent.setSystemInfo("Browser", "Chrome Headless");
            extent.setSystemInfo("Website", "https://www.saucedemo.com");
            extent.setSystemInfo("Testing Tool", "Selenium WebDriver with TestNG");
        }

        return extent;
    }
}
