package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import com.github.javafaker.Faker;

import Pages.BasePage;
import utils.ExtentReportUtil;

public class CreateAssociate extends BasePage{
	Faker faker = new Faker();
	Actions act = new Actions(driver);
	  // Locators
	 By ManageAcc = By.xpath("//span[text()='Manage Account']");
	 By CreateUser = By.xpath("//span[text()='Create User']");
	 By UserName = By.xpath("//input[@name='name']");
	 By Phone = By.xpath("//input[@name='phone']");
	 By Password = By.xpath("//input[@name='password']");
	 By Email = By.xpath("//input[@name='email']");
	 By Role = By.xpath("//div[@id='select-role']");
	 By Associate = By.xpath("//li[@data-value='lsp_associate']");
	 By PM = By.xpath("//li[@data-value='lsp_projectManager']");
	 By DM = By.xpath("//li[@data-value='lsp_relationManager']");
	 By Lang = By.xpath("(//input[@type='checkbox'])[1]");
	 By Domain = By.xpath("(//input[@type='checkbox'])[2]");
	 By Txword = By.xpath("//input[@name='translitionLimit']");
	 By Pfword = By.xpath("//input[@name='proofreadsLimit']");
	 By Edword = By.xpath("//input[@name='editingLimit']");
	 By Submit = By.xpath("//button[@type='submit']");
	 By ManageUsr = By.xpath("//span[text()='Manage User']");
	 By SearchUsr = By.xpath("//input[@placeholder='Search User']");
	 By GetUser = By.xpath("//tr/td[2]");
	 By ProjLimit = By.xpath("//input[@name='projectLimit']");
	 By WordLimit = By.xpath("//input[@name='wordLimit']");
	 
	 //Constructor
	public CreateAssociate(WebDriver driver) {
	      
  	  super(driver);
  }
  
    
    public void clickManageAcc() {
       wait.until(ExpectedConditions.elementToBeClickable(ManageAcc)).click();
    }
    
    public void clickCreateUser() {
    	wait.until(ExpectedConditions.elementToBeClickable(CreateUser)).click();
    }
    
    public String getFakerName() {
    	 return faker.name().firstName() + faker.name().lastName();
    }
    
    public void setUserName(String name) {
    	//driver.findElement(UserName).sendKeys(name);
    	wait.until(ExpectedConditions.elementToBeClickable(UserName)).sendKeys(name);
    }
    
    public String getFakerPhone() {
   	 return "9" + faker.number().digits(9);
   }
    
    public void setPhoneno(String phone) {
    	driver.findElement(Phone).sendKeys(phone);
    }
    
    
    public void setPassword() {
    	driver.findElement(Password).sendKeys("Test@123");
    }
    
    public String getFakerEmail(){
    	return faker.internet().emailAddress();
    }
    
    public void setEmail(String email) {
    	driver.findElement(Email).sendKeys(email);
    }
    
    public void setRole() {
    	
    	wait.until(ExpectedConditions.elementToBeClickable(Role)).click();
    	WebElement wb = driver.findElement(Associate);
    	act.moveToElement(wb).click().perform();

    }
    
    public void setRolePM() {
    	wait.until(ExpectedConditions.elementToBeClickable(Role)).click();
    	WebElement wp = driver.findElement(PM);
    	act.moveToElement(wp).click().perform();
    }
   
    public void setRoleDM() {
    	wait.until(ExpectedConditions.elementToBeClickable(Role)).click();
    	WebElement wd = driver.findElement(DM);
    	act.moveToElement(wd).click().perform();
    }
    
    public void checkLang() {
    	driver.findElement(Lang).click();
    }
    
    public void checkDomain() {
    	driver.findElement(Domain).click();
    }
    
    public void txWord() {
    	driver.findElement(Txword).sendKeys("1000");
    }
    
    public void projLimit() {
    	//driver.findElement(ProjLimit).sendKeys("100");
    	wait.until(ExpectedConditions.elementToBeClickable(ProjLimit)).sendKeys("100");
    }
    
    public void wordLimit() {
    	driver.findElement(WordLimit).sendKeys("100000");
    }
    
    public void pfWord() {
    	driver.findElement(Pfword).sendKeys("1000");
    }
    
    public void edWord() {
    	driver.findElement(Edword).sendKeys("1000");
    }
    
    public void clickSubmit() {
    	driver.findElement(Submit).click();
    }
    
    public void clickmngeUser() {
    	
    	WebElement ww = driver.findElement(ManageUsr);
    	act.moveToElement(ww).click().perform();
    }
    
    public void searchUser(String name) {
    	
    	wait.until(ExpectedConditions.elementToBeClickable(SearchUsr)).sendKeys(name);
    	act.sendKeys(Keys.ENTER).perform();
    }
    
    public String getUserName() {
    	return driver.findElement(GetUser).getText();
    }
    
    public void assertion(String actual, String expected, String pass, String fail) {
            if (actual.equalsIgnoreCase(expected)) {
                ExtentReportUtil.logPass(pass);
            } else {
                ExtentReportUtil.logFail(fail);
                Assert.fail(fail);

            }

        }
    
   public String creatingAnAssociate() throws InterruptedException {
	   clickManageAcc();
		clickCreateUser();
		Thread.sleep(3000);
		setRole();
		String name =getFakerName();
	    setUserName(name);
	    String phone = getFakerPhone();
	    setPhoneno(phone);
	    setPassword();
		String email = getFakerEmail();
		setEmail(email);
		checkLang();
		checkDomain();
		txWord();
		pfWord();
		edWord();
		clickSubmit();
		ExtentReportUtil.logPass("Associate is created Successfully");
		Thread.sleep(5000);
		clickmngeUser();
		Thread.sleep(5000);
		searchUser(name);
		Thread.sleep(10000);
	    return name;
   }
   
   public String creatingAnPM() throws InterruptedException {
	   clickManageAcc();
		clickCreateUser();
		Thread.sleep(3000);
		setRolePM();
		String name =getFakerName();
	    setUserName(name);
	    String phone = getFakerPhone();
	    setPhoneno(phone);
	    setPassword();
		String email = getFakerEmail();
		setEmail(email);
		checkLang();
		checkDomain();
		projLimit();
		wordLimit();
		clickSubmit();
		ExtentReportUtil.logPass("PM is created Successfully");
		Thread.sleep(5000);
		clickmngeUser();
		Thread.sleep(5000);
		searchUser(name);
		Thread.sleep(10000);
	    return name;
	   
   }
   
   public String creatingAnDM() throws InterruptedException {
	   clickManageAcc();
		clickCreateUser();
		Thread.sleep(3000);
		setRoleDM();
		String name =getFakerName();
	    setUserName(name);
	    String phone = getFakerPhone();
	    setPhoneno(phone);
	    setPassword();
		String email = getFakerEmail();
		setEmail(email);
		clickSubmit();
		ExtentReportUtil.logPass("DM is created Successfully");
		Thread.sleep(5000);
		clickmngeUser();
		Thread.sleep(5000);
		searchUser(name);
		Thread.sleep(10000);
	    return name;
	   
   }
   
 }

