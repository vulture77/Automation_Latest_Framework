package Pages;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.testng.Assert;
import com.mailosaur.MailosaurException;
import utils.ExcelURLManager;
import utils.TestUtil;

public class AttachTMandValidationPage extends BasePage {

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
    String path = System.getProperty("user.dir") + "\\test-data\\ProjectCreationFiles\\Tags_Testing.docx";
    By Advanced_Settings = By.xpath("//span[normalize-space()='Advanced settings']");
    By Cleint_Dropdown = By.xpath("//div[@id='select-clientName']");
    By Choose_Client = By.xpath("//li[normalize-space()='Dexter']");
    By TM_Type = By.xpath("//div[@id='select-tmType']");
    By Select_NO_TM = By.xpath("//li[normalize-space()='No TM']");
    By Create = By.xpath("//span[text()='Create']");
    By Attach_Glossary = By.xpath("//span[normalize-space()='Attach Glossary']");
    By Search_Glossary_Input = By.xpath("//input[@placeholder='Search glossary']");
    By Attach = By.xpath("(//span[contains(text(),'Attach')])[4]");
    By Close = By.xpath("//span[normalize-space()='Close']");
    By Publish = By.xpath("//span[normalize-space()='Publish']");
    By Publish_YES = By.xpath("//span[normalize-space()='Yes']");

    
    //Attach TM
    By attachTMS = By.xpath("//span[contains(text(),'Attach TM')]");
    By searchTMFiles = By.xpath("//input[@placeholder='Search TM Files']");
    By attachButton = By.xpath("//span[normalize-space()='Attach']");
    By Report = By.xpath("//a[contains(text(),'Report')]");
    By Servicedropdown = By.xpath("(//div[contains(@class,'css-1hwfws3')])[2]");
    By ChooseTM = By.xpath("//div[contains(text(),'Tm')]");
    By selectAllTasks = By.xpath("//span[contains(text(),'Select All')]");
    By submitreport = By.xpath("//span[normalize-space()='Submit']");
    By TMappliedoncreation = By.xpath("//div[contains(text(),'TM applied successfully')]");
    By ChooseFilesdropdown = By.xpath("(//div[@role='button' and @aria-haspopup='true'])[1]");
    By Selectallfiles = By.xpath("//span[text()='Select All']");
    By Reportheader = By.xpath("//h5[normalize-space()='report']");
    By rigorElement_1 = By.xpath("//div[contains(.,'TM_Match_File_1')]");
    By rigorElement_2 = By.xpath("//div[contains(.,'TM_Match_File_2')]");


    // Constructor
    public AttachTMandValidationPage(WebDriver driver) {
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


	public String setupProjectandvalidateattachedTM() throws InterruptedException, IOException, MailosaurException {
        String projectName = generateRandomProjectName();
        TestUtil.loginAsUserByRow(driver, 3);

        safeWaitForElement(Create_Project_Button);
        safeClick(Create_Project_Button);
        safeSendKeys(Project_Name, projectName);

        Assert.assertEquals(driver.findElement(Project_Name).getAttribute("value"), projectName);
        safeClick(Target_Language_Dropedown);
        safeClick(Choose_Language);
        safeClick(Service_Dropdown);
        safeClick(Choose_Service);

        WebElement fileInput = driver.findElement(Input_Poject_File);
        fileInput.sendKeys(path);
        
        safeClick(Create);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(TMappliedoncreation));
        
        
        safeClick(attachTMS);
        Thread.sleep(1000);
        safeSendKeys(searchTMFiles, "hi_tm_match_file_1.tmx" + Keys.ENTER);
        safeClick(attachButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(TMappliedoncreation));
        
        safeClick(attachTMS);
        Thread.sleep(1000);
        safeSendKeys(searchTMFiles, "hi_tm_match_file_2.xlsx" + Keys.ENTER);
        safeClick(attachButton);        
        wait.until(ExpectedConditions.invisibilityOfElementLocated(TMappliedoncreation));
        
        safeClick(Publish);
        safeClick(Publish_YES);
        
        safeClick(Report);
        safeClick(Servicedropdown);
        safeClick(ChooseTM);
        safeClick(ChooseFilesdropdown);
        safeClick(Selectallfiles);
        Actions act = new Actions(driver);
        act.sendKeys(Keys.ESCAPE).perform();
        safeClick(submitreport);
        
        WebElement elem1 = wait.until(ExpectedConditions.visibilityOfElementLocated(rigorElement_1));
        Assert.assertTrue(elem1.isDisplayed(), "rigorElement_1 not visible");
        Assert.assertTrue(elem1.getText().contains("TM_Match_File_1"), "Text mismatch for rigorElement_1");
        safeClick(rigorElement_1);
        
        WebElement elem2 = wait.until(ExpectedConditions.visibilityOfElementLocated(rigorElement_2));
        Assert.assertTrue(elem2.isDisplayed(), "rigorElement_2 not visible");
        Assert.assertTrue(elem2.getText().contains("TM_Match_File_2"), "Text mismatch for rigorElement_2");
        safeClick(rigorElement_2);

        return projectName;
    }}