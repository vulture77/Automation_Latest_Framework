package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.asserts.SoftAssert;

public class TaskOverviewPage extends BasePage{
	
	
	private By NoOfTags = By.xpath("(//div[contains(@id, 'source')])[1]/span"); 
	private By ViewSegment = By.xpath("//span[contains(text(), 'View Segment')]");
	private By Close = By.xpath("//span[contains(text(), 'Close')]");
	private By ClickOnTask = By.xpath("//a[@title='File name']");
	private By ProjectOverview = By.xpath("//span[contains(text(),'Project Overview')]");
	private By toastMessageLocator = By.xpath("//div[@class='toast-message']");
	private By catTool=By.xpath("//a/button[@type='button']");
	
	
	
	public TaskOverviewPage(WebDriver driver) 
	{
		super(driver);
	}
	
	public void clickOnViewSegment() {
		elementtobeClickable(ViewSegment);
		click(ViewSegment);
	}
	
	public int getNoOfTags() throws InterruptedException {
		
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(NoOfTags));
		List<WebElement> list = driver.findElements(NoOfTags);
		return list.size();
	}

	public void clickOnClose() {
		
		elementtobeClickable(Close);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessageLocator));
		click(Close);
	}
	
	public void clickOnTask() {
		elementtobeClickable(ClickOnTask);
		click(ClickOnTask);
	}

	public void clickOnProjectOverview() 
	{
		elementtobeClickable(ProjectOverview);
		click(ProjectOverview);
	}
	
	
	public void VerifyTaskOverviewPage(SoftAssert softAssert, int expectedTags) throws InterruptedException {
		
		clickOnViewSegment();
		int actualTags = getNoOfTags();
		Assertion(softAssert, actualTags, expectedTags, "Sanitization is working", "Sanitization is not working");
		clickOnClose();
		clickOnTask();
	}
	
	public void clickOnCatTool() {
		elementtobeClickable(catTool);
		click(catTool);
	}	

}
