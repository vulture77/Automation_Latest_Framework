package Pages;

import java.awt.AWTException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class ProjectOverview_AssignmentPage extends BasePage {

	
	private By AddTeam=By.xpath("//*[text()='Add Team Members']");
	private By Service = By.xpath("//div[@id='select-service']");
	private By list=By.xpath("//ul[@role='listbox']/li");
	private By Role=By.xpath("//div[@id='select-role']");
	private By UserInput=By.xpath("//input[@type='text']");
	private By userLlist=By.xpath("//ul/li/div/span");
	private By Wordcount=By.xpath("//input[@id='wordCount']");
	private By Cost=By.xpath("//label[contains(text(),'Cost/Word')]/following::input[@id='wordCount'][1]");
	private By AddRow=By.xpath("//span[text()='add_circle']");
	private By RemoveRow=By.xpath("//button[@title='Remove Row']");
	private By AssignUser=By.xpath("//span[text()='Assign Users']");
	private By PendingWC=By.xpath("//tbody/tr[1]/td[2]");
	private By Close=By.xpath("//button[@edge='start']");
	private By toastMessageLocator = By.xpath("//div[@class='toast-message']");
	private By PendigWCTranslation=By.xpath("(//p[text()='Pending Word Count']/following-sibling::p[1])[1]");
	private By PendigWCProofreading=By.xpath("(//p[text()='Pending Word Count']/following-sibling::p[1])[2]");
	private By PendigWCEditing=By.xpath("(//p[text()='Pending Word Count']/following-sibling::p[1])[3]");
	private By TranslationTeam=By.xpath("//button[@id='english_hindi_translation']");
	private By ProofreadingTeam=By.xpath("//button[@id='english_hindi_proofreading']");
	private By EditingTeam=By.xpath("//button[@id='english_hindi_editing']");
	private By Associate1=By.xpath("(//tr/td/div/div[2])[1]");
	private By Associate2=By.xpath("(//tr/td/div/div[2])[2]");
	private By Associate3=By.xpath("(//tr/td/div/div[2])[3]");
	private By Status_Associate1=By.xpath("//tr/td[4]//span");
	private By ProofreadingInvite=By.xpath("(//button[@id='english_hindi_proofreading'])[2]"); // This is used to click on the Invite button in the Proofreading team
	private By Freelancer1=By.xpath("(//tr)[6]/td");
	private By FreelancerStatus=By.xpath("(//tr)[6]/td[5]//span");
	
	private By User_Profile_Icon = By.xpath("(//button[@type='button'])[5]");
	private By pmUserProfile=By.xpath("(//button[@type='button'])[4]");
	private By Logout = By.xpath("//li[normalize-space()='Log Out']");
	private By Logout_YES = By.xpath("//span[normalize-space()='Logout']");
	
	
	
	
	public ProjectOverview_AssignmentPage(WebDriver driver) 
	{
		super(driver);
		wait=new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	
	public void clickAddTeam() 
	{
		elementtobeClickable(AddTeam);
		scrollwithJS(driver.findElement(AddTeam));
		clickElement(AddTeam);	
	}
	
	public void selectService(String servicename) 
	{
		wait.until(ExpectedConditions.elementToBeClickable(Service));
		List<WebElement> servicelist = driver.findElements(Service);
		WebElement xe = servicelist.get(servicelist.size()-1);
		selectValueByWebElementText(xe, list, servicename);
		
	}
	public void selectRole(String rolename) throws InterruptedException {
		Thread.sleep(5000);
		List<WebElement> rowlist = driver.findElements(Role);
		WebElement xe = rowlist.get(rowlist.size()-1);
		selectValueByText(xe, list, rolename);
	}
	
	public void enterUserName(String username) throws InterruptedException 
	{
		Thread.sleep(5000); // Adding sleep to ensure the input field is ready for interaction);
		wait.until(ExpectedConditions.elementToBeClickable(UserInput));
		List<WebElement> userinputlist = driver.findElements(UserInput);
		WebElement xe = userinputlist.get(userinputlist.size()-1);		
		sendKeysToElement(xe, username);
		clickUsingActions(userLlist);		
		
	}

	public void enterWordCount(String wordcount) throws InterruptedException 
	{
	
		Thread.sleep(5000); // Adding sleep to ensure the input field is ready for interaction);
		List<WebElement> userinputlist = driver.findElements(Wordcount);
		WebElement xe = userinputlist.get(userinputlist.size()-2);		
		sendKeysToElement(xe, wordcount);
		
	}
	
	public void enterCost(String price) throws InterruptedException 
	{
		Thread.sleep(5000); // Adding sleep to ensure the input field is ready for interaction);
		List<WebElement> userinputlist = driver.findElements(Cost);
		WebElement xe = userinputlist.get(userinputlist.size()-1);	
		clearTextBox(xe); // Clear the input field before sending keys)
		sendKeysToElement(xe, price);	
	}
	
	public void RemoveRow() throws InterruptedException 
	{
		Thread.sleep(5000);
		List<WebElement> userinputlist = driver.findElements(RemoveRow);
		WebElement xe = userinputlist.get(userinputlist.size()-1);
		clickUsingActions(xe);
	}
	
	public void clickAddRow() 
	{
		clickUsingActions(AddRow);
	}
	
	
	
	public void clickAssignUser() 
	{
		clickUsingActions(AssignUser);
	}
	
	public void clickClose() {
		clickUsingActions(Close);
	}
	
	public int getPendingWC(By loc) {
		String value = driver.findElement(loc).getText();	
		return Integer.parseInt(value);
		 
	}

	public String getToasterMessage() {
		
		return getToastMessageText(toastMessageLocator);
	
	}
	
	public String getText(By loc) 
	{
		return driver.findElement(loc).getText();
		
	}
	
	public String getUser(By loc, By loc1) 
	{
		wait.until(ExpectedConditions.elementToBeClickable(loc)).click();
		return wait.until(ExpectedConditions.visibilityOfElementLocated(loc1)).getText();	
	}
	
	
	
	
	public void PerformingUserAssignment(SoftAssert softAssert) throws InterruptedException, AWTException 
	{
		Thread.sleep(5000);
		clickAddTeam();
		Thread.sleep(5000);
		selectService("translation");
		Thread.sleep(5000);
		enterUserName("sainath+123ass@reverieinc.com");
		enterWordCount("1000");
		clickAddRow();
		Thread.sleep(5000);
		selectService("proofreading");
		enterUserName("sainath+123ass@reverieinc.com");
		Assertion(softAssert, getToasterMessage(), "User is assigned at translation round", "User is getting warning 'User is assigned at the Translation round'",
				"User is not getting warning 'User is assigned at the Translation round'");
		enterUserName("sainath+test@gmail.com");
		enterWordCount("1000");
		clickAddRow();
		Thread.sleep(5000);
		selectService("editing");
		enterUserName("sainath+123ass@reverieinc.com");
		Assertion(softAssert, getToasterMessage(), "User is assigned at translation round", "User is getting warning 'User is assigned at the Translation round'",
				"User is not getting warning 'User is assigned at the Translation round'");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessageLocator));
		enterUserName("sainath+test@gmail.com");
		Assertion(softAssert, getToasterMessage(), "User is assigned at proofreading round", "User is getting warning 'User is assigned at the Translation round'",
				"User is not getting warning 'User is assigned at the Translation round'");
		enterUserName("testassociate1@gmail.com");
		enterWordCount("1000");
		int wc=getPendingWC(PendingWC);
		Assertion(softAssert, wc, 0, "Pending word count is correct", "Pending word count is not correct");
		clickAssignUser();
		//clickClose();
		driver.navigate().back();
		Thread.sleep(5000);
		scrollwithJS(driver.findElement(AddTeam));
		 int tanslation=getPendingWC(PendigWCTranslation);
		Assertion(softAssert, tanslation, 0, "Pending word count is correct for Translation Service type", "Pending word count is not correct Translation Service type");
		int proofreading=getPendingWC(PendigWCProofreading);
		Assertion(softAssert, proofreading, 0, "Pending word count is correct for Proofreading service type", "Pending word count is not correct for Proofreading serivice type");
		int editing=getPendingWC(PendigWCEditing);
		Assertion(softAssert, editing, 0, "Pending word count is correct Editing service type", "Pending word count is not correct for Editing service type");
		String A1 = getUser(TranslationTeam, Associate1);
		String A2=getUser(ProofreadingTeam, Associate2);
		String A3=getUser(EditingTeam, Associate3);
		Assertion(softAssert, A1, "sainath+123ass@reverieinc.com", "Associate-1 is showing in the Translation team List", "Associate-1 is not showing in the Translation team List");
		Assertion(softAssert, A2, "sainath+test@gmail.com", "Associate-2 is showing in the Proofreading team List", "Associate-2 is not showing in the Proofreading team List");
		Assertion(softAssert, A3, "testassociate1@gmail.com", "Associate-3 is showing in the Editing team", "Associate-3 is not showing in the Editing team");	
		
	}
	
	public void logout() throws InterruptedException {
		LogoutfromApplication(User_Profile_Icon, Logout, Logout_YES);
		
	}
	
	public void logoutPM() throws InterruptedException {
		LogoutfromApplication(pmUserProfile, Logout, Logout_YES);
		
	}
	public void PerformingUserAssignmentOutsource(SoftAssert softAssert) throws InterruptedException, AWTException 
	{
		clickAddTeam();	
		selectService("translation");
		enterUserName("sainath+123ass@reverieinc.com");
		enterWordCount("1000");
		clickAddRow();
		Thread.sleep(6000);
		selectService("proofreading");
		selectRole("Freelancer");
		enterUserName("sainath+fl@reverieinc.com");
		enterWordCount("1000");
		enterCost("10");
		clickAddRow();
		Thread.sleep(5000);
		selectService("editing");
		selectRole("Associate");
		enterUserName("sainath+123ass@reverieinc.com");
		Assertion(softAssert, getToasterMessage(), "User is assigned at translation round", "User is getting warning 'User is assigned at the Translation round'",
				"User is not getting warning 'User is assigned at the Translation round'");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessageLocator));
		selectRole("Freelancer");
		enterUserName("sainath+fl@reverieinc.com");
		Assertion(softAssert, getToasterMessage(), "User is assigned at proofreading round", "User is getting warning 'User is assigned at the proofreading round'",
				"User is not getting warning 'User is assigned at the Proofreading round'");
		RemoveRow();
		clickAssignUser();
		//clickClose();
		driver.navigate().back();
		Thread.sleep(5000);
		scrollwithJS(driver.findElement(AddTeam));
		int tanslation=getPendingWC(PendigWCTranslation);
		Assertion(softAssert, tanslation, 0, "Pending word count is correct for Translation Service type", "Pending word count is not correct Translation Service type");
		int proofreading=getPendingWC(PendigWCProofreading);
		Assertion(softAssert, proofreading, 207, "Pending word count is correct for Proofreading service type", "Pending word count is not correct for Proofreading serivice type");
		String A1 = getUser(TranslationTeam, Associate1);
		Assertion(softAssert, A1, "sainath+123ass@reverieinc.com", "Associate-1 is showing in the Translation team List", "Associate-1 is not showing in the Translation team List");
		String Asc_status = getText(Status_Associate1);
		Assertion(softAssert, Asc_status, "Active", "Associate-1 status is Acitve", "Associate-1 status is not correct"+Asc_status);
		String Freelan1= getUser(ProofreadingInvite, Freelancer1);
		Assertion(softAssert, Freelan1, "sainath+fl@reverieinc.com", "sainath+fl@reverieinc.com"+ "is showing in the Invite List", "sainath+fl@reverieinc.com"+ "is not showing in the Invite List");
		String Freelan_Status = getText(FreelancerStatus);
		Assertion(softAssert, Freelan_Status, "Pending", "Freelancer status is Pending", "Freelancer status is not correct"+Freelan_Status);	
	}
	
	public void teamBoardVerificationpostAssignement(SoftAssert softAssert) throws InterruptedException {
		Thread.sleep(5000);
		scrollwithJS(driver.findElement(AddTeam));
		int tanslation=getPendingWC(PendigWCTranslation);
		Assertion(softAssert, tanslation, 0, "Pending word count is correct for Translation Service type", "Pending word count is not correct Translation Service type");
		int proofreading=getPendingWC(PendigWCProofreading);
		Assertion(softAssert, proofreading, 0, "Pending word count is correct for Proofreading service type", "Pending word count is not correct for Proofreading serivice type");
		clickAddTeam();	
		Thread.sleep(2000);
		selectService("translation");
		tanslation=getPendingWC(PendingWC);
		Thread.sleep(2000);
		selectService("proofreading");
		proofreading=getPendingWC(PendingWC);
		Thread.sleep(2000);
		Assertion(softAssert, tanslation, 0, "Pending word count is correct for Translation Service type in the User Assignment page", "Pending word count is not correct Translation Service type in the User Assignment page");
		Assertion(softAssert, tanslation, 0, "Pending word count is correct for Proofreading Service type in the User Assignment page", "Pending word count is not correct Proofreading Service type in the User Assignment page");	
		
	}
	
	public void assignmentTo2ndlevelLSP() throws InterruptedException {
		
		clickAddTeam();	
		selectService("translation");
		enterUserName("sainath+lsp@reverieinc.com");
		enterWordCount("1000");
		clickAssignUser();
		Thread.sleep(2000);
		logout();		
		
	}
	
	
	
	 
	
	
	
	

}
