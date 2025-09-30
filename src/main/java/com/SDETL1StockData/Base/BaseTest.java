package com.SDETL1StockData.Base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.SDETL1StockData.Listeners.ExtentReportListener;
import com.SDETL1StockData.Utils.configReader;

public class BaseTest {

    protected WebDriver driver;
    protected configReader config;

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        // Load config file
        config = new configReader();

        //String browser = config.getProperty("browser");   // e.g., chrome / firefox
        String url = config.getProperty("url");  // AUT (application under test)
        
        
        // Initialize WebDriver based on browser
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        // Browser setup
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        ExtentReportListener.driver.set(driver);
        driver.get(url);
    }

    @AfterMethod
    public void tearDown() {
    	WebDriver driver = ExtentReportListener.driver.get();
        if (driver != null) {
            driver.quit();
            ExtentReportListener.driver.remove();
        }
    }
}
