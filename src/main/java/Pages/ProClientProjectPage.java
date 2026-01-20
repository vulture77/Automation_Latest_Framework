package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ExcelReader;
import utils.ExtentReportUtil;

public class ProClientProjectPage extends BasePage{

	public ProClientProjectPage(WebDriver driver) 
	{
		super(driver);
	}
	
	private By MyProject = By.xpath("//span[text()='My Projects']");
	private By ProclientProject=By.xpath("//span[text()='Pro Client Project']");
	private By AcceptRequest = By.xpath("//button[@type='button' and @edge='end']");
	private By ClientPoc= By.xpath("//div[@id='select-clientName']");
	private By ClientPoclist = By.xpath("//ul/li[@role='option']");
	private By ServiceType= By.xpath("//div[@id='select-services']");
	private By ServiceTypelist=By.xpath("//ul/li[@role='option']");
	private By TMType = By.id("select-tmType");
	private By Tmlist = By.xpath("//ul/li[@role='option']");
	private By deliveryDate=By.xpath("(//input[@type='text'])[8]");
	private By NextBtn=By.xpath("(//div/button[2])[5]");
	private By dateBtn=By.xpath("//div[@role='presentation']/button[@tabindex='0']");
	private By OKBtn=By.xpath("//span[text()='OK']");
	private By Accept = By.xpath("//*[text()='Accept']");
	
	
	
	 
	
	public void selectDeliveryDate() throws InterruptedException {
		clickElement(deliveryDate);
		Thread.sleep(1000);
		clickElement(NextBtn);
		Thread.sleep(1000);
		clickElement(dateBtn);
		Thread.sleep(3000);
		clickElement(OKBtn);
		Thread.sleep(1000);
		
	}
	  	
	 
	 
	 public void accpetingProClientProject() throws InterruptedException {
		
		 String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
		 String FilePa=System.getProperty("user.dir");
		 String Sheetname="ProjectCreationData";
		 int indexNumber = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 85, 1);
		 String  TypeofTM = ExcelReader.getStringValue(FilePath, Sheetname, 86, 1);
		 clickElement(MyProject);
		 scrollwithJS(driver.findElement(ProclientProject));
		 clickElement(ProclientProject);
		 ExtentReportUtil.logPass("LSP navigated to Proclient Project Page successfully");
		 clickElement(AcceptRequest);
		 Thread.sleep(4000);
		 selectValueByText(ClientPoc, ClientPoclist, "jnjknk");
		 selectValueByIndex(ServiceType, ServiceTypelist, indexNumber);
		 selectValueByText(TMType, Tmlist, TypeofTM);
		 selectDeliveryDate();
		 Thread.sleep(4000);
		 scrollwithJS(driver.findElement(Accept));
		 clickElement(Accept);
		 ExtentReportUtil.logPass("LSP accepted Proclient Project successfully");
		 
	 }
	 
	 public void accpetingProClientPMProject() throws InterruptedException {
			
		 String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
		 String FilePa=System.getProperty("user.dir");
		 String Sheetname="ProjectCreationData";
		 int indexNumber = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 66, 4);
		 String  TypeofTM = ExcelReader.getStringValue(FilePath, Sheetname, 67, 4);
		 clickElement(MyProject);
		 scrollwithJS(driver.findElement(ProclientProject));
		 Thread.sleep(2000);
		 clickElement(ProclientProject);
		 ExtentReportUtil.logPass("LSP navigated to Proclient Project Page successfully");
		 clickElement(AcceptRequest);
		 Thread.sleep(4000);
		 selectValueByText(ClientPoc, ClientPoclist, "jnjknk");
		 selectValueByIndex(ServiceType, ServiceTypelist, indexNumber);
		 selectValueByText(TMType, Tmlist, TypeofTM);
		 selectDeliveryDate();
		 Thread.sleep(4000);
		 scrollwithJS(driver.findElement(Accept));
		 clickElement(Accept);
		 ExtentReportUtil.logPass("LSP accepted Proclient Project successfully");
		 
	 }

}
