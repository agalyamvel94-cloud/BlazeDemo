package org.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utility.BaseClass;



public class HomePage{

	   WebDriver driver;
	   
	   public HomePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(name="fromPort")
	    private WebElement fromCityDropdown;

	    @FindBy(name="toPort")
	    private WebElement toCityDropdown;

	    @FindBy(xpath="div[class='container']h1")
	    private WebElement pageHeading;
        
	    public WebElement getfromcityDropdown() {
	       return fromCityDropdown;
	    }
	    
	    public boolean fromcitydropdownIsEnabled() {
	    	return fromCityDropdown.isEnabled();
	    }

	    public WebElement gettocitydropdown() {
	        return toCityDropdown;
	    }
	    
	    public boolean tocitydropdownIsEnabled() {
	    	return toCityDropdown.isEnabled();
	    }

	    public String getHeadingText() {
	        return pageHeading.getText();
	    }
	}

	

