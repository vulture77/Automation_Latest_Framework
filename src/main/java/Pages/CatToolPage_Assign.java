package Pages;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import utils.ExcelReader;

public class CatToolPage_Assign extends BasePage{

	public CatToolPage_Assign(WebDriver driver) 
	{
		super(driver);
	}
	
	
	private By MyProject=By.xpath("//span[text()='My Projects']");
	private By AllProject=By.xpath("//span[text()='All Project']");
	private By Search=By.xpath("//input[@type='text']");
	private By Projectlist=By.xpath("//tr/td[2]");
	private By WCTaskList=By.xpath("//tr/td[3]");
	private By WCOverview =By.xpath("//p[text()='Assigned word count']/following-sibling::p[1]");
	private By startwork=By.xpath("//span[text()='Start Work']");
	private By Agree = By.xpath("//span[text()='Agree']");
	private By Resume=By.xpath("//span[text()='Resume Work']");
	private By NoofSegments=By.xpath("//span[contains(text(), 'of')]");
	private By rowsPage=By.xpath("//div[text()='10']");
	private By rowsPagelist=By.xpath("//ul/li");
	private By ConfirmAll=By.xpath("//span[text()='Confirm All']");
	private By FullpageNMT=By.xpath("//div[@role='button' and contains(., 'Apply')]");
	private By ReverieNMT=By.xpath("//li[@data-value='reverie']");
	private By TargetBox=By.xpath("//div[@class='target-textarea false']");
	private By CloseBtn=By.xpath("(//button[@type='button'])[17]");
	private By clsBtn=By.xpath("(//button[@type='button'])[18]");
	private By nmtApply=By.xpath("//div[text()='Apply NMT on Full Page']");
	
	
	
	
	public void clickMyProject() 
	{
		clickElement(MyProject);	
	}
	
	public void clickAllProject() 
	{
		clickElement(AllProject);		
	}
	
	public void searchProject(String name) 
	{
		search(Search, name);
	}
	
	public void clickProject() 
	{
		clickElement(Projectlist);
	}
	
	public int getInt(By loc) 
	{
		//wait=new WebDriverWait(driver, Duration.ofSeconds(20));		
		//wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(loc)));
		String value=driver.findElement(loc).getText();
		return Integer.parseInt(value);
	}

	
	public int[] navigatingtoCatTool(String projectName) throws AWTException, InterruptedException {

		clickMyProject();
		clickAllProject();
		searchProject(projectName);
		Thread.sleep(5000);
		clickProject();
		Thread.sleep(5000); // Wait for the project page to load)
		int WCinTaskList=getInt(WCTaskList);
		clickElement(WCTaskList);
		Thread.sleep(5000);
		int WCinOverview=getInt(WCOverview);
		Thread.sleep(5000);
		clickUsingActions(startwork);
		Thread.sleep(5000);
		clickUsingActions(Agree);
		return new int[] {WCinTaskList, WCinOverview};
	}
	
	public void startingwork() throws InterruptedException {
		
		Thread.sleep(5000);
		clickUsingActions(Resume);	
	}
	
	public void confirmingSegment() throws InterruptedException {
		Thread.sleep(5000);
		clickUsingActions(ConfirmAll);
		Thread.sleep(5000);
	}
	
	
	
	public void selectingNoOfPage(String page) {
		selectValueByText(rowsPage, rowsPagelist, page);
	}
	
	public int noOfSegmentsavailable() 
	{	
		String value=driver.findElement(NoofSegments).getText();
		String[] parts = value.split("of");
		String value1 = parts[1].trim();
		return Integer.parseInt(value1);	
	}
	
	public void associate1(String project, SoftAssert soft) throws AWTException, InterruptedException {
		int[] wCValues = navigatingtoCatTool(project);
		Assertion(soft, wCValues[0], 207, "Assigned Wodcount is correct in the Task List page: Associate-1", "Assigned Wodcount is not correct in the Task List page: Associate-1");
		Assertion(soft, wCValues[1], 207, "Assigned Wodcount is correct in the Overview page: Associate-1", "Assigned Wodcount is not correct in the Overview page: Associate-1");
		startingwork();
		confirmingSegment();
		clickUsingActions(CloseBtn);
		logout1();		
	}
	
	public void associate11(String project, SoftAssert soft) throws AWTException, InterruptedException {
		String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
		String Sheetname="UserAssignment";
		int wc=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 20, 3);
		int[] wCValues = navigatingtoCatTool(project);
		Assertion(soft, wCValues[0], wc, "Assigned Wodcount is correct in the Task List page: Associate-1", "Assigned Wodcount is not correct in the Task List page: Associate-1");
		Assertion(soft, wCValues[1], wc, "Assigned Wodcount is correct in the Overview page: Associate-1", "Assigned Wodcount is not correct in the Overview page: Associate-1");
		startingwork();
		confirmingSegment();
		clickUsingActions(CloseBtn);
		logout1();		
	}
	
	public void associate2(String project, SoftAssert soft) throws AWTException, InterruptedException {
		int[] wcValues = navigatingtoCatTool(project);
		Assertion(soft, wcValues[0], 207, "Assigned Wodcount is correct in the Task List page: Associate-2", "Assigned Wodcount is not correct in the Task List page: Associate-2");
		Assertion(soft, wcValues[1], 207, "Assigned Wodcount is correct in the Overview page: Associate-2", "Assigned Wodcount is not correct in the Overview page: Associate-2");
		startingwork();
		selectingNoOfPage("5");
		Thread.sleep(5000);
		confirmingSegment();
		System.out.println(noOfSegmentsavailable() + " segments available");
		clickUsingActions(CloseBtn);
		logout1();
	}
	
	public void associate3(String project, SoftAssert soft) throws AWTException, InterruptedException {
		int[] wcValues=navigatingtoCatTool(project);
		Assertion(soft, wcValues[0], 207, "Assigned Wodcount is correct in the Task List page: Associate-2", "Assigned Wodcount is not correct in the Task List page: Associate-2");
		Assertion(soft, wcValues[1], 207, "Assigned Wodcount is correct in the Overview page: Associate-2", "Assigned Wodcount is not correct in the Overview page: Associate-2");
		startingwork();
		System.out.println(noOfSegmentsavailable() + " segments available");
		
	}
	
	public void freelancerNavigationtoCatTool(SoftAssert soft, int expectedWC, int expectedSegment) throws InterruptedException {
		Thread.sleep(5000); // Wait for the project page to load)
		int WCinTaskList=getInt(WCTaskList);
		Assertion(soft, WCinTaskList, expectedWC, "Assigned Wodcount is correct in the Task List page: Freelancer", "Assigned Wodcount is not correct in the Task List page: Freelancer");
		clickElement(WCTaskList);
		Thread.sleep(5000);
		int WCinOverview=getInt(WCOverview);
		Assertion(soft, WCinOverview, expectedWC, "Assigned Wodcount is correct in the Overview page: Freelancer", "Assigned Wodcount is not correct in the Overview page: Freelancer");
		Thread.sleep(5000);
		clickUsingActions(startwork);
		Thread.sleep(5000);
		clickUsingActions(Agree);
		startingwork();
		Thread.sleep(5000);
		Assertion(soft, noOfSegmentsavailable(), expectedSegment, "Freelancer is getting the segments which are Confirmed at the Translation level", "Freelancer is getting the segments which are not Confirmed at the Translation level");
		clickUsingActions(clsBtn);
		Thread.sleep(5000);
		logout1("freelancer");

		
	}
	
	public void freelancerWordcountVerification(SoftAssert soft, int expectedWC) throws InterruptedException {
		Thread.sleep(5000); // Wait for the project page to load)
		int WCinTaskList = getInt(WCTaskList);
		Assertion(soft, WCinTaskList, expectedWC, "Assigned Wodcount is correct in the Task List page: Freelancer",
				"Assigned Wodcount is not correct in the Task List page: Freelancer");
		clickElement(WCTaskList);
		Thread.sleep(5000);
		int WCinOverview = getInt(WCOverview);
		Assertion(soft, WCinOverview, expectedWC, "Assigned Wodcount is correct in the Overview page: Freelancer",
				"Assigned Wodcount is not correct in the Overview page: Freelancer");
		Thread.sleep(5000);
		logout1("freelancer");
		

	}
	
	public void nmtCattoolProofreading(String project, SoftAssert soft) throws AWTException, InterruptedException {
		Thread.sleep(5000);
		navigatingtoCatTool(project);
		startingwork();
		Assertion(soft, driver.findElements(nmtApply).isEmpty(), "NMT Apply button is not available for Proofreading project in Cat-tool", "NMT Apply button is available for Proofreading project in Cat-tool");
	
	}
	
	public void verifyNMTCattoolFreelancer(String project, SoftAssert soft) throws AWTException, InterruptedException {
		Thread.sleep(2000);
		clickUsingActions(Resume);
		Thread.sleep(2000);
		Assertion(soft, driver.findElements(nmtApply).isEmpty(), "NMT Apply button is not available for Proofreading project in Cat-tool", "NMT Apply button is available for Proofreading project in Cat-tool");
	
	}
	
}
