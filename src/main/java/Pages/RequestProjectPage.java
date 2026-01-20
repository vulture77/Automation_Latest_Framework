package Pages;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utils.ExcelReader;
import utils.ExtentReportUtil;

public class RequestProjectPage extends BasePage {

	public RequestProjectPage(WebDriver driver) 
	{
		super(driver);	
	}
	   private By requestProjectButton = By.xpath("//span[text()='Request Project']");
	   private By UploadFolder = By.xpath("//input[@type='checkbox']");
	   private By UploadSorce = By.xpath("(//input[@type='file'])[1]");
	   private By ProjectName = By.xpath("//input[@name='projectName']");
	   private By SourceLangauge = By.xpath("//div[@id='select-sourceLanguage']");
	   private By TargetLang = By.xpath("//div[contains(@class, 'select__placeholder')]");
	   private By TargetLangList = By.xpath("//div[contains(@id, 'react-select')]");  
	   private By ProjectDes=By.name("projectDescription");
	   private By Instruction = By.xpath("(//input[@type='file'])[2]");
	   private By RequestBtn = By.xpath("//button[@type='submit']");
	   private By User_Profile_Icon = By.xpath("(//button[@type='button'])[5]");
	   private By Logout = By.xpath("//li[normalize-space()='Log Out']");
	   private By Logout_YES = By.xpath("//span[normalize-space()='Logout']");
	   private By toastMessageLocator = By.xpath("//div[@class='toast-message']");
	   
	   public void clickRequestProjectBtn() throws InterruptedException, AWTException 
	   {
	    	Thread.sleep(2000);
	    	clickElement(requestProjectButton);
	    	//click(requestProjectButton);
	    	ZoomOutUsingRobot();
	   }
	   
	   
	   public void uploadFile(String path) throws InterruptedException 
	   {
			uploadingFile(UploadSorce, path);	
			ExtentReportUtil.logInfo("File is uploaded successfully");
	   }
	   
	   public void setProjectName(String projec) throws InterruptedException 
	   {	
	    	Thread.sleep(2000);
	    	sendKeys_ElementLocated(ProjectName, projec);	
	   }
	   
	   public void selectTargetLang(int NoOfLang) 
	   {
	    	selectingNoOfValues(TargetLang, TargetLangList, NoOfLang);
	    	
	   }
	   	
	    public void setProjectDescription(String Desc) 
	    {
	    	sendKeys_ElementLocated(ProjectDes, Desc);
	    }
	    
	    public void uploadInstruction(String path) throws InterruptedException 
	    {
	    	uploadingFile(Instruction, path);
	    	
	    }
	    
		public void clickRequestBtn() {
			clickElement(RequestBtn);
		}
		
		
		public void providingValueToRequestProject() throws InterruptedException, AWTException 
		{
			clickRequestProjectBtn();
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String FilePa=System.getProperty("user.dir");
	    	String Sheetname="ProjectCreationData";;
			String projectName = getprojectNameValueUsingFaker("Automation");
			String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 82, 1);
			uploadFile(File1);
			setProjectName(projectName);
			ExtentReportUtil.logInfo("Project Name is set to: " + projectName);
			int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 81 , 1 );
			selectTargetLang(langCount);
			ExtentReportUtil.logInfo("Target Languages are selected");
			String sourceLanguage = ExcelReader.getStringValue(FilePath, Sheetname, 82 , 1 );	
			String projectDescription = ExcelReader.getStringValue(FilePath, Sheetname, 84 , 1 );
			setProjectDescription(projectDescription);
			ExtentReportUtil.logInfo("Project Description is set to: " + projectDescription);
			String instructionPath = FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 83, 1);
			uploadInstruction(instructionPath);
			ExtentReportUtil.logInfo("Instruction file is uploaded successfully");
			clickRequestBtn();
			ExtentReportUtil.logPass("Project request is submitted successfully");
			wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessageLocator));
			LogoutfromApplication(User_Profile_Icon, Logout, Logout_YES);
					
		}
		
		public void providingValueToRequestProject_Folder() throws InterruptedException, AWTException 
		{
			clickRequestProjectBtn();
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String FilePa=System.getProperty("user.dir");
	    	String Sheetname="ProjectCreationData";;
			String projectName = getprojectNameValueUsingFaker("Automation");
			String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 63, 4);
			click(UploadFolder);
			uploadFile(File1);
			setProjectName(projectName);
			ExtentReportUtil.logInfo("Project Name is set to: " + projectName);
			int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 62 , 4 );
			selectTargetLang(langCount);
			ExtentReportUtil.logInfo("Target Languages are selected");
			String projectDescription = ExcelReader.getStringValue(FilePath, Sheetname, 65 , 4 );
			setProjectDescription(projectDescription);
			ExtentReportUtil.logInfo("Project Description is set to: " + projectDescription);
			String instructionPath = FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 64, 4);
			uploadInstruction(instructionPath);
			ExtentReportUtil.logInfo("Instruction file is uploaded successfully");
			clickRequestBtn();
			ExtentReportUtil.logPass("Project request is submitted successfully");
			wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessageLocator));
			LogoutfromApplication(User_Profile_Icon, Logout, Logout_YES);
					
		}
	  
	
	

}
