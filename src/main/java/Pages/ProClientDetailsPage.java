package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import utils.ExcelReader;
import utils.ExtentReportUtil;

public class ProClientDetailsPage extends BasePage {
	
	public ProClientDetailsPage(WebDriver driver) {
		super(driver);
		
	}
	private By MyProject = By.xpath("//*[text()='My Project']");
	private By ViewDetails = By.xpath("//button[@type='button' and  @edge='end']");
	private By SourceWC= By.xpath("//div[@style='margin-bottom: 1em;']/div/div/p/span");
	private By UniqueWC = By.xpath("//div[@class='unique_word_count']/div/div/p/span");
	
	
	public void clickOnMyProject() {
		click(MyProject);
	}
	
	public void clickOnViewDetails() {
		click(ViewDetails);
	}
	
	public int getSourceWC() throws InterruptedException
	{
		Thread.sleep(3000);  
		String WC = driver.findElement(SourceWC).getText();
		return Integer.parseInt(WC);
	}
	    
	
	public int getUniqueWC() 
	{	
		String WC = driver.findElement(UniqueWC).getText();
		return Integer.parseInt(WC);  	
	}
	
	
	public void VerifyProClientDetailsPage(SoftAssert softAssert) throws InterruptedException {
		clickOnMyProject();
		Thread.sleep(5000);
		clickOnViewDetails();
		Thread.sleep(5000);
		String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
    	String Sheetname="ProjectCreationData";
    	int sourceWC = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 87, 1);
    	int uniqueWC = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 88, 1);
    
    	ExtentReportUtil.logPass("User is directed to the ProClient details page");
    	Assertion(softAssert, getSourceWC(), sourceWC, "Source WordCount is correct", "Source WordCount is incorrect");
    	Assertion(softAssert, getUniqueWC(), uniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");
	}
	
	public void VerifyProClientPMDetailsPage(SoftAssert softAssert) throws InterruptedException {
		clickOnMyProject();
		Thread.sleep(5000);
		clickOnViewDetails();
		Thread.sleep(5000);
		String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
    	String Sheetname="ProjectCreationData";
    	int sourceWC = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 68, 4);
    	int uniqueWC = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 69, 4);
    
    	ExtentReportUtil.logPass("User is directed to the ProClient details page");
    	Assertion(softAssert, getSourceWC(), sourceWC, "Source WordCount is correct", "Source WordCount is incorrect");
    	Assertion(softAssert, getUniqueWC(), uniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");
	}
	
	
}
