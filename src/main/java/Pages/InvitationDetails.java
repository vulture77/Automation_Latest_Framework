package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.asserts.SoftAssert;

import utils.ExcelReader;
import utils.ExtentReportUtil;
import utils.TestUtil;

public class InvitationDetails extends BasePage{

	public InvitationDetails(WebDriver driver) 
	{
		super(driver);		
	}
	
	private By Marketplace=By.xpath("//span[text()='MarketPlace']");
	private By Invitation=By.xpath("//span[text()='Invitation']");
	private By Search_Inv=By.xpath("//input[@type='text']");
	private By Details=By.xpath("//span[text()='Details']");
	private By Accept=By.xpath("//*[text()='Accept']");
	private By Yes=By.xpath("//span[text()='Yes']");
	private By wordcount=By.xpath("//p[text()='Word count']/following-sibling::p");
	private By Earnings=By.xpath("//p[text()='Earnings']/following-sibling::p");
	private By ViewTask=By.xpath("//*[text()='View Tasks']");
	private By AssignTeam=By.xpath("//*[text()='Assign Team']");
	
	//2nd Level LSP's User Assignement Pop us locators
	private By userlist=By.xpath("//div[@options='freelancer,lsp']");
	private By useroptions=By.xpath("//ul/li");
	private By searchUser=By.xpath("//input[@placeholder='Search User']");
	private By addBtn=By.xpath("//button[@title='Add Team']");
	private By wordCount=By.xpath("//input[@id='wordCount']");
	private By cost=By.xpath("//input[@id='costPerWord']");
	private By allocate=By.xpath("//*[text()='Allocate']");
	private By searchBtn=By.xpath("//*[text()='Search']");
	private By CloseBtn=By.xpath("//*[text()='Close']");
	private By invitedUser=By.xpath("//button[@title='Invited users']");
	private By assignedUser=By.xpath("//button[@title='Assigned users']");
	private By deactivatelist=By.xpath("//td/button");
	private By deativateBtn=By.xpath("//div/button/span[text()='Deactivate']");
	
	private  By toastMessageLocator = By.xpath("//div[@class='toast-message']");
	private  By applyNMT=By.xpath("//span[text()='Apply NMT']");
	private  By projectOverview=By.xpath("//*[text()='Project Overview']");
	private  By report=By.xpath("//span[text()='Report']/parent::button");
	private By nmt =By.xpath("//*[text()='nmt - google']");
	
	
	
	public void clickMarketplace() 
	{
		clickElement(Marketplace);
	}

	public void clickInvitation() {
		clickElement(Invitation);
	}
	public void clickClose() {
		clickElement(CloseBtn);
	}
	
	public void searchInvitation(String name) {
		Actions act=new Actions(driver);
		wait.until(ExpectedConditions.elementToBeClickable(Search_Inv)).sendKeys(name);
        act.sendKeys(Keys.ENTER).perform();
	}
	
	public void clickDetails() {
		clickElement(Details);
	}
	
	public void acceptProject() {
		wait.until(ExpectedConditions.elementToBeClickable(Accept));
		List<WebElement> acceptButton = driver.findElements(Accept);
		for (WebElement button : acceptButton) {
			wait.until(ExpectedConditions.elementToBeClickable(button)).click();
			wait.until(ExpectedConditions.elementToBeClickable(Yes)).click();
		}
		
		
	}
	public int noOfInvitation() {
		wait.until(ExpectedConditions.elementToBeClickable(Accept));
		List<WebElement> acceptButton = driver.findElements(Accept);
		return acceptButton.size();
		
		
	}
	public void lspAcceptingProject() {
		wait.until(ExpectedConditions.elementToBeClickable(Accept)).click();
	}
	
	public int getWordCount() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(wordcount));
		//String wc = wait.until(ExpectedConditions.visibilityOfElementLocated(wordcount)).getText();
		//return Integer.parseInt(wc);
		int i=0;
		List<WebElement> wcList = driver.findElements(wordcount);
		for (WebElement wc : wcList) {
			String wcText=wc.getText();
			i=i+Integer.parseInt(wcText);	
		}
		return i;
		
	}

	public int getEarnings() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(Earnings));
		//String earning= wait.until(ExpectedConditions.visibilityOfElementLocated(Earnings)).getText();
		//earning =earning.replaceAll("\\D+", ""); // Remove non-numeric characters
		//return Integer.parseInt(earning);
		
		int i=0;
		List<WebElement> wcList = driver.findElements(Earnings);
		for (WebElement wc : wcList) {
			String wcText=wc.getText();
			wcText=wcText.replaceAll("\\D+", ""); 
			i=i+Integer.parseInt(wcText);	
		}
		return i;
	}
	
	public void clickViewTask() {
		clickElement(ViewTask);
	}

	public void clickAssignTeam() {
		clickElement(AssignTeam);
	}
	
	public void clickAllocate() {
		clickElement(allocate);
	}
	
	public void deactivateUser() {
		scrollwithJS(driver.findElement(deactivatelist));	
		List<WebElement> deactivatelist1 = driver.findElements(deactivatelist);
		
		for (WebElement user : deactivatelist1) {
			wait.until(ExpectedConditions.elementToBeClickable(user)).click();;
			wait.until(ExpectedConditions.elementToBeClickable(deativateBtn)).click();
	
			}
	}
	

	public void selectingAssociate(String email, String wordcount) throws InterruptedException {	

		wait.until(ExpectedConditions.elementToBeClickable(searchUser)).sendKeys(email);
		Thread.sleep(3000); 
		wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
		Thread.sleep(3000); // Adding sleep to ensure the search results are loaded
		wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();	
		Thread.sleep(5000); // Adding sleep to ensure the input field is ready for interaction);
		List<WebElement> wclist = driver.findElements(wordCount);
		WebElement xe = wclist.get(wclist.size()-1);		
		sendKeysToElement(xe, wordcount);			
	}
	
	public void selectingAssociate(String email, int wordcount) throws InterruptedException {	

		wait.until(ExpectedConditions.elementToBeClickable(searchUser)).sendKeys(email);
		Thread.sleep(3000); 
		wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
		Thread.sleep(3000); // Adding sleep to ensure the search results are loaded
		wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();	
		Thread.sleep(5000); // Adding sleep to ensure the input field is ready for interaction);
		List<WebElement> wclist = driver.findElements(wordCount);
		WebElement xe = wclist.get(wclist.size()-1);		
		sendKeysToElement(xe, String.valueOf(wordcount));
		}
	
	public void selectingFreelancer(String email, String wordcount, String cost1) throws InterruptedException {	

		wait.until(ExpectedConditions.elementToBeClickable(searchUser)).sendKeys(email);
		Thread.sleep(3000); 
		wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
		Thread.sleep(3000); // Adding sleep to ensure the search results are loaded
		wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();	
		Thread.sleep(5000); // Adding sleep to ensure the input field is ready for interaction);
		List<WebElement> wclist = driver.findElements(wordCount);
		WebElement xe = wclist.get(wclist.size()-1);		
		sendKeysToElement(xe, wordcount);
		List<WebElement> costlist = driver.findElements(cost);
		WebElement x = wclist.get(costlist.size()-1);		
		sendKeysToElement(xe, cost1);
		
	}
	
	public void selectingFreelancer(String email, int wordcount, int cost1) throws InterruptedException {	

		wait.until(ExpectedConditions.elementToBeClickable(searchUser)).sendKeys(email);
		Thread.sleep(3000); 
		wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
		Thread.sleep(3000); // Adding sleep to ensure the search results are loaded
		wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();	
		Thread.sleep(5000); // Adding sleep to ensure the input field is ready for interaction);
		List<WebElement> wclist = driver.findElements(wordCount);
		WebElement xe = wclist.get(wclist.size()-1);		
		sendKeysToElement(xe, String.valueOf(wordcount));
		List<WebElement> costlist = driver.findElements(cost);
		WebElement x = costlist.get(costlist.size()-1);	
		clearTextBox(x);
		sendKeysToElement(x, String.valueOf(cost1));
		
	}
	public void clearingSearchuser() throws InterruptedException {
		Thread.sleep(3000);
		WebElement search = wait.until(ExpectedConditions.elementToBeClickable(searchUser));
		Actions act=new Actions(driver);
		act.click(search)
        .keyDown(Keys.CONTROL)
        .sendKeys("a")
        .keyUp(Keys.CONTROL)
        .sendKeys(Keys.BACK_SPACE)
        .perform();
		
	}
	
	public void freelancerAcceptingProject(SoftAssert soft, String projectName, int Worcount, int earning) throws InterruptedException {
    	String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
        String Sheetname="UserAssignment";
		clickMarketplace();
		clickInvitation();
		searchInvitation(projectName);
		clickDetails();
		acceptProject();	
		Assertion(soft, getWordCount(), Worcount, "Freelancer is getting correct wordcount assigned", "Freelancer is not getting correct wordcount assigned");
		Assertion(soft, getEarnings(), earning, "Freelancer is getting correct earnings assigned", "Freelaner is not getting correct earnings assigned");
		clickViewTask();	
	}
	
	public void freelancerNoOfInvitation(SoftAssert soft, String projectName, int Worcount, int earning) throws InterruptedException {
    	String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
        String Sheetname="UserAssignment";
		clickMarketplace();
		clickInvitation();
		searchInvitation(projectName);
		clickDetails();
		int noof = noOfInvitation();
		acceptProject();
		Assertion(soft, noof, 2, "Freelancer is getting No of invitation-2", "Freelancer is not getting incorrect no of invitation"+noof);
		Assertion(soft, getWordCount(), Worcount, "Wordcounts are getting updated correctly in the Invitation Details of Freelancer-2", "Wordcounts are getting updated Incorrectly in the Invitation Details of Freelancer-2");
		Assertion(soft, getEarnings(), earning, "Earnings are getting updated correctly in the Invitation Details of Freelancer-2", "Earnings are getting updated Incorrectly in the Invitation Details of Freelancer-2");
		
	}
	
	
	public int freelancerAcceptingProject(SoftAssert soft, String projectName) throws InterruptedException {
    	String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
        String Sheetname="UserAssignment";
        int Worcount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 21, 3);
        int earning = Worcount*ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 21, 4);
		clickMarketplace();
		clickInvitation();
		searchInvitation(projectName);
		clickDetails();
		acceptProject();	
		Assertion(soft, getWordCount(), Worcount, "Freelancer is getting correct wordcount assigned", "Freelancer is not getting correct wordcount assigned");
		Assertion(soft, getEarnings(), earning, "Freelancer is getting correct earnings assigned", "Freelaner is not getting correct earnings assigned");
		clickViewTask();
		return Worcount;
		
	}
	
	public String userAssignmentFrom2ndlevelLSP(SoftAssert soft, String projectName) throws InterruptedException 
	{
		String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
		String Sheetname="UserAssignment";
		clickMarketplace();
		clickInvitation();
		searchInvitation(projectName);
		clickDetails();
		String URl=driver.getCurrentUrl();
		lspAcceptingProject();	
		clickAssignTeam();
		String aemail = ExcelReader.getStringValue(FilePath, Sheetname, 20, 2);
		int aWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 20, 3);
		selectingAssociate(aemail, aWC);
		clearingSearchuser();
		String freelancerEmail = ExcelReader.getStringValue(FilePath, Sheetname, 21, 2);
		int freelancerWordCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 21, 3);
		int freelancerCost = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 21, 4);
		selectingFreelancer(freelancerEmail, freelancerWordCount, freelancerCost);
		clickAllocate();
		Thread.sleep(3000);
		clickClose();
		Thread.sleep(3000);
		logout1();
		return URl;
		}
	
	
	public void deActivateUser_ReAssignement(SoftAssert soft, String projectName) throws InterruptedException 
	{
		searchInvitation(projectName);
		clickDetails();
		clickElement(assignedUser);
		Thread.sleep(3000);
		deactivateUser();
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(toastMessageLocator)));
		clickAssignTeam();
		String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
        String Sheetname="UserAssignment";
        String aEmail= ExcelReader.getStringValue(FilePath, Sheetname, 26, 2);
        int aWC= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 26, 3);
        String freelancerEmail=ExcelReader.getStringValue(FilePath, Sheetname, 27, 2);
        int freelancerWC= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 27, 3);
        int freelancerCost= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 27, 4);
        String freelancer1Email=ExcelReader.getStringValue(FilePath, Sheetname, 27, 2);
        int freelancer1WC= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 28, 3);
        int freelancer1Cost= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 28, 4);
        selectingAssociate(aEmail, aWC);
		clearingSearchuser();
		selectingFreelancer(freelancerEmail, freelancerWC, freelancerCost);
		clickAllocate();
		clickAssignTeam();
		selectingFreelancer(freelancer1Email, freelancer1WC, freelancer1Cost);
		clickAllocate();
		Thread.sleep(3000);
		clickClose();
		Thread.sleep(3000);
		logout1();	
		Thread.sleep(3000);
		TestUtil.loginAsUserByRow(driver, 18);
		ExtentReportUtil.logPass("Freelancer is logged in successfully");
		freelancerNoOfInvitation(soft, projectName,freelancerWC+freelancer1WC, ((freelancerCost*freelancerWC)+(freelancer1WC*freelancer1Cost)));
	}
	
	
	public void applyNMTfromSecondLSP(SoftAssert soft, String projectName) throws InterruptedException {
		
		String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
		String Sheetname="UserAssignment";
		clickMarketplace();
		clickInvitation();
		searchInvitation(projectName);
		clickDetails();
		String URl=driver.getCurrentUrl();
		lspAcceptingProject();	
		clickElement(applyNMT);
		Thread.sleep(7000);
		clickElement(projectOverview);
		isElementLocated(report);
		scrollwithJS(driver.findElement(report));
		clickElement(report);
		if(isElementLocated(nmt)) 
		{
			ExtentReportUtil.logPass("NMT is applied successfully from 2nd level LSP");
		}
		else {
			ExtentReportUtil.logFail("NMT is applied successfully from 2nd level LSP");	
		}
	}
}

