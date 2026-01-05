package org.utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {

    protected WebDriver driver;
    protected Properties prop;

    @BeforeMethod
    public void setUp() throws IOException {

       File f = new File(System.getProperty("user.dir")+"\\src\\test\\resources\\Configfiles\\config.properties");
       FileReader fr = new FileReader(f);
       
       prop = new Properties();
       prop.load(fr);
       
        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");
      

        // Browser setup
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            driver.get(url);
        }
        
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
            driver.get(url);
        }       
        
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
            driver.get(url);
        }
        
        else {
			System.out.println("Enter a valid browser name...");
		}
        
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       
    }

   
//    public void tearDown() {
//        
//            driver.quit();
//        }
    }

