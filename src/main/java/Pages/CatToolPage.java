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

public class CatToolPage extends BasePage {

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
    
    By Add_Team_Member = By.xpath("//a[normalize-space()='Add Team Members']");
    By Email_Area = By.xpath("//input[@type='text']");
    By User_Email_Address = By.xpath("//span[normalize-space()='associate_april3@reverieinc.com']");
    By Wordcount = By.xpath("//label[normalize-space()='Word Count']");
    By Assign_Button = By.xpath("//span[normalize-space()='Assign Users']");
    By Assignment_Successfull_Toaster = By.xpath("//div[contains(text(),'Successfully invited selected users')]");
    By Close_Assignment = By.xpath("//div[@class='project-settings-close']");
    By User_Profile_Icon = By.xpath("//div[text()='c']");
    By Logout = By.xpath("//li[normalize-space()='Log Out']");
    By Logout_YES = By.xpath("//span[normalize-space()='Logout']");

    // Associate Locators
    By My_Projects = By.xpath("//*[text()='My Projects']");
    By All_Projects = By.xpath("//*[text()='All Project']");
    By Search_Assigned_Project = By.cssSelector("input[placeholder='Search Project']");
    By Task_List = By.xpath("//*[text()='Published']");
    By View_Task = By.xpath("//*[text()='View']");
    By Navigate_CatTool = By.xpath("//span[normalize-space()='Start Work']");
    By Agree_Terms = By.xpath("//*[text()='Agree']");
    By Resume = By.xpath("//span[normalize-space()='Resume Work']");
    By Confirm_ALL_Button = By.xpath("//span[normalize-space()='Confirm All']");
    By NMT_Dropdown = By.xpath("//div[@role='button'][normalize-space()='Apply NMT on Full Page']");
    By Apply_ReverieNMT = By.xpath("//li[normalize-space()='Reverie NMT']");
    By NMT_Dropdown_Second_Page = By.xpath("//div[@role='button'][normalize-space()='Reverie NMT']");
    By Toast_Message_NMT_Applied = By.xpath("//div[@class='toast-message'][normalize-space()='Reverie NMT has been applied successfully on Full Page.']");
    By Toast_Message_Credits_Deducted = By.xpath("//div[contains(text(),'credits has been deducted')]");
    By Next_Page = By.xpath("//button[@aria-label='Next Page']");

    // Active Segment specific locators
    By Toast_Message_Active_Segment = By.xpath("//div[contains(text(),'Reverie NMT has been applied successfully.')]");
    By Target_Area = By.xpath("(//div[contains(@class, 'target-textarea')])[1]");
    By Reverie_NMT = By.xpath("//img[@alt='Reverie NMT']");
    By Reverie_NMT_1 = By.xpath("(//img[@alt='Reverie NMT'])[2]");
    By Confirm_Button = By.xpath("(//*[name()='svg'][@title='Confirm (CTRL + ENTER)'])[1]");
    By Draft = By.xpath("(//*[name()='svg'][@title='Save Draft (CTRL + D)'])[1]");
    By Glossary_Warning = By.xpath("(//*[name()='svg'][@title='Glossary Warnings'])[1]");
    By History = By.xpath("(//*[name()='svg'][@id='menu-notification'])[1]");
    By Translation_1 = By.xpath("(//span[@class='translated_segment'][normalize-space()='TRANSLATED'])[1]");
    By Translation_2 = By.xpath("(//span[@class='translated_segment'][normalize-space()='TRANSLATED'])[2]");
    By Translation_3 = By.xpath("(//span[@class='translated_segment'][normalize-space()='TRANSLATED'])[3]");
    
    // Filters & Status Tabs
    By Available_Filter = By.xpath("//p[normalize-space()='available']");
    By Available = By.xpath("//span[normalize-space()='available']");
    By Confirmed_Filter = By.xpath("//p[normalize-space()='confirmed']");
    By Confirmed = By.xpath("//span[normalize-space()='confirmed']");
    By Drafts_Filter = By.xpath("//p[normalize-space()='drafts']");
    By Drafts = By.xpath("//span[normalize-space()='drafts']");
    By Warnings_Filter = By.xpath("//p[normalize-space()='warnings']");
    By Warnings = By.xpath("//span[normalize-space()='warnings']");
    By GlossaryWarnings_Filter = By.xpath("//p[normalize-space()='glossaryWarnings']");
    By GlossaryWarnings = By.xpath("//span[normalize-space()='glossaryWarnings']");
    By TM_Match = By.xpath("//span[normalize-space()='tM match']");
    
    
    // Verify Filter Results
    By Available_Status = By.xpath("//span[normalize-space()='1-10 of 145']");
    By Confirmed_Status = By.xpath("//span[normalize-space()='1-3 of 3']");
    By Confirmed_1 = By.xpath("//*[contains(text(),'We call him')]");
    By Confirmed_2 = By.xpath("//*[contains(text(),'But it seems to be difficult for me7.')]");
    By Draft_Status = By.xpath("//span[normalize-space()='1-1 of 1']");
    By Drafted_1 = By.xpath("//*[contains(text(),'Hello India7')]");
    By Warning_Status = By.xpath("//span[normalize-space()='1-2 of 2']");
    By Warning_1 = By.xpath("//*[contains(text(),'But it seems to be difficult for me7.')]");
    By Glossary_Warning_Status = By.xpath("//span[normalize-space()='1-1 of 1']");
    By Glossary_Warning_1 = By.xpath("//*[contains(text(),'But it seems to be difficult for me7.')]");
    By TM_Match_Status = By.xpath("//span[normalize-space()='1-10 of 22']");
    
    //Source & Target Filters
    By Main_Filter = By.xpath("//p[normalize-space()='source']");
    By Source_Filter = By.xpath("//span[normalize-space()='source']"); 
    By Target_Filter = By.xpath("//span[normalize-space()='target']");
    By Comment_Filter = By.xpath("//span[normalize-space()='comment']");
    By Search_Segment = By.xpath("//input[@id='search_segment_input']");
    By Search_Segment_Target = By.xpath("//input[@id='search_segment_input']");
    By SearchSource_Full_Match_Pagination = By.xpath("//span[normalize-space()='1-1 of 1']");
    By SearchSource_Partial_Match_Pagination = By.xpath("//span[normalize-space()='1-2 of 2']");
    By SearchTarget_Full_Match_Pagination = By.xpath("//span[normalize-space()='1-1 of 1']");
    By SearchTarget_Partial_Match_Pagination = By.xpath("//span[normalize-space()='1-2 of 2']");
    By Source_1 = By.xpath("//*[contains(text(),'My mobile number7')]");
    By Source_2 = By.xpath("//*[contains(text(),'My gmail is')]");
    By Target_1 = By.xpath("//*[contains(text(),'This is the URL')]");
    By Target_2 = By.xpath("//*[contains(text(),'We call him')]");
    
    //Cat Tool Right Panel Actions
    By NMT_Suggestion = By.xpath("//span[contains(text(),'NMT Suggestions')]");
    By Transliteration = By.xpath("//span[contains(text(),'Transliteration')]");
    By TM_Suggestion = By.xpath("//span[contains(text(),'TM Suggestions')]");
    By References = By.xpath("//span[contains(text(),'References')]");
    By Suggestions_Tab = By.xpath("//span[normalize-space()='Suggestions']");
    By Auto_QA_QC = By.xpath("//span[normalize-space()='Automatic QA/QC']");
    By Unconfirmed_Draggable = By.xpath("//div[@id='unconfirmed_dragable']");
    By unconfirmedCountLocator = By.xpath("(//span[@class='unconfirmed_widget_count'])[1]");
    By confirmedCountLocator = By.xpath("(//span[@class='unconfirmed_widget_count'])[2]");
    By totalCountLocator = By.xpath("(//span[@class='unconfirmed_widget_count'])[3]");
    
    //CatTool Pagination
    By paginationLabel = By.xpath("//span[contains(text(),'of')]");
    By firstButton = By.xpath("//button[@aria-label='First Page']");
    By prevButton = By.xpath("//button[@aria-label='Previous Page']");
    By nextButton = By.xpath("//button[@aria-label='Next Page']");
    By lastButton = By.xpath("//button[@aria-label='Last Page']");
    By rowsPerPageToggle_five = By.xpath("(//div[contains(text(),'5')])[1]");
    By rowsPerPageToggle_ten = By.xpath("(//div[contains(text(),'10')])[1]");
    By rowsPerPageToggle_fifteen = By.xpath("(//div[contains(text(),'15')])[1]");
    By rowsPerPageToggle_twenty = By.xpath("(//div[contains(text(),'20')])[1]");
    By rowsPerPageToggle_twentyfive = By.xpath("(//div[contains(text(),'25')])[1]");
    By gotoSegmentInput = By.xpath("//input[@placeholder='Goto Segment']");
    By gotoPageInput = By.xpath("//input[@placeholder='Goto Page']");
    		


    // Constructor
    public CatToolPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Safe click method with multiple retry attempts and different strategies
     */
    public void safeClick(By locator) {
        safeClick(locator, 3);
    }

    
    public void retryUntilTranslationVisible(int segmentIndex, Runnable segmentAction, By translationLocator) {
        int maxAttempts = 3;
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.println("Attempt " + attempt + " on segment " + segmentIndex);
            try {
                segmentAction.run();

                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
                WebElement translation = shortWait.until(ExpectedConditions.visibilityOfElementLocated(translationLocator));
                if (translation.isDisplayed()) {
                    safeClick(translation);
                    System.out.println("✅ Translation_" + (segmentIndex - 1) + " confirmed.");
                    return;
                }
            } catch (Exception e) {
                System.out.println("❌ Retry failed for segment " + segmentIndex + ": " + e.getMessage());
            }
        }
        throw new RuntimeException("❌ Failed to confirm segment " + segmentIndex + " after max retries.");
    }

    private void safeClick(WebElement translation) {
		// TODO Auto-generated method stub
		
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

    private String setupProjectAndLogin(boolean attachGlossary, boolean selectNoTM) throws InterruptedException, IOException, MailosaurException {
        String projectName = generateRandomProjectName();
        ExcelURLManager.writeProjectCode(projectName);
        TestUtil.loginAsUserByRow(driver, 3);

        safeWaitForElement(Create_Project_Button);
        safeClick(Create_Project_Button);
        safeSendKeys(Project_Name, projectName);
        ExcelURLManager.writeProjectCode(projectName);
        Thread.sleep(1000);

        Assert.assertEquals(driver.findElement(Project_Name).getAttribute("value"), projectName);
        safeClick(Target_Language_Dropedown);
        safeClick(Choose_Language);
        safeClick(Service_Dropdown);
        safeClick(Choose_Service);

        WebElement fileInput = driver.findElement(Input_Poject_File);
        fileInput.sendKeys(path);

        safeClick(Advanced_Settings);
        safeClick(Cleint_Dropdown);
        Thread.sleep(500);
        safeClick(Choose_Client);

        if (selectNoTM) {
            safeClick(TM_Type);
            safeClick(Select_NO_TM);
        }

        safeClick(Create);

        if (attachGlossary) {
            safeClick(Attach_Glossary);
            safeClick(Search_Glossary_Input); // optional, to focus input
            safeSendKeys(Search_Glossary_Input, "Automation Glossary");
            driver.findElement(Search_Glossary_Input).sendKeys(Keys.ENTER);
            Thread.sleep(500);
            safeClick(Attach);
            safeClick(Close);
        }

        safeClick(Publish);
        safeClick(Publish_YES);

        String currentUrl = driver.getCurrentUrl();
        ExcelURLManager.writeURL(currentUrl);

        safeClick(Add_Team_Member);
        safeSendKeys(Email_Area, "associate_april3@reverieinc.com");
        safeClick(User_Email_Address);

        WebElement wordCountInput = driver.findElement(By.xpath("(//input[@id='wordCount'])[1]"));
        wordCountInput.sendKeys("2000");

        safeClick(Assign_Button);
        safeWaitForElement(Assignment_Successfull_Toaster);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Assignment_Successfull_Toaster));
        

        driver.findElement(By.xpath("(//*[text()='C'])[1]")).click();
        safeClick(Logout);
        safeClick(Logout_YES);

        return projectName;
    }

    private void loginAsAssociateAndNavigateToProject(String projectName, boolean skipAgreeResume, boolean onlyResume) {
        safeSendKeys(Email, "associate_april3@reverieinc.com");
        safeSendKeys(Password, "Rev@12345");
        safeClick(Login);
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

        // Continue navigation
        safeClick(Task_List);
        safeClick(View_Task);

        if (onlyResume) {
            safeClick(Resume);
        } else if (!skipAgreeResume) {
            safeClick(Navigate_CatTool);
            safeClick(Agree_Terms);
            safeClick(Resume);
        }
    }
    
    public void executeFullPageNMTTest() throws InterruptedException, IOException, MailosaurException {
        String projectName = setupProjectAndLogin(false, true);
        loginAsAssociateAndNavigateToProject(projectName, false, false);
        
        
        safeClick(NMT_Dropdown);
        By loader = By.cssSelector(".loader");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        safeClick(Apply_ReverieNMT);
        
        WebDriverWait waitToast = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastMessage = waitToast.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_NMT_Applied));
        Assert.assertTrue(toastMessage.isDisplayed());
        
        try {
            WebElement toast = waitToast.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_Credits_Deducted));
            Assert.assertTrue(toast.getText().contains("credits has been deducted"));
        } catch (Exception e) {
            System.out.println("Credit toaster not found: " + e.getMessage());
        }
        
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Toast_Message_NMT_Applied));
        safeClick(Confirm_ALL_Button);
        safeClick(Next_Page);
        Thread.sleep(1000);
        
        safeClick(NMT_Dropdown_Second_Page);
        By loader_1 = By.cssSelector(".loader");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader_1));
        safeClick(Apply_ReverieNMT);
        
        WebElement toastMessage1 = waitToast.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_NMT_Applied));
        Assert.assertTrue(toastMessage1.isDisplayed());
        
        try {
            WebElement toast = waitToast.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_Credits_Deducted));
            Assert.assertTrue(toast.getText().contains("credits has been deducted"));
        } catch (Exception e) {
            System.out.println("Credit toaster not found: " + e.getMessage());
        }
    }
    
    
    public void CatoolVerifyRightPanel() throws InterruptedException {
        
        TestUtil.loginAsUserByRow(driver, 7);
        String projectURL = ExcelURLManager.readURL();
        driver.navigate().to(projectURL);
        Thread.sleep(1000); // Optional wait

        // Click only Resume (no Navigate/Agree)
        safeClick(Resume);
        Thread.sleep(500);
      
        // Assertions + safeClick
        Assert.assertTrue(driver.findElement(NMT_Suggestion).isDisplayed(), "NMT Suggestion not displayed");
        safeClick(NMT_Suggestion);
        Assert.assertTrue(driver.findElement(Transliteration).isDisplayed(), "Transliteration not displayed");
        safeClick(Transliteration);
        Assert.assertTrue(driver.findElement(TM_Suggestion).isDisplayed(), "TM Suggestion not displayed");
        safeClick(TM_Suggestion);
        Assert.assertTrue(driver.findElement(References).isDisplayed(), "References not displayed");
        safeClick(References);
        Assert.assertTrue(driver.findElement(Suggestions_Tab).isDisplayed(), "Suggestions Tab not displayed");
        safeClick(Suggestions_Tab);
        Assert.assertTrue(driver.findElement(Auto_QA_QC).isDisplayed(), "Automatic QA/QC not displayed");
        safeClick(Auto_QA_QC);
        
        // Wait for visibility
        wait.until(ExpectedConditions.visibilityOfElementLocated(unconfirmedCountLocator));
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmedCountLocator));
        wait.until(ExpectedConditions.visibilityOfElementLocated(totalCountLocator));

        // Fetch and assert counts
        int unconfirmed = Integer.parseInt(driver.findElement(unconfirmedCountLocator).getText().trim());
        int confirmed = Integer.parseInt(driver.findElement(confirmedCountLocator).getText().trim());
        int total = Integer.parseInt(driver.findElement(totalCountLocator).getText().trim());

        // Assertions
        Assert.assertEquals(unconfirmed, 142, "Unconfirmed count mismatch");
        Assert.assertEquals(confirmed, 3, "Confirmed count mismatch");
        Assert.assertEquals(total, 145, "Total count mismatch");

        System.out.println("✅ All widget counts are verified successfully.");
    }

    public void PerformCatToolActions() throws InterruptedException, IOException, MailosaurException {
        String projectName = setupProjectAndLogin(true, false);
        loginAsAssociateAndNavigateToProject(projectName, false, false);
        String projectURL = driver.getCurrentUrl();
        ExcelURLManager.writeURL(projectURL);
        Thread.sleep(500);

        List<WebElement> allSegments = driver.findElements(By.cssSelector(".target-textarea"));
        
        // First segment - Draft
        WebElement segment = allSegments.get(0);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "arguments[0].innerText = 'chandan '; " +
            "arguments[0].dispatchEvent(new InputEvent('input', { bubbles: true }));", 
            segment
        		);
        allSegments.get(0).click();
        safeClick(Draft);
        
        allSegments.get(1).click();
        By loader = By.cssSelector(".loader");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loader")));
        safeClick(Reverie_NMT);
        
        
        WebDriverWait waitToast_All = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastMessage_All = waitToast_All.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_Active_Segment));
        Assert.assertTrue(toastMessage_All.isDisplayed());
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Toast_Message_Active_Segment));
        
        // Third segment - Apply NMT and Confirm
        allSegments.get(2).click();
        By loader_1 = By.cssSelector(".loader");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader_1));
        safeClick(Reverie_NMT_1);
        
        WebDriverWait waitToast_All_1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastMessage_All_1 = waitToast_All_1.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_Active_Segment));
        Assert.assertTrue(toastMessage_All_1.isDisplayed());
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Toast_Message_Active_Segment));
        
        allSegments.get(2).click();
        safeClick(Confirm_Button);
        safeClick(Translation_1); 
        Thread.sleep(500);
        
        
     // ✅ Segment 3 – Manual Edit + Confirm + Glossary + Wait for Translation_2
        retryUntilTranslationVisible(3, () -> {
            WebElement segment3 = allSegments.get(3);
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].innerText = 'chandan '; arguments[0].dispatchEvent(new InputEvent('input', { bubbles: true }));",
                segment3
            );
            allSegments.get(3).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loader")));
            safeClick(Confirm_Button);
            safeClick(Glossary_Warning); // Optional, if needed
        }, Translation_2);
        Thread.sleep(500);


        // ✅ Segment 4 – Confirm + Wait for Translation_3
        retryUntilTranslationVisible(4, () -> {
            allSegments.get(4).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loader")));
            safeClick(Confirm_Button);
        }, Translation_3);
        
           }
        

        
    public void VerifyCatToolActionss() throws InterruptedException {
        // Login manually
        TestUtil.loginAsUserByRow(driver, 7);

        // Navigate to the stored CAT tool URL
        String projectURL = ExcelURLManager.readURL();
        driver.navigate().to(projectURL);
        Thread.sleep(1000); // Optional wait

        // Click only Resume (no Navigate/Agree)
        safeClick(Resume);
        Thread.sleep(500);

        // Now do your filter checks
        safeClick(Available_Filter);
        safeClick(Available);
        safeClick(Available_Status);

        safeClick(Available_Filter);
        safeClick(Confirmed);
        safeClick(Confirmed_Status);

        WebElement line1 = wait.until(ExpectedConditions.visibilityOfElementLocated(Confirmed_1));
        WebElement line2 = wait.until(ExpectedConditions.visibilityOfElementLocated(Confirmed_2));
        Assert.assertTrue(line1.isDisplayed(), "❌ 'Confirmed_First_Segment' text not found.");
        Assert.assertTrue(line2.isDisplayed(), "❌ 'Confirmed_Second_Segment' text not found.");
        System.out.println("✅ Confirmed texts found successfully.");

        safeClick(Confirmed_Filter);
        safeClick(Drafts);
        safeClick(Draft_Status);

        WebElement line3 = wait.until(ExpectedConditions.visibilityOfElementLocated(Drafted_1));
        Assert.assertTrue(line3.isDisplayed(), "❌ 'Drafted_Segment' text not found.");
        System.out.println("✅ Drafted text found successfully.");

        safeClick(Drafts_Filter);
        safeClick(Warnings);
        safeClick(Warning_Status);

        WebElement line5 = wait.until(ExpectedConditions.visibilityOfElementLocated(Warning_1));
        Assert.assertTrue(line5.isDisplayed(), "❌ 'Warning' text not found.");
        System.out.println("✅ Warning text found successfully.");

        safeClick(Warnings_Filter);
        safeClick(GlossaryWarnings);
        safeClick(Glossary_Warning_Status);

        WebElement line6 = wait.until(ExpectedConditions.visibilityOfElementLocated(Glossary_Warning_1));
        Assert.assertTrue(line6.isDisplayed(), "❌ 'Glossary Warning' text not found.");
        System.out.println("✅ Glossary warning text found successfully.");

        safeClick(GlossaryWarnings_Filter);
        safeClick(TM_Match);
        safeClick(TM_Match_Status);

        System.out.println("✅ All filter/status checks completed successfully.");
    }

    
   
    public void SearchsourceandTarget() throws InterruptedException {

        TestUtil.loginAsUserByRow(driver, 7);
        System.out.println("Logged in as user from row 7.");

        String projectURL = ExcelURLManager.readURL();
        System.out.println("Navigating to Project URL: " + projectURL);
        driver.navigate().to(projectURL);
        Thread.sleep(1000);

        safeClick(Resume);
        System.out.println("Clicked on Resume button.");
        Thread.sleep(500);

        safeClick(Main_Filter);
        safeClick(Source_Filter);
        System.out.println("Applied Source filter.");

        safeSendKeys(Search_Segment, "My" + Keys.ENTER);
        System.out.println("Searched for 'My' in Source segment.");

        safeClick(SearchSource_Partial_Match_Pagination);
        System.out.println("Applied Partial Match pagination filter in Source.");

        Assert.assertTrue(isElementPresent(Source_1), "Source_1 not found.");
        safeClick(Source_1);
        System.out.println("Clicked Source_1.");

        Assert.assertTrue(isElementPresent(Source_2), "Source_2 not found.");
        safeClick(Source_2);
        System.out.println("Clicked Source_2.");

        // Clear search
        safeSendKeys(Search_Segment, "" + Keys.ESCAPE);
        System.out.println("Cleared search using ESCAPE.");

        // Navigate again
        driver.navigate().to(projectURL);
        Thread.sleep(1000);
        safeClick(Resume);
        System.out.println("Navigated back and clicked Resume again.");
        Thread.sleep(500);

        safeSendKeys(Search_Segment, "My mobile number7 is 5789" + Keys.ENTER);
        System.out.println("Searched full match string in Source segment.");

        safeClick(SearchSource_Full_Match_Pagination);
        System.out.println("Applied Full Match pagination in Source.");

        Assert.assertTrue(isElementPresent(Source_1), "Source_1 not found after full match search.");
        safeClick(Source_1);
        System.out.println("Clicked Source_1.");

        safeSendKeys(Search_Segment, "" + Keys.ESCAPE);
        System.out.println("Cleared Source search using ESCAPE.");

        // Switch to Target
        safeClick(Main_Filter);
        safeClick(Target_Filter);
        System.out.println("Switched to Target filter.");

        safeSendKeys(Search_Segment_Target, "यह स्पष्टीकरण के लिए" + Keys.ENTER);
        System.out.println("Searched full Hindi text in Target segment.");

        safeClick(SearchTarget_Full_Match_Pagination);
        System.out.println("Applied Full Match pagination in Target.");

        Assert.assertTrue(isElementPresent(Target_1), "Target_1 not found.");
        safeClick(Target_1);
        System.out.println("Clicked Target_1.");

        safeSendKeys(Search_Segment_Target, "" + Keys.ESCAPE);
        System.out.println("Cleared Target search using ESCAPE.");

        // Repeat with partial match
        driver.navigate().to(projectURL);
        Thread.sleep(1000);
        safeClick(Resume);
        System.out.println("Navigated back again and clicked Resume.");
        Thread.sleep(500);

        safeClick(Main_Filter);
        safeClick(Target_Filter);
        System.out.println("Applied Target filter again.");

        safeSendKeys(Search_Segment_Target, "है" + Keys.ENTER);
        System.out.println("Searched partial Hindi word 'है'.");
        
        Thread.sleep(1000);
        
        safeClick(SearchTarget_Partial_Match_Pagination);
        System.out.println("Applied Partial Match pagination in Target.");

        Assert.assertTrue(isElementPresent(Target_1), "Target_1 not found in partial match.");
        safeClick(Target_1);
        System.out.println("Clicked Target_1.");

        Assert.assertTrue(isElementPresent(Target_2), "Target_2 not found in partial match.");
        safeClick(Target_2);
        System.out.println("Clicked Target_2.");

        safeSendKeys(Search_Segment_Target, "" + Keys.ESCAPE);
        System.out.println("Cleared Target segment search using ESCAPE.");
    }
    
    
    public void Trial() throws InterruptedException {
    	TestUtil.loginAsUserByRow(driver, 7);
        String projectURL = ExcelURLManager.readURL();
        driver.navigate().to(projectURL);
        safeClick(Resume);
        safeClick(Target_Area);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement glossaryWarning = wait.until(ExpectedConditions.visibilityOfElementLocated(Glossary_Warning));
        Assert.assertTrue(glossaryWarning.isDisplayed(), "Glossary warning is not displayed!");
        
    }
    
    
    
    public void CatToolPagination() throws InterruptedException {
    	
        
    	TestUtil.loginAsUserByRow(driver, 7);
        String projectURL = ExcelURLManager.readURL();
        driver.navigate().to(projectURL);
        safeClick(Resume);

        wait.until(ExpectedConditions.visibilityOfElementLocated(paginationLabel));
        System.out.println("Initial: " + driver.findElement(paginationLabel).getText());
        Assert.assertEquals(driver.findElement(paginationLabel).getText().trim(), "1-10 of 145", "Initial pagination validation failed");

        if (driver.findElement(lastButton).getAttribute("disabled") == null) {
            safeClick(lastButton);
            String lastPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("On Last Page: " + lastPageText);
            Assert.assertEquals(lastPageText, "141-145 of 145", "Last page validation failed");
        }

        if (driver.findElement(firstButton).getAttribute("disabled") == null) {
            safeClick(firstButton);
            String firstPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("Back to First Page: " + firstPageText);
            Assert.assertEquals(firstPageText, "1-10 of 145", "First page return validation failed");
        }

        if (driver.findElement(nextButton).getAttribute("disabled") == null) {
            safeClick(nextButton);
            String nextPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Next: " + nextPageText);
            Assert.assertEquals(nextPageText, "11-20 of 145", "Next page validation failed");
        }

        if (driver.findElement(prevButton).getAttribute("disabled") == null) {
            safeClick(prevButton);            
            String prevPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Previous: " + prevPageText);
            Assert.assertEquals(prevPageText, "1-10 of 145", "Previous page validation failed");
        }

        // Rows per page = 5
        safeClick(rowsPerPageToggle_ten);
        safeClick(By.xpath("//li[text()='5']"));
        String rows10Text = driver.findElement(paginationLabel).getText().trim();
        System.out.println("Rows per page changed to 5: " + rows10Text);
        Assert.assertEquals(rows10Text, "1-5 of 145", "Rows per page 10 validation failed");
        
        if (driver.findElement(firstButton).getAttribute("disabled") == null) {
            safeClick(firstButton);
            String firstPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("Back to First Page: " + firstPageText);
            Assert.assertEquals(firstPageText, "1-5 of 145", "First page return validation failed");
        }

        if (driver.findElement(nextButton).getAttribute("disabled") == null) {
            safeClick(nextButton);
            String nextPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Next: " + nextPageText);
            Assert.assertEquals(nextPageText, "6-10 of 145", "Next page validation failed");
        }

        if (driver.findElement(prevButton).getAttribute("disabled") == null) {
            safeClick(prevButton);            
            String prevPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Previous: " + prevPageText);
            Assert.assertEquals(prevPageText, "1-5 of 145", "Previous page validation failed");
        }
        
        safeClick(rowsPerPageToggle_five);
        safeClick(By.xpath("//li[text()='15']"));
        String rows15Text = driver.findElement(paginationLabel).getText().trim();
        System.out.println("Rows per page changed to 15: " + rows15Text);
        Assert.assertEquals(rows15Text, "1-15 of 145", "Rows per page 15 validation failed");
        
        if (driver.findElement(firstButton).getAttribute("disabled") == null) {
            safeClick(firstButton);
            String firstPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("Back to First Page: " + firstPageText);
            Assert.assertEquals(firstPageText, "1-15 of 145", "First page return validation failed");
        }

        if (driver.findElement(nextButton).getAttribute("disabled") == null) {
            safeClick(nextButton);
            String nextPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Next: " + nextPageText);
            Assert.assertEquals(nextPageText, "16-30 of 145", "Next page validation failed");
        }

        if (driver.findElement(prevButton).getAttribute("disabled") == null) {
            safeClick(prevButton);            
            String prevPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Previous: " + prevPageText);
            Assert.assertEquals(prevPageText, "1-15 of 145", "Previous page validation failed");
        }

        safeClick(rowsPerPageToggle_fifteen);
        safeClick(By.xpath("//li[text()='20']"));
        String rows20Text = driver.findElement(paginationLabel).getText().trim();
        System.out.println("Rows per page changed to 20: " + rows20Text);
        Assert.assertEquals(rows20Text, "1-20 of 145", "Rows per page 20 validation failed");
        
        if (driver.findElement(firstButton).getAttribute("disabled") == null) {
            safeClick(firstButton);
            String firstPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("Back to First Page: " + firstPageText);
            Assert.assertEquals(firstPageText, "1-20 of 145", "First page return validation failed");
        }

        if (driver.findElement(nextButton).getAttribute("disabled") == null) {
            safeClick(nextButton);
            String nextPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Next: " + nextPageText);
            Assert.assertEquals(nextPageText, "21-40 of 145", "Next page validation failed");
        }

        if (driver.findElement(prevButton).getAttribute("disabled") == null) {
            safeClick(prevButton);            
            String prevPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Previous: " + prevPageText);
            Assert.assertEquals(prevPageText, "1-20 of 145", "Previous page validation failed");
        }

        safeClick(rowsPerPageToggle_twenty);
        safeClick(By.xpath("//li[text()='25']"));
        String rows25Text = driver.findElement(paginationLabel).getText().trim();
        System.out.println("Rows per page changed to 25: " + rows25Text);
        Assert.assertEquals(rows25Text, "1-25 of 145", "Rows per page 25 validation failed");
        
        if (driver.findElement(firstButton).getAttribute("disabled") == null) {
            safeClick(firstButton);
            String firstPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("Back to First Page: " + firstPageText);
            Assert.assertEquals(firstPageText, "1-25 of 145", "First page return validation failed");
        }

        if (driver.findElement(nextButton).getAttribute("disabled") == null) {
            safeClick(nextButton);
            String nextPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Next: " + nextPageText);
            Assert.assertEquals(nextPageText, "26-50 of 145", "Next page validation failed");
        }

        if (driver.findElement(prevButton).getAttribute("disabled") == null) {
            safeClick(prevButton);            
            String prevPageText = driver.findElement(paginationLabel).getText().trim();
            System.out.println("After Previous: " + prevPageText);
            Assert.assertEquals(prevPageText, "1-25 of 145", "Previous page validation failed");
        }

        
        WebElement segmentInput = wait.until(ExpectedConditions.visibilityOfElementLocated(gotoSegmentInput));
        segmentInput.clear();
        segmentInput.sendKeys("3", Keys.ENTER);
        System.out.println("Goto Segment: Performed");
        

        segmentInput = driver.findElement(gotoSegmentInput);
        segmentInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        segmentInput.sendKeys(Keys.BACK_SPACE);
        segmentInput.sendKeys(Keys.ESCAPE);
        System.out.println("Goto Segment: Cleared using Ctrl+A + Backspace");

        
        WebElement pageInput = wait.until(ExpectedConditions.visibilityOfElementLocated(gotoPageInput));
        pageInput.clear();
        pageInput.sendKeys("2");
        Thread.sleep(500);
        pageInput.sendKeys(Keys.ENTER);
        String gotoPageText = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationLabel)).getText().trim();
        System.out.println("Goto Page: Performed -> " + gotoPageText);
        Assert.assertEquals(gotoPageText, "26-50 of 145", "Goto page 2 validation failed");
    
    }

	public void executeActiveSegmentNMTTest() throws InterruptedException, IOException, MailosaurException {
        String projectName = setupProjectAndLogin(false, true);
        loginAsAssociateAndNavigateToProject(projectName, false, false);
        
        safeClick(Target_Area);
        By loader = By.cssSelector(".loader");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        safeClick(Reverie_NMT);
        
        WebDriverWait waitToast = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastMessage = waitToast.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_Active_Segment));
        Assert.assertTrue(toastMessage.isDisplayed());
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Toast_Message_Active_Segment));
        
        safeClick(Target_Area);
        String targetText = driver.findElement(Target_Area).getText();
        Assert.assertFalse(targetText.trim().isEmpty());
        
        WebElement currentSegment = safeWaitForElement(Target_Area);
        currentSegment.click();
        currentSegment.sendKeys("");
        Thread.sleep(500);
        
        Actions actions = new Actions(driver);
        actions.click(currentSegment)
                .keyDown(Keys.ALT)
                .sendKeys(Keys.ARROW_DOWN)
                .keyUp(Keys.ALT)
                .build()
                .perform();

        By loader_1 = By.cssSelector(".loader");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader_1));        
        safeClick(Reverie_NMT_1);
        
        WebElement toastMessage_1 = waitToast.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_Active_Segment));
        Assert.assertTrue(toastMessage_1.isDisplayed());
    }

    @Deprecated
    public void NMTCatTool() throws InterruptedException, IOException, MailosaurException {
        executeFullPageNMTTest();
    }
}
