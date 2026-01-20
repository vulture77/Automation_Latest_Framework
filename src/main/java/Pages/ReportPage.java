package Pages;


import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;



public class ReportPage extends BasePage {

	// Constructor
	public ReportPage(WebDriver driver, WebDriverWait softdriver) {
		super(driver);
		
	}

	
	
	
	//Locators
	By sltFile = By.xpath("(//div[@role='button' and @aria-haspopup='true'])[1]");
    By slt = By.xpath("//span[text()='Select All']");
    By submit = By.xpath("//button[span[text()='Submit']]");
    By nmt_reverie = By.xpath("//td[text()='nmt-reverie']");
    By Service = By.xpath("(//div[contains(@class,' css-1hwfws3')])[2]");
    By ServiceList = By.xpath("//div[contains(@class, ' css-11unzgr')]/div");
    By TM=By.xpath("//tbody//td[3]//td[3]");
    By Nodat = By.xpath("//div[contains(text(), 'No')]");
    
    private By User_Profile_Icon = By.xpath("(//button[@type='button'])[5]");
	private By Logout = By.xpath("//li[normalize-space()='Log Out']");
	private By Logout_YES = By.xpath("//span[normalize-space()='Logout']");
    
    
    
    //Constructor
     
     public void reportpage() throws InterruptedException 
     {
     Thread.sleep(3000);
     driver.findElement(sltFile).click();
     driver.findElement(slt).click(); 
     Thread.sleep(5000);
     Actions act = new Actions(driver);
     act.sendKeys(Keys.ESCAPE).perform();
     driver.findElement(submit).click();
     }
     
     public String isNmtApplied() throws InterruptedException
     {
     Thread.sleep(2000);
     String text = driver.findElement(nmt_reverie).getText();
     return text;
     }
     
     public void selectingSerivce(String ser) throws InterruptedException {
    	 Thread.sleep(2000);
    	 driver.findElement(Service).click();
    	 List<WebElement> li = driver.findElements(ServiceList);
    	 for(int i=0; i<li.size(); i++) {
    		 if(li.get(i).getText().equals(ser)){
    			 li.get(i).click();
    			 break;
    			 
    		 }
    	 }
    	 
     }
     
     public void isTMApplied(SoftAssert softAssert) throws InterruptedException
     {	
    	 selectingSerivce("Tm");
    	 reportpage();
    	 Thread.sleep(1000);
    	 elementVisibilityClick(TM);
    	 Assertion(softAssert, "tm", driver.findElement(TM).getText(), "TM match segments are showing in the Report page", "TM match segments are not showing in the Report page");
     }

		public void isNoTMApplied(SoftAssert softAssert) throws InterruptedException {
			selectingSerivce("Tm");
			reportpage();
			Thread.sleep(1000);
			Assertion(softAssert, "No data Found", driver.findElement(Nodat).getText(), "NO TM match Segment in the Report page", "TM match Segments are showing in the Report page");
	
		}
		
		public void logout() throws InterruptedException {
			LogoutfromApplication(User_Profile_Icon, Logout, Logout_YES);
			
		}
     

}


