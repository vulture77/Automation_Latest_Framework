package Pages;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import com.github.javafaker.Faker;

import utils.ExtentReportUtil;

public class CreateClientPage extends BasePage{
	Faker faker = new Faker();
	Actions act = new Actions(driver);
    JavascriptExecutor js = (JavascriptExecutor) driver;
  
	
	//Locators
	By ManageAcc = By.xpath("//span[text()='Manage Account']");
	By CreateClient = By.xpath("//span[text()='Create Client']");
	By ClientName = By.xpath("//input[@name='clientName']");
	By ClientID = By.xpath("//input[@name='clientEngagementId']");
	By Dm = By.xpath("//div[@id='select-relationshipManager']");
	By SelectDM = By.xpath("//ul/li[2]");
	By CheckIndus = By.xpath("(//input[@type ='checkbox'])[2]");
	By CheckService = By.xpath("(//input[@type ='checkbox'])[3]");
	By Pm = By.xpath("//div[@id='select-projectManager']");
	By SelectPM = By.xpath("//ul/li[9]");
	By UploadInst = By.xpath("//input[@type='file']");
	By Add1 = By.xpath("//input[@name='addressLine1']");
	By Add2 = By.xpath("//input[@name='addressLine2']");
	By City = By.xpath("//input[@name='city']");
	By State = By.xpath("//div[@id='select-role']");
	By SelectState = By.xpath("//ul/li[18]");
	By ZIPCode = By.xpath("//input[@name='zipCode']");
	By AccNo = By.xpath("//input[@name='accountNumber']");
	By BankNm = By.xpath("//input[@name='bankName']");
	By BranchNm = By.xpath("//input[@name='branchName']");
	By IFSCCode = By.xpath("//input[@name='ifscCode']");
	By SWIFTCode = By.xpath("//input[@name='swiftCode']");
	By MICRCode = By.xpath("//input[@name='micrCode']");
	By ContName = By.xpath("//input[@name='contactName']");
	By Desg = By.xpath("//input[@name='designation']");
	By Loc = By.xpath("//input[@name='location']");
    By EmailID = By.xpath("//input[@name='contactEmail']");
    By MobNo = By.xpath("//input[@name='contactNumber']");
    By Create = By.xpath("//button[@type='submit']");
    By SearchClient = By.xpath("//input[@placeholder='Search Client']");
    By GetClient = By.xpath("//tr/td[1]");
    By CreateProclient = By.xpath("//input[@value='proClient']");
    By ClientEmail = By.xpath("//input[@name='clientEmail']");
    By Password = By.xpath("//input[@name='password']");
    By SrcLang = By.xpath("//div[@id='select-sourceLanguage']");
    By SelectSrcLang = By.xpath("//ul/li[@data-value='english']");
    By CheckTrgLang =  By.xpath("(//input[@type='checkbox'])[4]");
    By UniqueWc = By.xpath("//input[@name='uniqueChecked']");
    By EffWc = By.xpath("//input[@name='effectiveChecked']");
    By WcVisiblityCount = By.xpath("//input[@name='pmChecked']");
    By ManageProclient = By.xpath("//input[@value='proClient']");
    By SearchProClient = By.xpath("//input[@placeholder='Search Pro Client']");
    By GetProclient = By.xpath("//tr/td[2]");
    
	//Constructors
	public CreateClientPage(WebDriver driver) {
	      
	  	  super(driver);
	  }
	
    public void clickManageAcc() {
        wait.until(ExpectedConditions.elementToBeClickable(ManageAcc)).click();
     }
    
    public void clickCreateClient() {
        wait.until(ExpectedConditions.elementToBeClickable(CreateClient)).click();
    }
    
    public String getFakerName() {
   	    return faker.name().firstName() + faker.name().lastName();
   }
   
    public void setClientName(String clientname) {
    	wait.until(ExpectedConditions.elementToBeClickable(ClientName)).sendKeys(clientname);
    	
    }
    
    public String getFakerClientId() {
    	return faker.bothify("????");

    }
    
    public void setClientId(String clientId) {
    	wait.until(ExpectedConditions.elementToBeClickable(ClientID)).sendKeys(clientId);
    }
    
    public void setRoledm() {
         //wait.until(ExpectedConditions.elementToBeClickable(Dm)).click();
    	 WebElement element = driver.findElement(Dm);
         js.executeScript("arguments[0].click();", element);
         WebElement wl = driver.findElement(SelectDM);
     	 act.moveToElement(wl).click().perform();

    }

    public void checkIndus() {
    	driver.findElement(CheckIndus).click();
    }
    
    public void checkService() {
    	driver.findElement(CheckService).click();
    }
    
    public void setRolepm() {
    	
    	wait.until(ExpectedConditions.elementToBeClickable(Pm)).click();
    	WebElement wt = driver.findElement(SelectPM);
    	act.moveToElement(wt).click().perform(); 	
    }
    
    public void uploadInstFile() {
    	
    	String filePath = System.getProperty("user.dir") + "\\test-data\\ProjectCreationFiles\\Fiftywordcount.txt";
    	WebElement we =  driver.findElement(UploadInst);
    	scrollwithJS(we);
    	we.sendKeys(filePath);
    	
    }
    
    public String getaddress1() {
    	return faker.address().fullAddress();
    	
    }
    
    public String getaddress2() {
    	return faker.address().fullAddress();
    	
    }
    
    public void setAddress1(String add1) {
    	
    	WebElement wa1 = wait.until(ExpectedConditions.elementToBeClickable(Add1));
    	wa1.sendKeys(add1);
    }
    
    public void setAddress2(String add2) {
    	
    	WebElement wa2 = wait.until(ExpectedConditions.elementToBeClickable(Add2));
    	wa2.sendKeys(add2);
    	
    }
    
    public void selectCity() {
    	wait.until(ExpectedConditions.elementToBeClickable(City)).sendKeys("Bangalore");
    }
    
    public void selectState() throws InterruptedException {
    	WebElement wl = wait.until(ExpectedConditions.elementToBeClickable(State));
    	scrollwithJS(wl);
    	js.executeScript("arguments[0].click();", wl);
    	WebElement wt = driver.findElement(SelectState);
    	act.moveToElement(wt).click().perform();	
    }
    
    public String getZipCode() {
    	return faker.number().digits(6);
    }
    
    public void setZipCode(String zipc) {
    	WebElement wn =  wait.until(ExpectedConditions.elementToBeClickable(ZIPCode));
    	scrollwithJS(wn);
    	wn.sendKeys(zipc);
    }
    
    public String getBankAccNo() {
    	return faker.number().digits(12);
    }
    
    public void setBankAccNo(String accno) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(AccNo));
    	we.sendKeys(accno);
    }
    
    public String getBankName() {
    	return faker.company().name() + " Bank";
    }
    
    public void setBankName(String bkname) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(BankNm));
    	we.sendKeys(bkname);
    }
    
    public String getBranchName() {
    	return faker.address().cityName() + " Branch";
    }
    
    public void setBranchName(String brname) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(BranchNm));
    	we.sendKeys(brname);
    }
    
    public String getIfscCode() {
    	return "SBIN0" + new Faker().number().numberBetween(100000, 999999);
    }
    
    public void setIfscCode(String ifsc) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(IFSCCode));
    	we.sendKeys(ifsc);
    }
    
    public String getSwiftCode() {
    	return new Faker().bothify("??????##???", true).toUpperCase();
    }
    
    public void setSwiftCode(String swift) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(SWIFTCode));
    	we.sendKeys(swift);
    }
    
    public String getMICRCode() {
    	return new Faker().numerify("#########");
    }
    
    public void setMICRCode(String micr) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(MICRCode));
    	we.sendKeys(micr);
    }
    
    public String getContctName() {
    	return faker.name().firstName() + faker.name().lastName();
    }
    
    public void setContctName(String name) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(ContName));
    	we.sendKeys(name);
    }
    
    public String getDesg() {
    	return faker.job().position();
    }
    
    public void setDesg(String des) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(Desg));
    	we.sendKeys(des);
    }
    
    public String getLoc() {
    	return faker.address().cityName();
    }
    
    public void setLoc(String loc) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(Loc));
    	we.sendKeys(loc);
    }
    
    
    public String getEmail() {
    	return faker.internet().emailAddress();
    }
    
    public void setEmail(String email) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(EmailID));
    	we.sendKeys(email);
    }
    
    public String getContact() {
    	return "9" + faker.number().digits(9);
    }
    
    public void setContact(String phone) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(MobNo));
    	we.sendKeys(phone);
    }
    
    public void clickCreate() {
    	wait.until(ExpectedConditions.elementToBeClickable(Create)).click();
    	
    }
    
    public void searchClient(String clientname) {
    	wait.until(ExpectedConditions.elementToBeClickable(SearchClient)).sendKeys(clientname);
    	act.sendKeys(Keys.ENTER).perform();
    }
    
    public String getClientName() {
    	return driver.findElement(GetClient).getText();

    }
    
    public void assertion(String actual, String expected, String pass, String fail ) {
    	if(actual.equalsIgnoreCase(expected)){
    		  ExtentReportUtil.logPass(pass);
    	}else {
    		  ExtentReportUtil.logPass(fail);
    		  Assert.fail(fail);
    	}
    }
    
    public void createProclientClick() {
    	//wait.until(ExpectedConditions.elementToBeClickable(CreateProclient)).click();
    	driver.findElement(CreateProclient).click();
    }
    
    public void setClientEmail(String email) {
    	WebElement we =  wait.until(ExpectedConditions.elementToBeClickable(ClientEmail));
    	we.sendKeys(email);
    }
    
    public void setPassword() {
    	wait.until(ExpectedConditions.elementToBeClickable(Password)).sendKeys("Test@123");
    }
       
    public void setSrcLang() {
    	wait.until(ExpectedConditions.elementToBeClickable(SrcLang)).click();
    	WebElement wl = driver.findElement(SelectSrcLang);
    	act.moveToElement(wl).click().perform();
    }
    
    public void checkTrgLang() {
    	//wait.until(ExpectedConditions.elementToBeClickable(CheckTrgLang)).click();
    	driver.findElement(CheckTrgLang).click();
    }
    
    public void uniquewc() {
    	
    	//wait.until(ExpectedConditions.elementToBeClickable(UniqueWc)).click();
    	driver.findElement(UniqueWc).click();
    }
    
    public void effecwc() {
    	//wait.until(ExpectedConditions.elementToBeClickable(EffWc)).click();
    	driver.findElement(EffWc).click();
    }
    
    public void wcVisibilityCount() {
    	//wait.until(ExpectedConditions.elementToBeClickable(WcVisiblityCount)).click();
    	driver.findElement(WcVisiblityCount).click();
    }
    
    public void manageProclient() {
    	driver.findElement(ManageProclient).click();
    }
    
    public void searchProClient(String proclientname) {
    	wait.until(ExpectedConditions.elementToBeClickable(SearchProClient)).sendKeys(proclientname);
    	act.sendKeys(Keys.ENTER).perform();
    }
    
    public String getProClientName() {
    	return driver.findElement(GetProclient).getText();

    }
  
   
    public String creatingClient() throws InterruptedException {
    	clickManageAcc();
		clickCreateClient();
		Thread.sleep(3000);
		setRoledm();
		selectState();
		String clientname = getFakerName();
		setClientName(clientname);
		String clientId = getFakerClientId();
		setClientId(clientId);
		checkIndus();
		checkService();
		Thread.sleep(3000);
		setRolepm();
		uploadInstFile();
		String add1 = getaddress1();
		String add2 = getaddress2();
		setAddress1(add1);
		setAddress2(add2);
		selectCity();
		String zipc = getZipCode();
		setZipCode(zipc);
		String accno = getBankAccNo();
		setBankAccNo(accno);
		String bkname = getBankName();
		setBankName(bkname);
		String brname = getBranchName();
		setBranchName(brname);
		String ifsc = getIfscCode();
		setIfscCode(ifsc);
		String swift = getSwiftCode();
		setSwiftCode(swift);
		String micr = getMICRCode();
		setMICRCode(micr);
		String name = getContctName();
		setContctName(name);
		String des = getDesg();
		setDesg(des);
		String loc = getLoc();
		setLoc(loc);
		String email = getEmail();
		setEmail(email);
		String phone = getContact();
		setContact(phone);
		clickCreate();
		ExtentReportUtil.logPass("Client is created Successfully");
		searchClient(clientname);
		return clientname;
    }
    
  public String creatingProClient() throws InterruptedException {
    	clickManageAcc();
		clickCreateClient();
		Thread.sleep(3000);
		createProclientClick();
		Thread.sleep(3000);
		setRoledm();
		selectState();
		String proclientname = getFakerName();
		setClientName(proclientname);
		String clientId = getFakerClientId();
		setClientId(clientId);
		String email = getEmail();
		setClientEmail(email);
		setPassword();
		checkIndus();
		checkService();
		checkTrgLang();
		uploadInstFile();
		Thread.sleep(3000);
		uniquewc();
		effecwc();
		wcVisibilityCount();
		String add1 = getaddress1();
		String add2 = getaddress2();
		setAddress1(add1);
		setAddress2(add2);
		selectCity();
		String zipc = getZipCode();
		setZipCode(zipc);
		String accno = getBankAccNo();
		setBankAccNo(accno);
		String bkname = getBankName();
		setBankName(bkname);
		String brname = getBranchName();
		setBranchName(brname);
		String ifsc = getIfscCode();
		setIfscCode(ifsc);
		String swift = getSwiftCode();
		setSwiftCode(swift);
		String micr = getMICRCode();
		setMICRCode(micr);
		String name = getContctName();
		setContctName(name);
		String des = getDesg();
		setDesg(des);
		String loc = getLoc();
		setLoc(loc);
		String email1 = getEmail();
		setEmail(email1);
		String phone = getContact();
		setContact(phone);
		clickCreate();
		ExtentReportUtil.logPass("Pro-Client is created Successfully");
		Thread.sleep(3000);
		manageProclient();
		searchProClient(proclientname);
    	return proclientname;
    }
}
