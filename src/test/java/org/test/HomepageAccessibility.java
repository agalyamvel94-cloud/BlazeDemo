package org.test;


import org.pom.HomePage;
import org.testng.annotations.Test;
import org.utility.BaseClass;
import org.testng.Assert;



public class HomepageAccessibility extends BaseClass{
	

	
	@Test
    public void TC001_verifyHomepageAccessibility() throws Exception {
	
        HomePage homePage = new HomePage(driver);

          Assert.assertTrue(homePage.getHeadingText().contains("Welcome to the Simple Travel Agency!"),
                  "Homepage heading is incorrect");
          Thread.sleep(2000);

        Assert.assertTrue(
                homePage.fromcitydropdownIsEnabled(),
                "Departure city dropdown is not Enabled"
        );
        Thread.sleep(2000);

        Assert.assertTrue(
                homePage.tocitydropdownIsEnabled(),
                "Destination city dropdown is not Enabled"
        );
        Thread.sleep(2000);
    }
}
