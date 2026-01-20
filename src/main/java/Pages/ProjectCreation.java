package Pages;

import java.awt.AWTException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utils.ExcelReader;

public class ProjectCreation extends BasePage {
	
	

    
   private By CreateProject = By.xpath("(//a[@role='button'])[2]");
   private By ProjectName = By.xpath("//input[@name='projectName']");
   private By SourceLangauge = By.xpath("//div[@id='select-sourceLanguage']");
   private By SourceLangList = By.xpath("//ul/li[@role='option']"); 
   private By RTLcheck= By.xpath("//input[@name='rtl']");
   private By TargetLang = By.xpath("//div[contains(@class, 'select__placeholder')]");
   private By TargetLangList = By.xpath("//div[contains(@id, 'react-select')]");
   private By ServiceType= By.xpath("//div[@id='select-pipeline']");
   private By ServiceTypelist=By.xpath("//ul/li[@role='option']");
   private By UploadSorce = By.xpath("(//input[@type='file'])[1]");
   private By AdvancedSett = By.xpath("//span[contains(text(), 'Advanced settings')]");
   private By ClientName = By.xpath("//div[@id='select-clientName']");
   private By ClientList = By.xpath("//ul/li[@role='option']");
   private By ClientPoc= By.xpath("//div[@id='select-clientPoc']");
   private By ClientPoclist = By.xpath("//ul/li[@role='option']");
   private By DM = By.xpath("//div[@id='select-clientRm']");
   private By DMList= By.xpath("//ul/li[@role='option']");
   private By TMType = By.id("select-tmType");
   private By Tmlist = By.xpath("//ul/li[@role='option']");
   private By DeliveryDate = By.xpath("//input[@type='text' and @readonly][1]");
   private By SelectAllIndustryTypeCheck = By.xpath("(//input[@type='checkbox'])[3]");
   private By Industrydropdwn= By.xpath("(//div[@class='select__control css-3zodhl-control'])[2]");
   private By IndustryList = By.xpath("//div[contains(@class, 'select__option')]");
   private By PM = By.id("select-allocatedTo");
   private By PMlist = By.xpath("//ul/li[@role='option']");
   private By ProjectDes=By.name("projectDescription");
   private By Instruction = By.xpath("(//input[@type='file'])[2]");
   private By CreateBtn = By.xpath("//button[@type='submit']");
   private By UploadFolder = By.xpath("(//input[@type='checkbox'])[4]");
   private By Outsource = By.xpath("//input[@value='marketplace']");
   private By OkButton = By.xpath("//span[contains(text(), 'Ok')]");
   private By Sanitize = By.xpath("//input[@name='isSanitizeTagsEnabled']");
   private By AddTask=By.xpath("//input[@name='isAddTaskEnabled']");
   private By Source_file = By.xpath("//input[@name='isAllowedSourceDownload']");
   private By Export = By.xpath("//input[@value='isAllowedExportDownload']");
   private By clearIndustry =By.xpath("(//div[contains(@class, 'select__indicator select')])[3]");
   private By Industrydrop =By.xpath("(//div[contains(@class, 'select__indicator select')])[4]");
   
   	String FilePath;
	String FilePa;
	String Sheetname;

	public ProjectCreation(WebDriver driver) {
		super(driver);
		
		
	}
    
    public void clickCreateProject() throws InterruptedException, AWTException 
    {
    	Thread.sleep(2000);
    	clickElement(CreateProject);
    	//ZoomOutUsingRobot();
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
    
    public void selectTargetLangByIndex(int[] arr) {
    	
    	selectingNoofValuesByIndex(TargetLang, TargetLangList, arr);
    	
    }
    public void selectService(int indexNumber) throws InterruptedException, AWTException 
    {
    	ZoomOutUsingRobot();
    	selectValueByIndex(ServiceType, ServiceTypelist, indexNumber);
    }
    
    public void selectSourceLang(int index) throws InterruptedException 
    {
    	selectValueByIndex(SourceLangauge, SourceLangList, index);
    }

	public void uploadFile(String Path1, String Path2) throws InterruptedException 
    {
		uploadingFile(UploadSorce, Path1);
    	Thread.sleep(1000);
    	uploadingFile(UploadSorce, Path2);
    }
	
	public void uploadFolder(String path) throws InterruptedException {
		uploadingFile(UploadSorce, path);	
	}

	public void selectUploadFolder() throws InterruptedException {
		Thread.sleep(2000);
		wait.until(ExpectedConditions.presenceOfElementLocated(UploadFolder));
		driver.findElement(UploadFolder).click();
		//clickUsingActions(UploadFolder);
	}
	
	public void selectOutsource() throws InterruptedException {
		Thread.sleep(2000);
		//clickUsingActions(Outsource);
		//click(Outsource);
		driver.findElement(Outsource).click();
	}
	
	public void clickOK() throws InterruptedException {
		Thread.sleep(2000);
		click(OkButton);
		
	}
    
    public void clickAdvancedSetting() throws InterruptedException 
    {	
    	Thread.sleep(2000);
    	clickElement(AdvancedSett);
	}
    

	public void selectClient(String Name) throws InterruptedException 
    { 	
    	
       	selectValueByText(ClientName, ClientList, Name);
 	
    }
    
	
	public void selectClientPOC(String POC) throws InterruptedException 
    {
		
    	selectValueByText(ClientPoc, ClientPoclist, POC);
    	
    }
    
	//Selecting a DM
    public void selectDM(String DMName) throws InterruptedException 
    {	
    	selectValueByText(DM, DMList, DMName);
    }
    
    public void selectIndustry(int count1) throws InterruptedException 
    {
    	//UnSelect the Industry Type
    	scrollIntoViewJS(DM);
    	Actions act=new Actions(driver);
    	act.moveToElement(driver.findElement(SelectAllIndustryTypeCheck)).click().perform();
    	//clickUsingActions(SelectAllIndustryTypeCheck);
    	//clickElement(SelectAllIndustryTypeCheck);
    	//clickElement(clearIndustry);
    	selectingNoOfValues(Industrydropdwn, IndustryList, count1); 	
  
		
    }
    

	public void selectPM(String NamePM) throws InterruptedException 
    {	
    	scrollIntoViewJS(SelectAllIndustryTypeCheck);
    	selectValueByText(PM, PMlist, NamePM);
    }
    
    public void selectTM(String TypeofTM) throws InterruptedException 
    {
    	selectValueByText(TMType, Tmlist, TypeofTM);
     	
    }	
    
    public void setProjectDescription(String Desc) 
    {
    	sendKeys_ElementLocated(ProjectDes, Desc);
    }
    
    public void uploadInstruction(String path) throws InterruptedException 
    {
    	uploadingFile(Instruction, path);
    	
    }
    	  
    public void clickCreateBtn() throws AWTException 
    {
    	scrollIntoViewJS(CreateBtn);
    	clickElement(CreateBtn);
        
    }
    
    
    public String getDeliveryDate()
    {
    	return getAttributeValue(DeliveryDate, "value");
 	
    }
    
    
    //navigating to project creation page & providng project name using Faker
    public String providingProjectName() throws InterruptedException, AWTException {
    	FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
    	FilePa=System.getProperty("user.dir");
    	Sheetname="ProjectCreationData";
    	clickCreateProject();
		String projectName = getprojectNameValueUsingFaker("Automation");
		setProjectName(projectName);
		return projectName;
    	
    }
    
    //Selecting Client, POC and DM by Reading data from the Excel
    public void Selecting_Client_POC_DM(int clientrow, int PocRow, int dmRow, int Column) throws InterruptedException {
    	String Client=ExcelReader.getStringValue(FilePath, Sheetname, clientrow, Column);
		selectClient(Client);
		String ClientPOC=ExcelReader.getStringValue(FilePath, Sheetname, PocRow, Column);
		selectClientPOC(ClientPOC);
		String dmName=ExcelReader.getStringValue(FilePath, Sheetname, dmRow, Column);
		selectDM(dmName);
    	
    }
    
	public void Select_TargetLangauge_Service_UploadingFile(int langrow, int servicerow, int File1, int File2, int Column) throws InterruptedException, AWTException
	{
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, langrow , Column);
		selectTargetLang(langCount);
		int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, servicerow, Column);
		selectService(serviceIndex);	
		String File11=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, File1, Column);
		String File21=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, File2, Column);
		uploadFile(File11, File21); 	
	}
	
	public void select_Industry_PM_TM(int industryRow, int pmRow, int tmRow, int Column) throws InterruptedException {
		int NoOfindustry = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, industryRow, Column);
		selectIndustry(NoOfindustry);
		String pmName = ExcelReader.getStringValue(FilePath, Sheetname, pmRow, Column);
		selectPM(pmName);
		String tmType = ExcelReader.getStringValue(FilePath, Sheetname, tmRow, Column);
		selectTM(tmType);
	}
    public String[] providingValuestotheProjectCreation() throws InterruptedException, AWTException {
    	String projectName =providingProjectName();	
    	Select_TargetLangauge_Service_UploadingFile(3, 4, 5, 6, 1);
		clickAdvancedSetting();
		Selecting_Client_POC_DM(7, 8, 9, 1);
		String Deliverydate = getDeliveryDate();
		select_Industry_PM_TM(10, 11, 12, 1);
		String projectDescri = ExcelReader.getStringValue(FilePath, Sheetname, 13, 1);
		setProjectDescription(projectDescri);
		String InstFile = FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 14, 1);
		uploadInstruction(InstFile);
		clickCreateBtn();
		String currentDateTime = getCurrentDateTime();
		return new String[] {projectName, Deliverydate, currentDateTime, projectDescri};
		
    }
    
    
    public String[] ValuestotheProjectCreationforFolderUpload() throws InterruptedException, AWTException {
    	
    	String projectName =providingProjectName();	
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 28, 1);
		selectTargetLang(langCount);
		int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 29, 1);
		selectService(serviceIndex);	
		selectOutsource();
		clickOK();
		Thread.sleep(2000);
		selectUploadFolder();
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 30, 1);
		uploadFolder(File1);
		clickAdvancedSetting();
		String Deliverydate = getDeliveryDate();		
		String tmType = ExcelReader.getStringValue(FilePath, Sheetname, 31, 1);
		selectTM(tmType);
		clickCreateBtn();
		String currentDateTime = getCurrentDateTime();
		Thread.sleep(20000);
		return new String[] {projectName, Deliverydate, currentDateTime};		
    }
    
    public String[] providingValuestotheProjectCreationMTPE() throws InterruptedException, AWTException {
    	
    	String projectName =providingProjectName();	
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 3, 4);
		selectTargetLang(langCount);
		int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 4, 4);
		selectService(serviceIndex);	
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 5, 4);
		String File2=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 6, 4);
		uploadFile(File1, File2);	
		clickAdvancedSetting();
		Selecting_Client_POC_DM(7,8, 9, 4);
		String Deliverydate = getDeliveryDate();
		String pmName= ExcelReader.getStringValue(FilePath, Sheetname, 11, 4);
		selectPM(pmName);	
		String tmType = ExcelReader.getStringValue(FilePath, Sheetname, 12, 4);
		selectTM(tmType);
		String projectDescri = ExcelReader.getStringValue(FilePath, Sheetname, 13, 4);
		setProjectDescription(projectDescri);
		clickCreateBtn();
		String currentDateTime = getCurrentDateTime();
		Thread.sleep(20000);
		return new String[] {Deliverydate, currentDateTime, projectName};
		
    }
    
    public void providingValuestotheProjectCreationRTL() throws InterruptedException, AWTException 
    {
    	String projectName =providingProjectName();	
		click(RTLcheck);
    	//clickUsingActions(RTLcheck);
		selectTargetLangByIndex(new int[] {2, 8});
		int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 29, 4);
		selectService(serviceIndex);	
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 30, 4);
		String File2=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 31, 4);
		uploadFile(File1, File2);	
		clickAdvancedSetting();
		Selecting_Client_POC_DM(32, 33, 34, 4);
		String pmName= ExcelReader.getStringValue(FilePath, Sheetname, 36, 4);
		selectPM(pmName);	
		String tmType = ExcelReader.getStringValue(FilePath, Sheetname, 37, 4);
		selectTM(tmType);
		clickCreateBtn();
    	}
    
    
    public void providingValuestotheProjectCreationHindi() throws InterruptedException, AWTException {
    	String projectName =providingProjectName();		
    	int srcIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 44, 1);
    	int tgtIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 45, 1);
    	int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 46, 1);
    	selectSourceLang(srcIndex);
    	selectTargetLang(tgtIndex);
    	selectService(serviceIndex);
    	String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 47, 1);
    	String File2=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 48, 1);
    	uploadFile(File1, File2);	
		clickAdvancedSetting();
		Selecting_Client_POC_DM(50, 51, 52, 1);
		int NoOfindustry = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 53, 1);
		selectIndustry(NoOfindustry);
		String pmName= ExcelReader.getStringValue(FilePath, Sheetname, 54, 1);
		selectPM(pmName);	
		String tmType = ExcelReader.getStringValue(FilePath, Sheetname, 55, 1);
		selectTM(tmType);
		String projectDescri = ExcelReader.getStringValue(FilePath, Sheetname, 56, 1);
		setProjectDescription(projectDescri);
		click(Sanitize);
		click(AddTask);
		clickCreateBtn(); 	
		//clickUsingActions(Sanitize);
		//clickUsingActions(AddTask);
		//clickCreateBtn();
    }
    
    
    public void providingValuetotheProofreadingProject() throws InterruptedException, AWTException  
    {
    	String projectName =providingProjectName();	
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 44, 4);
		selectTargetLang(langCount);
		int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 45, 4);
		selectService(serviceIndex);	
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 46, 4);
		String File2=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 47, 4);
		uploadFile(File1, File2);	
		clickAdvancedSetting();
		Selecting_Client_POC_DM(49, 50, 51, 4);
		int NoOfindustry = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 52, 4);
		selectIndustry(NoOfindustry);
		String pmName= ExcelReader.getStringValue(FilePath, Sheetname, 53, 4);
		selectPM(pmName);	
		String projectDescri = ExcelReader.getStringValue(FilePath, Sheetname, 54, 4);
		setProjectDescription(projectDescri);
		String InstFile = FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 48, 4);
		uploadInstruction(InstFile);
		clickCreateBtn();
    }
    
    public void providingValuetotheProject_allChekboxesEnabled() throws InterruptedException, AWTException 
    {
    	String projectName =providingProjectName();	
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 63, 1);
		selectTargetLang(langCount);
		int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 64, 1);
		selectService(serviceIndex);	
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 65, 1);
		String File2=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 66, 1);
		uploadFile(File1, File2);	
		clickAdvancedSetting();
		Selecting_Client_POC_DM(68, 69, 70, 1);
		int NoOfindustry = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 71, 1);
		selectIndustry(NoOfindustry);
		String pmName= ExcelReader.getStringValue(FilePath, Sheetname, 72, 1);
		selectPM(pmName);	
		String tmType = ExcelReader.getStringValue(FilePath, Sheetname, 73, 1);
		selectTM(tmType);
		String projectDescri = ExcelReader.getStringValue(FilePath, Sheetname, 74, 1);
		setProjectDescription(projectDescri);
		String InstFile = FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 75, 1);
		uploadInstruction(InstFile);
		click(AddTask);
		click(Source_file);
		click(Export);
		//clickUsingActions(AddTask);
		//clickUsingActions(Source_file);
		//clickUsingActions(Export);
		clickCreateBtn();
		Thread.sleep(2000);
		 	
    }
    
    
    public String outsourceProjectCreationwithSingleFile() throws InterruptedException, AWTException 
    {
    	String projectName =providingProjectName();	
		int langCount = 11;
		selectTargetLang(langCount);
		int serviceIndex= 4;
		selectService(serviceIndex);	
		selectOutsource();
		clickOK();
		Thread.sleep(2000);
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 97, 1);
		uploadFolder(File1);
		Thread.sleep(2000);
		clickAdvancedSetting();
		String dmName=ExcelReader.getStringValue(FilePath, Sheetname, 9, 1);
		selectDM(dmName);
		String pmName= ExcelReader.getStringValue(FilePath, Sheetname, 11, 1);
		selectPM(pmName);
		clickCreateBtn();
		return projectName;
    }

    
    public String InhouseProjectCreation() throws InterruptedException, AWTException {
    	String projectName =providingProjectName();	
		int langCount = 1;
		selectTargetLang(langCount);
		int serviceIndex= 4;
		selectService(serviceIndex);	
		Thread.sleep(2000);
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 97, 1);
		uploadFolder(File1);
		Thread.sleep(2000);
		Thread.sleep(2000);
		clickAdvancedSetting();
		String dmName=ExcelReader.getStringValue(FilePath, Sheetname, 9, 1);
		selectDM(dmName);
		String pmName= ExcelReader.getStringValue(FilePath, Sheetname, 11, 1);
		selectPM(pmName);
		clickCreateBtn();	
		return projectName;
    }
    
    public void providingValuetotheProofreadingProject_Dm() throws InterruptedException, AWTException  
    {
    	String projectName =providingProjectName();	
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 44, 4);
		selectTargetLang(langCount);
		int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 45, 4);
		selectService(serviceIndex);	
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 46, 4);
		String File2=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 47, 4);
		uploadFile(File1, File2);	
		clickAdvancedSetting();
		String Client=ExcelReader.getStringValue(FilePath, Sheetname, 49, 4);
		selectClient(Client);
		String ClientPOC=ExcelReader.getStringValue(FilePath, Sheetname, 50, 4);
		selectClientPOC(ClientPOC);
		scrollwithJS(driver.findElement(PM));	
		String pmName= ExcelReader.getStringValue(FilePath, Sheetname, 53, 4);
		selectPM(pmName);
		int NoOfindustry = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 52, 4);
		selectIndustry(NoOfindustry);
		String projectDescri = ExcelReader.getStringValue(FilePath, Sheetname, 54, 4);
		setProjectDescription(projectDescri);
		String InstFile = FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 48, 4);
		uploadInstruction(InstFile);
		clickCreateBtn();
    }
    
    public void providingValuesToTranslation_Freelancer() throws InterruptedException, AWTException  
    {
    	String projectName =providingProjectName();	
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 101, 1);
		selectTargetLang(langCount);	
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 102, 1);
		uploadFolder(File1);	
		clickCreateBtn();
    }
    
    public String providingValuesToProofreading_Freelancer() throws InterruptedException, AWTException  
    {
    	String projectName =providingProjectName();	
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 101, 1);
		selectTargetLang(langCount);
		selectService(1);
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 46, 4);
		uploadFolder(File1);	
		clickCreateBtn();
		return projectName;
    }
    
    public String valuestotheProofreadingProject() throws InterruptedException, AWTException  
    {
    	String projectName =providingProjectName();	
		int langCount = ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 44, 4);
		selectTargetLang(langCount);
		int serviceIndex= ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 45, 4);
		selectService(serviceIndex);	
		String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, 46, 4);
		uploadFolder(File1);	
		clickCreateBtn();
		return projectName;
    }
  	
	private String getCurrentDateTime() 
	{
		LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.ENGLISH);

        return now.format(formatter);
    }
    
    
    
    
    
    
    
   
    
    }
    
    
    
   
    
   
    
    
    
    
    

    

    
    
        
    
    
   
    
    
    
    
    


