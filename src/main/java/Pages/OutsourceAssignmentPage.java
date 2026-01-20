package Pages;
import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.testng.Assert;
import com.mailosaur.MailosaurException;
import utils.TestUtil;

public class OutsourceAssignmentPage extends BasePage {

	    // LSP Locators
	    By Email = By.xpath("(//input[@name='email'])[2]");
	    By Password = By.xpath("(//input[@name='password'])[2]");
	    By Login = By.xpath("(//span[text()='Sign In'])[2]");
	    By Create_Project_Button = By.xpath("//span[text()='Create Project']");
	    By Project_Name = By.name("projectName");
	    By SelectOursource = By.xpath("//span[normalize-space()='Out-Source Project']");
	    By Clicking_OK = By.xpath("//span[normalize-space()='Ok']");	    
	    By Target_Language_Dropedown = By.xpath("//div[text()='Select Target Language *']");
	    By Choose_Language = By.xpath("//div[text()='Hindi']");
	    By Service_Dropdown = By.xpath("//div[@id='select-pipeline']");
	    By Choose_Service = By.xpath("//li[normalize-space()='TranslationProofreadingEditing']");
	    By Choose_Service_MTPE_Proofreading = By.xpath("//li[normalize-space()='MTPEProofreading']");
	    By Input_Poject_File = By.cssSelector("input[type='file']");
	    String path = System.getProperty("user.dir") + "\\test-data\\ProjectCreationFiles\\Fiftywordcount.txt";
	    By Advanced_Settings = By.xpath("//span[normalize-space()='Advanced settings']");
	    By TM_Type = By.xpath("//div[@id='select-tmType']");
	    By Select_NO_TM = By.xpath("//li[normalize-space()='No TM']");
	    By Add_Task_Enable = By.xpath("//span[contains(text(),'Enable add task feature')]");
	    By Create = By.xpath("//span[text()='Create']");
	    By TMappliedoncreation = By.xpath("//div[contains(text(),'TM applied successfully')]");
	    By Publish = By.xpath("//span[normalize-space()='Publish']");
	    By Publish_YES = By.xpath("//span[normalize-space()='Yes']");
	    By Project_Overview = By.xpath("//span[normalize-space()='Project Overview']");
	    By Task_Processed_Verification = By.xpath("//div[contains(text(),'All files have been processed successfully')]"); 
	    By Add_Task = By.xpath("//span[normalize-space()='Add task']");
	    String path_1 = System.getProperty("user.dir") + "\\test-data\\ProjectCreationFiles\\Fiftywordcount_2.txt";
	    By Submit_Task = By.xpath("(//button[@type='submit'])[1]");
	    By User_Profile_Icon = By.xpath("(//*[text()='C'])[1]");
	    By Logout = By.xpath("//li[normalize-space()='Log Out']");
	    By Logout_YES = By.xpath("//span[normalize-space()='Logout']");
	    
	    	    
	    //Assignment
	    By My_Projects = By.xpath("//*[text()='My Projects']");
	    By All_Projects = By.xpath("//*[text()='All Project']");
	    By Search_Assigned_Project = By.cssSelector("input[placeholder='Search Project']");
	    By Task_List = By.xpath("//*[text()='Published']");
	    By Add_Team_Member = By.xpath("//span[contains(text(),'Add Team members')]");
	    By Add_Team_Member_MTPE = By.xpath("(//a[normalize-space()='Add Team Members'])[1]");
	    By Email_Area = By.xpath("//input[@type='text']");
	    By Email_Area_1 = By.xpath("(//input[@type='text'])[2]");
	    By Email_Area_2 = By.xpath("(//input[@type='text'])[3]");
	    By Email_Area_3 = By.xpath("(//input[@type='text'])[4]");
	    By User_Email_Address = By.xpath("//span[normalize-space()='chandan8taan@gmail.com']");   	    
	    By User_Email_Address_1 = By.xpath("//span[normalize-space()='ranjith.kumar+f@reverieinc.com']");
	    By User_Email_Address_2 = By.xpath("//span[normalize-space()='chandan.m+july24@reverieinc.com']");
	    By User_Email_Address_3 = By.xpath("//span[normalize-space()='associate_april3@reverieinc.com']");
	    By User_Email_Address_4 = By.xpath("//span[normalize-space()='associate_april3@reverieinc.com']");
	    By Wordcount = By.xpath("(//input[@id='wordCount'])[1]");
	    By Wordcount_2 = By.xpath("(//input[@id='wordCount'])[3]");
	    By Wordcount_3 = By.xpath("(//input[@id='wordCount'])[5]");
	    By Wordcount_4 = By.xpath("(//input[@id='wordCount'])[7]");
	    By Costperword = By.xpath("(//input[@id='wordCount'])[2]");
	    By Costperword_2 = By.xpath("(//input[@id='wordCount'])[4]");
	    By Costperword_3 = By.xpath("(//input[@id='wordCount'])[6]");
	    By Assign_Button = By.xpath("//span[normalize-space()='Assign Users']");
	    By Assignment_Successfull_Toaster = By.xpath("//div[contains(text(),'Invitations sent successfully')]");
	    By Choose_Assignment_Service = By.xpath("(//div[@id='select-service'])[2]");
	    By Proofreading_Service = By.xpath("(//li[contains(text(),'proofreading')])[1]");	    
	    By Close_Assignment = By.xpath("(//button[@aria-label='close'])[1]");
	    By View_Task = By.xpath("//div[@value='0']//button[@type='button']");
	    By Open_Task = By.xpath("(//td[normalize-space()='1'])[1]");
	    By File_1 = By.xpath("//td[normalize-space()='Fiftywordcount.txt']");
	    By File_2 = By.xpath("//td[normalize-space()='Fiftywordcount_2.txt']");
	    By Add_Row = By.xpath("(//button[@title='Add Row'])[1]");
	    By Filter_Assign = By.xpath("//div[@options='freelancer,lsp']//div[@role='button'][normalize-space()='All']");
	    By Filter_Associate = By.xpath("//li[normalize-space()='Associate']");
	    By Select_Role = By.xpath("(//div[@id='select-role'])[2]");
	    By Select_Role_1 = By.xpath("(//div[@id='select-role'])[3]");
	    By Select_ALL = By.xpath("//li[normalize-space()='All']");
	    
	    //Accept as LSP
	    By LSP_Assign_Team = By.xpath("//span[normalize-space()='Assign Team']");
	    By LSP_Search_Associate = By.xpath("//input[@placeholder='Search User']");
	    By LSP_Search_User = By.xpath("//span[normalize-space()='Search']");	  
	    By LSP_Add_User = By.xpath("//*[name()='path' and contains(@d,'M19 13h-6v')]");
	    By LSP_Wordcount = By.xpath("//input[@id='wordCount']");
	    By LSP_Costperword = By.xpath("//input[@id='costPerWord']");
	    By LSP_Allocate =  By.xpath("//span[normalize-space()='Allocate']");
	    By LSP_Validate_Toaster = By.xpath("//div[@class='toast-message']");
	    
	    
	    //Accept Invitation
	    By Marketplace = By.xpath("//span[normalize-space()='MarketPlace']");
	    By Invitation = By.xpath("//span[normalize-space()='Invitation']");
	    By Search_Invitation = By.xpath("//input[@placeholder='Search Invitations']");
	    By Details = By.xpath("//span[normalize-space()='Details']");
	    By Verify_Invited_Wordcount = By.xpath("//p[text()='25']");
	    By Verify_Earnings = By.xpath("//p[text()='₹ 125']");
	    By Verify_Earnings_2 = By.xpath("//p[text()='₹ 625']");
	    By Accept_Invitation = By.xpath("//button[.//span[text()='Accept']]");
	    By Confirmation = By.xpath("//span[normalize-space()='Yes']");
	    By Toastmessage = By.xpath("//div[@class='toast-message']");
	    By Close_Invitation = By.xpath("//span[normalize-space()='Close']");
	    By Close_Assignment_1 = By.xpath("(//div[@class='project-settings-close'])[1]");
	    
	    //View Project Again
	    By LSP_My_Projects = By.xpath("//span[normalize-space()='My Projects']");
	    By LSP_All_Projects = By.xpath("//span[normalize-space()='All Project']");
	    By Search_Project = By.xpath("//input[@placeholder='Search Project']");
	    By View_Project = By.xpath("//span[normalize-space()='translation']");
	    
	    	    
	    //Validators
	    By First_25_Count = By.xpath("//p[normalize-space()='Pending Word Count']/following-sibling::p[normalize-space()='25']");
	    By First_25_Count_1 = By.xpath("//p[normalize-space()='Pending Word Count']/following-sibling::p[normalize-space()='23']");
	    By Second_25_Count = By.xpath("(//p[normalize-space()='Pending Word Count']/following-sibling::p[normalize-space()='25'])[2]");

	    // Translation task buttons and statuses
	    By First_Translation_Button = By.xpath("(//button[@id='english_hindi_translation'])[1]");
	    By First_Translation_User_Email = By.xpath("//div[normalize-space()='chandan8taan@gmail.com']");
	    By First_Translation_User_Email_1 = By.xpath("//div[normalize-space()='chandan.m+july24@reverieinc.com']");
	    By First_Translation_Status_Active = By.xpath("(//span[contains(text(),'Active')])[1]");

	    By Second_Translation_Button = By.xpath("(//button[@id='english_hindi_translation'])[2]");
	    By Second_Translation_User_Email = By.xpath("//td[normalize-space()='chandan8taan@gmail.com']");
	    By Second_Translation_User_Email_1 = By.xpath("//td[normalize-space()='chandan.m+july24@reverieinc.com']");
	    By Second_Translation_Status_Accepted = By.xpath("(//span[contains(text(),'Accepted')])[1]");

	    // Proofreading task buttons and statuses
	    By First_Proofreading_Button_1 = By.xpath("(//button[@id='english_hindi_proofreading'])[1]");
	    By Deavtivate_Associate = By.xpath("(//*[name()='svg'][@role='presentation'])[35]");
	    By ConfirmDeactivationassociate = By.xpath("//span[normalize-space()='Deactivate']");
	    By First_Proofreading_Button = By.xpath("(//button[@id='english_hindi_proofreading'])[2]");
	    By Deactivated_User_1 = By.xpath("(//*[name()='svg'][@role='presentation'])[40]");
	    By Deactivate_Confirmation = By.xpath("//span[normalize-space()='Yes']");
	    By Deactivated_User_2 = By.xpath("(//*[name()='svg'][@role='presentation'])[42]");
	    By First_Proofreading_User_Email = By.xpath("//div[normalize-space()='ranjith.kumar+f@reverieinc.com']");
	    By First_Proofreading_Status_Active = By.xpath("(//span[contains(text(),'Active')])[2]");
	    By Second_Associate_Email = By.xpath("(//div[contains(text(),'associate_april3@reverieinc.com')])[2]");
	    By Reassigned_WordCount = By.xpath("(//td[normalize-space()='50'])[1]");
	    By Reassigned_Status = By.xpath("(//span[normalize-space()='Active'])[1]");
	    By Associate_Task_WC = By.xpath("(//td[normalize-space()='Fiftywordcount.txt'])[1]");
	    By Associate_Project_WC = By.xpath("//p[contains(text(),'50')]");
	    
	    By Second_Proofreading_Button = By.xpath("(//button[@id='english_hindi_proofreading'])[2]");
	    By Second_Proofreading_User_Email = By.xpath("//td[normalize-space()='ranjith.kumar+f@reverieinc.com']");
	    By Second_Proofreading_Status_Accepted = By.xpath("(//span[contains(text(),'Accepted')])[2]");


    // Constructor
    public OutsourceAssignmentPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Safe click method with multiple retry attempts and different strategies
     */
    public void safeClick(By locator) {
        safeClick(locator, 3);
    }

    public void safeClick(By locator, int maxRetries) {
        for (int i = 0; i < maxRetries; i++) {
            try {
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                
                // Try regular click first
                element.click();
                //System.out.println("✅ Successfully clicked element: " + locator.toString());
                return;
                
            } catch (ElementClickInterceptedException e) {
                System.out.println("⚠️ Click intercepted, trying JavaScript click. Attempt: " + (i + 1));
                try {
                    WebElement element = driver.findElement(locator);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                    //System.out.println("✅ JavaScript click successful: " + locator.toString());
                    return;
                } catch (Exception jsException) {
                    System.out.println("❌ JavaScript click failed: " + jsException.getMessage());
                }
                
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ Stale element, retrying. Attempt: " + (i + 1));
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
                
            } catch (TimeoutException e) {
                System.out.println("⚠️ Element not clickable within timeout. Attempt: " + (i + 1));
                if (i == maxRetries - 1) {
                    throw e;
                }
                
            } catch (Exception e) {
                System.out.println("⚠️ Unexpected error during click. Attempt: " + (i + 1) + " Error: " + e.getMessage());
                if (i == maxRetries - 1) {
                    throw e;
                }
            }
            
            // Wait before retry
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }
        
        throw new RuntimeException("Failed to click element after " + maxRetries + " attempts: " + locator.toString());
    }
    
    
    /**
     * Safe send keys method with retry mechanism
     */
    public void safeSendKeys(By locator, String text) {
        safeSendKeys(locator, text, 3);
    }
    
    public boolean isElementPresent(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    public void safeSendKeys(By locator, String text, int maxRetries) {
        for (int i = 0; i < maxRetries; i++) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                element.clear();
                element.sendKeys(text);
                //System.out.println("✅ Successfully sent keys to element: " + locator.toString());
                return;
                
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ Stale element during sendKeys, retrying. Attempt: " + (i + 1));
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
                
            } catch (Exception e) {
                System.out.println("⚠️ Error during sendKeys. Attempt: " + (i + 1) + " Error: " + e.getMessage());
                if (i == maxRetries - 1) {
                    throw e;
                }
            }
            
            // Wait before retry
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }
        
        throw new RuntimeException("Failed to send keys after " + maxRetries + " attempts: " + locator.toString());
    }

    /**
     * Safe wait for element visibility with retry
     */
    public WebElement safeWaitForElement(By locator) {
        return safeWaitForElement(locator, 3);
    }

    public WebElement safeWaitForElement(By locator, int maxRetries) {
        for (int i = 0; i < maxRetries; i++) {
            try {
                return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            } catch (TimeoutException e) {
                System.out.println("⚠️ Element not visible within timeout. Attempt: " + (i + 1));
                if (i == maxRetries - 1) {
                    throw e;
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        throw new RuntimeException("Element not found after " + maxRetries + " attempts: " + locator.toString());
    }

    // Legacy methods for backward compatibility
    public void waitAndClick(By locator) {
        safeClick(locator);
    }

    public void waitAndSendKeys(By locator, String text) {
        safeSendKeys(locator, text);
    }
    
    private String generateRandomProjectName() {
        Random random = new Random();
        int number = random.nextInt(10000);
        return String.format("Automation_Project_%04d", number);
    }


    public String AssigmentfromTaskOverviewPage() throws InterruptedException, IOException, MailosaurException {
        
        String projectName = generateRandomProjectName();
        System.out.println("Starting Apply TM flow for project: " + projectName);
        
        TestUtil.loginAsUserByRow(driver, 3);
        System.out.println("Logged in successfully");
        
        safeWaitForElement(Create_Project_Button);
        safeClick(Create_Project_Button);
        System.out.println("Clicked Create Project button");
        
        safeSendKeys(Project_Name, projectName);
        String enteredProjectName = driver.findElement(Project_Name).getAttribute("value");
        Assert.assertEquals(enteredProjectName, projectName, "❌ Project name mismatch");
        System.out.println("Entered project name: " + enteredProjectName);
        
        safeClick(SelectOursource);
        safeClick(Clicking_OK);
        safeClick(Target_Language_Dropedown);
        safeClick(Choose_Language);
        safeClick(Service_Dropdown);
        safeClick(Choose_Service);
        
        WebElement fileInput = driver.findElement(Input_Poject_File);
        fileInput.sendKeys(path);
        System.out.println("Uploaded file: " + path);
        
        safeClick(Advanced_Settings);
        safeClick(TM_Type);
        safeClick(Select_NO_TM);    
        safeClick(Create);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Task_Processed_Verification));
        System.out.println("Task processed confirmation visible");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Task_Processed_Verification));
        
        safeClick(Publish);
        safeClick(Publish_YES);
        System.out.println("Project published");
        safeClick(View_Task);
        safeClick(File_1);
        safeClick(Add_Team_Member);
        safeSendKeys(Email_Area, "chandan8taan@gmail.com"); 
        safeClick(User_Email_Address);
        safeSendKeys(Wordcount, "25");
        safeSendKeys(Costperword, "5");
        safeClick(Assign_Button);
        safeWaitForElement(Assignment_Successfull_Toaster);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Assignment_Successfull_Toaster));
        
        safeClick(Close_Assignment);
        safeClick(User_Profile_Icon);
        safeClick(Logout);
        safeClick(Logout_YES);
        
        Thread.sleep(2000);
        return enteredProjectName;
    }
    
    
    public String ProjectSetupforMTPEProofreading() throws InterruptedException, IOException, MailosaurException {
        
        String projectName = generateRandomProjectName();
        System.out.println("Starting Apply TM flow for project: " + projectName);
        
        TestUtil.loginAsUserByRow(driver, 3);
        System.out.println("Logged in successfully");
        
        safeWaitForElement(Create_Project_Button);
        safeClick(Create_Project_Button);
        System.out.println("Clicked Create Project button");
        
        safeSendKeys(Project_Name, projectName);
        String enteredProjectName = driver.findElement(Project_Name).getAttribute("value");
        Assert.assertEquals(enteredProjectName, projectName, "❌ Project name mismatch");
        System.out.println("Entered project name: " + enteredProjectName);
        
        safeClick(SelectOursource);
        safeClick(Clicking_OK);
        safeClick(Target_Language_Dropedown);
        safeClick(Choose_Language);
        safeClick(Service_Dropdown);
        safeClick(Choose_Service_MTPE_Proofreading);
        
        WebElement fileInput = driver.findElement(Input_Poject_File);
        fileInput.sendKeys(path);
        System.out.println("Uploaded file: " + path);
        
        safeClick(Advanced_Settings);
        safeClick(TM_Type);
        safeClick(Select_NO_TM);    
        safeClick(Create);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Task_Processed_Verification));
        System.out.println("Task processed confirmation visible");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Task_Processed_Verification));
        //Verify TM Applied
        safeClick(Publish);
        safeClick(Publish_YES);
        System.out.println("Project published");
        
        safeClick(User_Profile_Icon);
        safeClick(Logout);
        safeClick(Logout_YES);
        
        Thread.sleep(2000);
        return enteredProjectName;
    }
    
    public String AssigmentfromProjectOverviewPageMTPEAssocaite(String projectName) throws InterruptedException, IOException, MailosaurException {    
        
	   	TestUtil.loginAsUserByRow(driver, 3);
	   	System.out.println("Logged in successfully");
	   	safeClick(My_Projects);
        safeClick(All_Projects);

        // Enter project name
        safeSendKeys(Search_Assigned_Project, projectName);

        // Wait 1 second before pressing ENTER
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Good practice to re-interrupt
        }

        // Send ENTER key after delay
        driver.findElement(Search_Assigned_Project).sendKeys(Keys.ENTER);
        safeClick(Task_List);
        safeClick(Project_Overview);
        safeClick(Add_Team_Member_MTPE);
        safeSendKeys(Email_Area_3, "associate_april3@reverieinc.com"); 
        safeClick(User_Email_Address_4);
        safeSendKeys(Wordcount_4, "50");
        safeClick(Assign_Button);
        safeWaitForElement(Assignment_Successfull_Toaster);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Assignment_Successfull_Toaster));
        
        safeClick(Close_Assignment_1);
        safeClick(First_Proofreading_Button_1);
        safeClick(Second_Associate_Email);
        safeClick(Second_Associate_Email);
        String firstProofreadingUser = driver.findElement(Second_Associate_Email).getText();
        System.out.println("Second Proofreading User: " + firstProofreadingUser);
        Assert.assertTrue(firstProofreadingUser.contains("associate_april3@reverieinc.com"), "First Proofreading User Email invalid");
        
        safeClick(Reassigned_WordCount);
        String reassignedwc = driver.findElement(Reassigned_WordCount).getText();
        Assert.assertEquals("50", reassignedwc);
        System.out.println("Allocated Wordcount " + reassignedwc);
        
        safeClick(Reassigned_Status);
        String firstProofreadingStatus = driver.findElement(Reassigned_Status).getText();
        Assert.assertEquals("Active", firstProofreadingStatus);
        
        safeClick(User_Profile_Icon);
        safeClick(Logout);
        safeClick(Logout_YES);
        
        Thread.sleep(2000);
      
		return projectName;
        
    }
    
    
    public String VerifyAssociateWordcount(String projectName) throws InterruptedException, IOException, MailosaurException {    
        
    	TestUtil.loginAsUserByRow(driver, 7);
	   	System.out.println("Logged in successfully");
	   	safeClick(My_Projects);
        safeClick(All_Projects);

        // Enter project name
        safeSendKeys(Search_Assigned_Project, projectName);

        // Wait 1 second before pressing ENTER
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Good practice to re-interrupt
        }

        // Send ENTER key after delay
        driver.findElement(Search_Assigned_Project).sendKeys(Keys.ENTER);
        safeClick(Open_Task);
        safeClick(Associate_Task_WC);
	    safeClick(Associate_Project_WC);
        
		return projectName;
        
    }
        
	   	
    
	   	

   public String AssigmentfromProjectOverviewPageMTPE(String projectName) throws InterruptedException, IOException, MailosaurException {    
        
	   	TestUtil.loginAsUserByRow(driver, 3);
	   	System.out.println("Logged in successfully");
	   	   	
	   	safeClick(My_Projects);
        safeClick(All_Projects);

        // Enter project name
        safeSendKeys(Search_Assigned_Project, projectName);

        // Wait 1 second before pressing ENTER
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Good practice to re-interrupt
        }

        // Send ENTER key after delay
        driver.findElement(Search_Assigned_Project).sendKeys(Keys.ENTER);
        safeClick(Task_List);
        safeClick(Project_Overview);
        safeClick(Add_Team_Member_MTPE);
        safeSendKeys(Email_Area, "chandan.m+july24@reverieinc.com"); 
        safeClick(User_Email_Address_2);
        safeSendKeys(Wordcount, "10");
        safeSendKeys(Costperword, "5");
        safeClick(Assign_Button);
        safeWaitForElement(Assignment_Successfull_Toaster);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Assignment_Successfull_Toaster));
        
        safeClick(Add_Row);
        safeClick(Select_Role);
        safeClick(Select_ALL);
        safeSendKeys(Email_Area_1, "chandan8taan@gmail.com"); 
        safeClick(User_Email_Address);
        safeSendKeys(Wordcount_2, "10");
        safeSendKeys(Costperword_2, "5");
        safeClick(Assign_Button);
        safeWaitForElement(Assignment_Successfull_Toaster);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Assignment_Successfull_Toaster));
        
        safeClick(Add_Row);
        safeClick(Select_Role_1);
        safeClick(Select_ALL);
        safeSendKeys(Email_Area_2, "associate_april3@reverieinc.com"); 
        safeClick(User_Email_Address_3);
        safeSendKeys(Wordcount_3, "10");
        safeClick(Assign_Button);
        safeWaitForElement(Assignment_Successfull_Toaster);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Assignment_Successfull_Toaster));
  
        safeClick(User_Profile_Icon);
        safeClick(Logout);
        safeClick(Logout_YES);    
        Thread.sleep(2000);
		return path;
       
    }
    
    public String AssigmentfromTaskOverviewPageAddTask() throws InterruptedException, IOException, MailosaurException {
        
        String projectName = generateRandomProjectName();
        System.out.println("Starting Apply TM flow for project: " + projectName);
        
        TestUtil.loginAsUserByRow(driver, 3);
        System.out.println("Logged in successfully");
        
        safeWaitForElement(Create_Project_Button);
        safeClick(Create_Project_Button);
        System.out.println("Clicked Create Project button");
        
        safeSendKeys(Project_Name, projectName);
        String enteredProjectName = driver.findElement(Project_Name).getAttribute("value");
        Assert.assertEquals(enteredProjectName, projectName, "❌ Project name mismatch");
        System.out.println("Entered project name: " + enteredProjectName);
        
        safeClick(SelectOursource);
        safeClick(Clicking_OK);
        safeClick(Target_Language_Dropedown);
        safeClick(Choose_Language);
        safeClick(Service_Dropdown);
        safeClick(Choose_Service);
        
        WebElement fileInput = driver.findElement(Input_Poject_File);
        fileInput.sendKeys(path);
        System.out.println("Uploaded file: " + path);
        
        safeClick(Advanced_Settings);
        safeClick(TM_Type);
        safeClick(Select_NO_TM);  
        safeClick(Add_Task_Enable);       
        safeClick(Create);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Task_Processed_Verification));
        System.out.println("Task processed confirmation visible");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Task_Processed_Verification));
        
        safeClick(Publish);
        safeClick(Publish_YES);
        System.out.println("Project published");
        safeClick(View_Task);
        safeClick(Add_Task);
        
        WebElement fileInput_1 = driver.findElement(Input_Poject_File);
        fileInput_1.sendKeys(path_1);
        System.out.println("Uploaded file: " + path_1);
        safeClick(Submit_Task);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Task_Processed_Verification));
        System.out.println("Task processed confirmation visible");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Task_Processed_Verification));
        
        
        safeClick(File_2);
        safeClick(Add_Team_Member);
        safeSendKeys(Email_Area, "chandan.m+july24@reverieinc.com"); 
        safeClick(User_Email_Address_2);
        safeSendKeys(Wordcount, "25");
        safeSendKeys(Costperword, "5");
        safeClick(Assign_Button);
        safeWaitForElement(Assignment_Successfull_Toaster);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Assignment_Successfull_Toaster));
        
        safeClick(Close_Assignment);
        safeClick(User_Profile_Icon);
        safeClick(Logout);
        safeClick(Logout_YES);
        
        Thread.sleep(2000);
        return enteredProjectName;
    }

        
    public void acceptProjectAsFreelancer(String projectName, boolean verifyDetails) throws InterruptedException {
        
    	TestUtil.loginAsUserByRow(driver, 6);
        System.out.println("Logged in successfully");
        safeClick(Marketplace);
        safeClick(Invitation);
        safeClick(Search_Invitation);
        safeSendKeys(Search_Invitation, projectName);

        Thread.sleep(1000);
        driver.findElement(Search_Invitation).sendKeys(Keys.ENTER);
        safeClick(Details);

        if (verifyDetails) {
            safeClick(Verify_Invited_Wordcount);
            String invitedWordcount = driver.findElement(Verify_Invited_Wordcount).getText();
            Assert.assertEquals("25", invitedWordcount);
            System.out.println("Freelancer Invited Wordcount: " + invitedWordcount);

            safeClick(Verify_Earnings);
            String generatedEarnings = driver.findElement(Verify_Earnings).getText();
            Assert.assertEquals("₹ 125", generatedEarnings);
            System.out.println("Freelancer Earnings: " + generatedEarnings);
        }

        safeClick(Accept_Invitation);
        safeClick(Confirmation);
        safeClick(Toastmessage);
        safeClick(Close_Invitation);
        logoutUser();
        System.out.println("Freelancer logged out after accepting project");
        Thread.sleep(2000);
    }

    public void acceptProjectAsLSPandAssignAssociates(String projectName, boolean verifyDetails) throws InterruptedException {
       
    	TestUtil.loginAsUserByRow(driver, 11);
        System.out.println("Logged in successfully");
        safeClick(Marketplace);
        safeClick(Invitation);
        safeClick(Search_Invitation);
        safeSendKeys(Search_Invitation, projectName);

        Thread.sleep(1000);
        driver.findElement(Search_Invitation).sendKeys(Keys.ENTER);
        safeClick(Details);

        if (verifyDetails) {
            safeClick(Verify_Invited_Wordcount);
            String invitedWordcount = driver.findElement(Verify_Invited_Wordcount).getText();
            Assert.assertEquals("25", invitedWordcount);
            System.out.println("LSP Invited Wordcount: " + invitedWordcount);

            safeClick(Verify_Earnings_2);
            String generatedEarnings = driver.findElement(Verify_Earnings_2).getText();
            Assert.assertEquals("₹ 625", generatedEarnings);
            System.out.println("LSP Earnings: " + generatedEarnings);
        }

        safeClick(Accept_Invitation);
        safeClick(LSP_Assign_Team);
        safeClick(Filter_Assign);
        safeClick(Filter_Associate);
        safeSendKeys(LSP_Search_Associate, "chandan.m+julyassociate2@reverieinc.com");
        safeClick(LSP_Search_User);
        safeClick(LSP_Search_User);
        safeClick(LSP_Add_User);
        safeSendKeys(LSP_Wordcount, "5");
        safeClick(LSP_Allocate);
        safeClick(LSP_Validate_Toaster);
        safeClick(Close_Invitation);
        logoutUser();
        System.out.println("LSP logged out after accepting project and assigning an Associate");
        Thread.sleep(2000);
    }

    private void logoutUser() {
        safeClick(User_Profile_Icon);
        safeClick(Logout);
        safeClick(Logout_YES);
    }
		
	
	public void loginAsCreatorAndOpenProject(String projectName, String fileToClick) throws InterruptedException {
	    
	    TestUtil.loginAsUserByRow(driver, 3);
	    System.out.println("Logged back in as project creator");

	    safeClick(LSP_My_Projects);
	    safeClick(LSP_All_Projects);
	    safeSendKeys(Search_Project, projectName);

	    Thread.sleep(1000); // short delay for search box update
	    driver.findElement(Search_Project).sendKeys(Keys.ENTER);

	    safeClick(View_Project);

	    // ✅ Decide which file(s) to click
	    if ("file1".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_1);
	    } else if ("file2".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_2);
	    } else if ("both".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_1);
	        safeClick(File_2);
	    } else {
	        System.out.println("⚠ No file clicked — parameter did not match file1, file2, or both");
	    }

	    safeClick(Add_Team_Member);
	    safeClick(Choose_Assignment_Service);
	    safeClick(Proofreading_Service);

	    safeSendKeys(Email_Area_1, "chandan8taan@gmail.com");
	    safeClick(User_Email_Address);
	    WebElement toast = safeWaitForElement(Toastmessage);
	    String toastText = toast.getText();
	    System.out.println("Toast Message: " + toastText);
	    Assert.assertTrue(toastText.contains("User is assigned at translation round"),"Expected toast message not found! Actual: " + toastText);

	    safeSendKeys(Email_Area_1, "ranjith.kumar+f@reverieinc.com");
	    Thread.sleep(1000);
	    safeClick(User_Email_Address_1);
	    WebElement toast_1 = safeWaitForElement(Toastmessage);
	    String toastText_1 = toast_1.getText();
	    System.out.println("Toast Message: " + toastText_1);

	    safeSendKeys(Wordcount_2, "25");
	    safeSendKeys(Costperword_2, "5");
	    safeClick(Assign_Button);

	    safeWaitForElement(Assignment_Successfull_Toaster);
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(Assignment_Successfull_Toaster));

	    safeClick(Close_Assignment);
	    safeClick(User_Profile_Icon);
	    safeClick(Logout);
	    safeClick(Logout_YES);
	    Thread.sleep(2000);
	}	
	
	public void CreatorDeactivatingRolesandReassigning(String projectName) throws InterruptedException {
	
		TestUtil.loginAsUserByRow(driver, 3);
	    System.out.println("Logged back in as project creator");

	    safeClick(LSP_My_Projects);
	    safeClick(LSP_All_Projects);
	    safeSendKeys(Search_Project, projectName);

	    Thread.sleep(1000); // short delay for search box update
	    driver.findElement(Search_Project).sendKeys(Keys.ENTER);

        safeClick(Task_List);
        safeClick(Project_Overview);
        Thread.sleep(500);
        safeClick(First_Proofreading_Button_1);
        safeClick(Deavtivate_Associate);
        safeClick(ConfirmDeactivationassociate);
        safeClick(First_Proofreading_Button);
        safeClick(Deactivated_User_1);
        safeClick(Deactivate_Confirmation);
        safeClick(Deactivated_User_2);
        safeClick(Deactivate_Confirmation);
        safeClick(User_Profile_Icon);
        safeClick(Logout);
        safeClick(Logout_YES);
        Thread.sleep(2000);
        
        
        //span[normalize-space()='Deactivate']
        
	    
	   
		
	}
	
	public void AcceptProjectasFreelancertwo(String projectName) throws InterruptedException {
    	
    	TestUtil.loginAsUserByRow(driver, 10);
        System.out.println("Logged in successfully");
        safeClick(Marketplace);
        safeClick(Invitation);
        safeClick(Search_Invitation);
        safeSendKeys(Search_Invitation, projectName);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
       
        driver.findElement(Search_Invitation).sendKeys(Keys.ENTER);
        safeClick(Details);
        
        safeClick(Verify_Invited_Wordcount);
        String firstinvitedwordcount_2 = driver.findElement(Verify_Invited_Wordcount).getText();
        Assert.assertEquals("25", firstinvitedwordcount_2);
        System.out.println("Second Translation User: " + firstinvitedwordcount_2);
        
        safeClick(Verify_Earnings_2); 
        String firstgeneratedearnings_2 = driver.findElement(Verify_Earnings_2).getText();
        Assert.assertEquals("₹ 625", firstgeneratedearnings_2);
        System.out.println("Second Translation User: " + firstgeneratedearnings_2);
        
        safeClick(Accept_Invitation);
        safeClick(Confirmation);
        safeClick(Toastmessage);
        safeClick(Close_Invitation);
        safeClick(User_Profile_Icon);
        safeClick(Logout);
        safeClick(Logout_YES);
        System.out.println("Freelancer logged out after accepting project");
        Thread.sleep(2000);
	}
	
	
	public void loginAsCreatorAndValidateActions(String projectName, String fileToClick) throws InterruptedException {
	    
	    TestUtil.loginAsUserByRow(driver, 3);
	    System.out.println("Logged back in as project creator");

	    safeClick(LSP_My_Projects);
	    safeClick(LSP_All_Projects);
	    safeSendKeys(Search_Project, projectName);

	    Thread.sleep(1000); // short delay for search box update
	    driver.findElement(Search_Project).sendKeys(Keys.ENTER);

	    safeClick(View_Project);

	   
	    if ("file1".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_1);
	    } else if ("file2".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_2);
	    } else if ("both".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_1);
	        safeClick(File_2);
	    } else {
	        System.out.println("⚠ No file clicked — parameter did not match file1, file2, or both");
	    }

	    safeClick(First_25_Count);
	    String first25Text = driver.findElement(First_25_Count).getText();
	    System.out.println("First 25 Count: " + first25Text);
	    Assert.assertTrue(!first25Text.isEmpty(), "First 25 Count text is empty");

        safeClick(Second_25_Count);
        String second25Text = driver.findElement(Second_25_Count).getText();
        System.out.println("Second 25 Count: " + second25Text);
        Assert.assertTrue(!second25Text.isEmpty(), "Second 25 Count text is empty");
        
        safeClick(First_Translation_Button);
        String firstTranslationBtnText = driver.findElement(First_Translation_Button).getText();
        Assert.assertTrue(!firstTranslationBtnText.isEmpty(), "First Translation Button text is empty");

        safeClick(First_Translation_User_Email);
        String firstTranslationUser = driver.findElement(First_Translation_User_Email).getText();
        System.out.println("First Translation User: " + firstTranslationUser);        
        Assert.assertTrue(firstTranslationUser.contains("chandan8taan@gmail.com"), "First Translation User Email invalid");

        safeClick(First_Translation_Status_Active);
        String firstTranslationStatus = driver.findElement(First_Translation_Status_Active).getText();
        Assert.assertEquals("Active", firstTranslationStatus);
        
        
        // Second Translation
        safeClick(Second_Translation_Button);
        String secondTranslationBtnText = driver.findElement(Second_Translation_Button).getText();
        Assert.assertTrue(!secondTranslationBtnText.isEmpty(), "Second Translation Button text is empty");

        safeClick(Second_Translation_User_Email);
        String secondTranslationUser = driver.findElement(Second_Translation_User_Email).getText();
        System.out.println("Second Translation User: " + secondTranslationUser);
        Assert.assertTrue(secondTranslationUser.contains("chandan8taan@gmail.com"), "Second Translation User Email invalid");

        safeClick(Second_Translation_Status_Accepted);
        String secondTranslationStatus = driver.findElement(Second_Translation_Status_Accepted).getText();
        Assert.assertEquals("Accepted", secondTranslationStatus);

        // Proofreading Section
        safeClick(First_Proofreading_Button_1);
        String firstProofreadingBtnText = driver.findElement(First_Proofreading_Button_1).getText();        
        Assert.assertTrue(!firstProofreadingBtnText.isEmpty(), "First Proofreading Button text is empty");

        safeClick(First_Proofreading_User_Email);
        String firstProofreadingUser = driver.findElement(First_Proofreading_User_Email).getText();
        System.out.println("First Proofreading User: " + firstProofreadingUser);
        Assert.assertTrue(firstProofreadingUser.contains("ranjith.kumar+f@reverieinc.com"), "First Proofreading User Email invalid");

        safeClick(First_Proofreading_Status_Active);
        String firstProofreadingStatus = driver.findElement(First_Proofreading_Status_Active).getText();
        Assert.assertEquals("Active", firstProofreadingStatus);

        // Second Proofreading
        safeClick(Second_Proofreading_Button);
        String secondProofreadingBtnText = driver.findElement(Second_Proofreading_Button).getText();
        Assert.assertTrue(!secondProofreadingBtnText.isEmpty(), "Second Proofreading Button text is empty");

        safeClick(Second_Proofreading_User_Email);
        String secondProofreadingUser = driver.findElement(Second_Proofreading_User_Email).getText();
        System.out.println("Second Proofreading User: " + secondProofreadingUser);
        Assert.assertTrue(secondProofreadingUser.contains("ranjith.kumar+f@reverieinc.com"), "Second Proofreading User Email invalid");

        safeClick(Second_Proofreading_Status_Accepted);
        String secondProofreadingStatus = driver.findElement(Second_Proofreading_Status_Accepted).getText();
        Assert.assertEquals("Accepted", secondProofreadingStatus);       
        
	}
	
	public void loginAsCreatorAndValidateActionsonLSPAssignment(String projectName, String fileToClick) throws InterruptedException {
	    
	    TestUtil.loginAsUserByRow(driver, 3);
	    System.out.println("Logged back in as project creator");

	    safeClick(LSP_My_Projects);
	    safeClick(LSP_All_Projects);
	    safeSendKeys(Search_Project, projectName);

	    Thread.sleep(1000); // short delay for search box update
	    driver.findElement(Search_Project).sendKeys(Keys.ENTER);

	    safeClick(View_Project);

	   
	    if ("file1".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_1);
	    } else if ("file2".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_2);
	    } else if ("both".equalsIgnoreCase(fileToClick)) {
	        safeClick(File_1);
	        safeClick(File_2);
	    } else {
	        System.out.println("⚠ No file clicked — parameter did not match file1, file2, or both");
	    }

	    safeClick(First_25_Count_1);
	    String first25Text = driver.findElement(First_25_Count_1).getText();
	    System.out.println("First 25 Count: " + first25Text);
	    Assert.assertTrue(!first25Text.isEmpty(), "First 25 Count text is empty");
        
        safeClick(First_Translation_Button);
        String firstTranslationBtnText = driver.findElement(First_Translation_Button).getText();
        Assert.assertTrue(!firstTranslationBtnText.isEmpty(), "First Translation Button text is empty");

        safeClick(First_Translation_User_Email_1);
        String firstTranslationUser = driver.findElement(First_Translation_User_Email_1).getText();
        System.out.println("First Translation User: " + firstTranslationUser);        
        Assert.assertTrue(firstTranslationUser.contains("chandan.m+july24@reverieinc.com"), "First Translation User Email invalid");

        safeClick(First_Translation_Status_Active);
        String firstTranslationStatus = driver.findElement(First_Translation_Status_Active).getText();
        Assert.assertEquals("Active", firstTranslationStatus);
        
        safeClick(Second_Translation_Button);
        String secondTranslationBtnText = driver.findElement(Second_Translation_Button).getText();
        Assert.assertTrue(!secondTranslationBtnText.isEmpty(), "Second Translation Button text is empty");
        
        safeClick(Second_Translation_User_Email_1);
        String secondTranslationUser = driver.findElement(Second_Translation_User_Email_1).getText();
        System.out.println("Second Translation User: " + secondTranslationUser);
        Assert.assertTrue(secondTranslationUser.contains("chandan.m+july24@reverieinc.com"), "Second Translation User Email invalid");

        safeClick(Second_Translation_Status_Accepted);
        String secondTranslationStatus = driver.findElement(Second_Translation_Status_Accepted).getText();
        Assert.assertEquals("Accepted", secondTranslationStatus);
	
	}
}