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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.testng.Assert;
import com.mailosaur.MailosaurException;
import utils.TestUtil;

public class ApplyNMTTaskOverviewPage extends BasePage {

    // LSP Locators
    By Email = By.xpath("(//input[@name='email'])[2]");
    By Password = By.xpath("(//input[@name='password'])[2]");
    By Login = By.xpath("(//span[text()='Sign In'])[2]");
    By Create_Project_Button = By.xpath("//span[text()='Create Project']");
    By Project_Name = By.name("projectName");
    By Target_Language_Dropedown = By.xpath("//div[text()='Select Target Language *']");
    By Choose_Language = By.xpath("//div[text()='Hindi']");
    By Service_Dropdown = By.xpath("//div[@id='select-pipeline']");
    By Choose_Service = By.xpath("//li[normalize-space()='TranslationProofreadingEditing']");
    By Input_Poject_File = By.cssSelector("input[type='file']");
    String path = System.getProperty("user.dir") + "\\test-data\\ProjectCreationFiles\\Fiftywordcount.txt";
    String path_1 = System.getProperty("user.dir") + "\\test-data\\ProjectCreationFiles\\Fiftywordcount_2.txt";
    By Advanced_Settings = By.xpath("//span[normalize-space()='Advanced settings']");
    By TM_Type = By.xpath("//div[@id='select-tmType']");
    By Select_NO_TM = By.xpath("//li[normalize-space()='No TM']");
    By Create = By.xpath("//span[text()='Create']");
    By TMappliedoncreation = By.xpath("//div[contains(text(),'TM applied successfully')]");
    By Publish = By.xpath("//span[normalize-space()='Publish']");
    By Publish_YES = By.xpath("//span[normalize-space()='Yes']");
    By Add_Task_Enable = By.xpath("//span[contains(text(),'Enable add task feature')]");
    By View_Task = By.xpath("//div[@value='0']//button[@type='button']");
    By File_1 = By.xpath("//td[normalize-space()='Fiftywordcount.txt']");
    By Apply_NMT_Task = By.xpath("//span[normalize-space()='Apply NMT']");
    By Apply_NMT_on_Lang = By.xpath("//span[normalize-space()='Apply']");
    By Remove_NMT = By.xpath("//span[normalize-space()='Remove NMT']");
    By Verify_NMT_Removed = By.xpath("//div[@class='toast-message'][normalize-space()='NMT has been removed successfully for hindi language']");
    By Reapply_NMT = By.xpath("  //span[normalize-space()='Re-apply']");
   
    By NMT_Applied_Successfully = By.xpath("//div[@class='toast-message'][normalize-space()='NMT has been applied successfully for hindi language']");	  
    By Return_Tasklist_File_1 = By.xpath("//a[normalize-space()='Fiftywordcount.txt']");
    By Add_New_Task = By.xpath("//span[normalize-space()='Add task']");
    By Task_Submit = By.xpath("//button[@type='submit']");
    By Task_Processed_Verification = By.xpath("//div[contains(text(),'All files have been processed successfully')]");
    By File_2 = By.xpath("//td[normalize-space()='Fiftywordcount_2.txt']");
    By Return_Tasklist_File_2 = By.xpath("//a[normalize-space()='Fiftywordcount_2.txt']");
    By Project_Overview = By.xpath("//span[normalize-space()='Project Overview']");
    
    //NMT Validation on Report
    By Report = By.xpath("//a[contains(text(),'Report')]");
    By Filter = By.xpath("(//div[contains(@class,'css-1hwfws3')])[3]");
    By ChooseNMT = By.xpath("//div[contains(text(),'Nmt')]");
    By selectAllTasks = By.xpath("//span[contains(text(),'Select All')]");
    By submitreport = By.xpath("//span[normalize-space()='Submit']");
    By ChooseFilesdropdown = By.xpath("(//div[@role='button' and @aria-haspopup='true'])[1]");
    By Selectallfiles = By.xpath("//span[text()='Select All']");
    By Reportheader = By.xpath("//h5[normalize-space()='report']");
    By verify_nmt_label = By.xpath("(//td[contains(text(),'nmt-reverie')])[1]");  
    By verify_nmtapplied_segment_number = By.xpath("//span[normalize-space()='1-10 of 98']");

  
  


    // Constructor
    public ApplyNMTTaskOverviewPage(WebDriver driver) {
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


    public String AppyTMfromTaskPage() throws InterruptedException, IOException, MailosaurException {
        String projectName = generateRandomProjectName();
        System.out.println("➡️ Starting Apply TM flow for project: " + projectName);

        TestUtil.loginAsUserByRow(driver, 3);
        System.out.println("✅ Logged in successfully");

        safeWaitForElement(Create_Project_Button);
        safeClick(Create_Project_Button);
        System.out.println("✅ Clicked Create Project button");

        safeSendKeys(Project_Name, projectName);
        String enteredProjectName = driver.findElement(Project_Name).getAttribute("value");
        Assert.assertEquals(enteredProjectName, projectName, "❌ Project name mismatch");
        System.out.println("✅ Entered project name: " + enteredProjectName);

        safeClick(Target_Language_Dropedown);
        safeClick(Choose_Language);
        safeClick(Service_Dropdown);
        safeClick(Choose_Service);

        WebElement fileInput = driver.findElement(Input_Poject_File);
        fileInput.sendKeys(path);
        System.out.println("✅ Uploaded file: " + path);

        safeClick(Advanced_Settings);
        safeClick(TM_Type);
        safeClick(Select_NO_TM);
        safeClick(Add_Task_Enable);

        safeClick(Create);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Task_Processed_Verification));
        System.out.println("✅ Task processed confirmation visible");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Task_Processed_Verification));

        safeClick(Publish);
        safeClick(Publish_YES);
        System.out.println("✅ Project published");

        safeClick(View_Task);
        safeClick(File_1);
        safeClick(Apply_NMT_Task);
        safeClick(Apply_NMT_on_Lang);

        wait.until(ExpectedConditions.visibilityOfElementLocated(NMT_Applied_Successfully));
        System.out.println("✅ NMT applied successfully for File 1");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(NMT_Applied_Successfully));
        
        safeClick(Remove_NMT);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Verify_NMT_Removed));
        System.out.println("✅ NMT removed successfully for File 1");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Verify_NMT_Removed));
        safeClick(Reapply_NMT);
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(NMT_Applied_Successfully));
        System.out.println("✅ NMT applied successfully for File 1");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(NMT_Applied_Successfully));
        
        safeClick(Return_Tasklist_File_1);
        safeClick(Add_New_Task);
        WebElement fileInput_1 = driver.findElement(Input_Poject_File);
        fileInput_1.sendKeys(path_1);
        System.out.println("✅ Uploaded second file: " + path_1);

        safeClick(Task_Submit);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Task_Processed_Verification));
        System.out.println("✅ Second task processed confirmation visible");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Task_Processed_Verification));

        safeClick(File_2);
        safeClick(Apply_NMT_Task);
        safeClick(Apply_NMT_on_Lang);

        wait.until(ExpectedConditions.visibilityOfElementLocated(NMT_Applied_Successfully));
        System.out.println("✅ NMT applied successfully for File 2");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(NMT_Applied_Successfully));

        safeClick(Project_Overview);
        safeClick(Report);
        safeClick(Filter);
        safeClick(ChooseNMT);
        safeClick(ChooseFilesdropdown);
        safeClick(Selectallfiles);

        new Actions(driver).sendKeys(Keys.ESCAPE).perform();
        safeClick(submitreport);
        System.out.println("✅ Submitted NMT report filter");

        WebElement elem1 = wait.until(ExpectedConditions.visibilityOfElementLocated(verify_nmt_label));
        Assert.assertTrue(elem1.isDisplayed(), "❌ verify_nmt_label not visible");
        System.out.println("✅ Verified NMT label presence");
        safeClick(verify_nmt_label);

        WebElement elem2 = wait.until(ExpectedConditions.visibilityOfElementLocated(verify_nmtapplied_segment_number));
        Assert.assertTrue(elem2.isDisplayed(), "❌ Segment count not visible");
        System.out.println("✅ Verified segment count label");
        safeClick(verify_nmtapplied_segment_number);

        System.out.println("🎯 Apply TM flow completed for project: " + projectName);
        return projectName;
    }
}