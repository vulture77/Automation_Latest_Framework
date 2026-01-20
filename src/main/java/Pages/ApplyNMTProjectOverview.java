package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ExcelReader;

public class ApplyNMTProjectOverview extends BasePage {
	
    // Locators

    By Publish = By.xpath("//button[span[text()='Publish']]");
    By Yes = By.xpath("//span[text()='Yes']");
    By ApplyNMT = By.xpath("//div[@title='Apply Reverie NMT']//button[@type='button']");
    By Apply = By.xpath("//span[normalize-space()='Apply']");
    By Close = By.xpath("//button[span[text()='Close']]");
    By Report = By.xpath("//a[@class='nav-link' and text()='Report']");
    By Applied = By.xpath("//span[text()='Applied']");
    
    
    
    //Constructor
      public ApplyNMTProjectOverview(WebDriver driver) {
      
    	  super(driver);
    }
      public void clickPublish() 
      {
          driver.findElement(Publish).click();
          driver.findElement(Yes).click();
      }
      
      public void applyNMT() throws InterruptedException {

	  elementtobeClickable(ApplyNMT);
	  driver.findElement(ApplyNMT).click();
	  elementtobeClickable(Apply);
	  driver.findElement(Apply).click();
	  wait.until(ExpectedConditions.visibilityOfElementLocated(Applied));
	  //Thread.sleep(20000);
	  driver.findElement(Close).click();
	  clickPublish();
	  
      }
	  
      public void report() throws InterruptedException
      {
      Thread.sleep(9000);
      driver.findElement(Report).click();
      }
}
