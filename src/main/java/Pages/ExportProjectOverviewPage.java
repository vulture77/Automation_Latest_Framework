package Pages;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.mailosaur.MailosaurException;

import utils.TestUtil;

public class ExportProjectOverviewPage extends BasePage {

    // Locators
    By LSP_Email = By.xpath("(//input[@name='email'])[2]");
    By LSP_Password = By.xpath("(//input[@name='password'])[2]");
    By LSP_Login = By.xpath("(//span[text()='Sign In'])[2]");
    By LSP_My_Projects = By.xpath("//span[normalize-space()='My Projects']");
    By LSP_All_Projects = By.xpath("//span[normalize-space()='All Project']");
    By LSP_Project_Status = By.xpath("//div[contains(text(),'All')]");
    By LSP_Published = By.xpath("//li[normalize-space()='Published']");
    By LSP_Signedoff = By.xpath("//li[normalize-space()='Signed Off']");
    By LSP_Published_First_Project = By.xpath("(//span[contains(text(),'translation')])[1]");
    By LSP_ProjectOverview_Button = By.xpath("//span[normalize-space()='Project Overview']");
    By Project_Overview_Header = By.xpath("//strong[normalize-space()='Project Overview']");
    By Export_Button = By.cssSelector("button[aria-label='toggle']");
    By Project_Export_Header = By.xpath("//h6[normalize-space()='Project Export']");
    By Folder_Name = By.xpath("(//input[@type='text'])[1]");
    By Pdf_as_Docx = By.xpath("//span[normalize-space()='Export pdf files as docx']");
    By Select_All_Languages_Dropdown = By.xpath("//span[normalize-space()='Select All Languages']");
    By Language_Dropdown_Placeholder = By.xpath("//div[@class='select__placeholder css-1wa3eu0-placeholder']");
    By Header_Name = By.xpath("(//input[@type='text'])[3]");
    By Footer_Name = By.xpath("(//input[@type='text'])[4]");
    By Download_Button = By.xpath("//span[normalize-space()='Downloads']");
    By Export_Downloaded_Folder_Successful_Toaster = By.xpath("//div[@class='toast-message'][normalize-space()='Your translated files are ready for download. You can download them from the export sidebar.']");
    By Export_Downloaded_Folder = By.xpath("(//button[@type='submit'])[2]");
    By selectAllLangaugeCheckbox=By.xpath("//span[normalize-space()='Select All Languages']/preceding::input[@type='checkbox'][1]");
    By olderFolderName=By.xpath("(//button[@type='submit'])[2]/preceding::div[2]");
    public ExportProjectOverviewPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // --- Safe Interaction Methods ---
    public void safeClick(By locator) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

                // Ensure it's visible and interactable
                ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center', inline: 'center'});", element);

                // Give time for overlays/animations to complete
                Thread.sleep(300);

                try {
                    element.click();
                } catch (Exception e1) {
                    // Fallback to JavaScript click
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                }

                System.out.println("✅ Clicked: " + locator.toString());
                return;

            } catch (Exception e) {
                System.out.println("⚠️ Attempt " + (attempts + 1) + " failed for: " + locator.toString());
                attempts++;
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ignored) {}
            }
        }
        throw new RuntimeException("❌ safeClick failed for: " + locator.toString());
    }

    public void safeSendKeys(By locator, String value) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            Thread.sleep(200);
            element.clear();
            element.sendKeys(value);
            System.out.println("✅ Sent keys to: " + locator.toString());
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to send keys to: " + locator.toString(), e);
        }
    }

    private WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private boolean isFileDownloaded(String downloadPath, String fileName, int timeoutSeconds) throws InterruptedException {
        File folder = new File(downloadPath);
        File[] files;

        for (int i = 0; i < timeoutSeconds; i++) {
            files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.getName().equals(fileName) && !file.getName().endsWith(".crdownload")) {
                        return true;
                    }
                }
            }
            Thread.sleep(1000);
        }
        return false;
    }

    private void assertToasterMessage() {
        WebElement toaster = waitForVisibility(Export_Downloaded_Folder_Successful_Toaster);
        String actual = toaster.getText();
        String expected = "Your translated files are ready for download. You can download them from the export sidebar.";
        Assert.assertEquals(actual, expected, "Toaster message mismatch!");
        System.out.println("✅ Toaster message verified.");
        toaster.click(); // Optional: dismiss toaster
    }

    public void ProjectExport(String downloadPath) throws InterruptedException, IOException, MailosaurException {

        // --- Published Project Export ---
        String folderName1 = "Dexter_" + new Random().nextInt(10000);
        String fileName1 = folderName1 + ".zip";

        TestUtil.loginAsUserByRow(driver, 3);
        wait.until(ExpectedConditions.elementToBeClickable(LSP_My_Projects));
        safeClick(LSP_My_Projects);
        safeClick(LSP_All_Projects);
        safeClick(LSP_Project_Status);
        safeClick(LSP_Published);
        Thread.sleep(1000);

        safeClick(LSP_Published_First_Project);
        Thread.sleep(1000);
        safeClick(LSP_ProjectOverview_Button);

        Assert.assertTrue(waitForVisibility(Project_Overview_Header).isDisplayed(), "Project Overview header not visible!");
        System.out.println("✅ Project Overview header is visible.");

        Assert.assertEquals(waitForVisibility(Project_Overview_Header).getText(), "Project Overview");
        System.out.println("✅ Project Overview header text is correct.");

        safeClick(Export_Button);
        Assert.assertEquals(waitForVisibility(Project_Export_Header).getText(), "Project Export");
        System.out.println("✅ Project Export header is correct.");

        safeSendKeys(Folder_Name, folderName1);
        safeClick(Pdf_as_Docx);
        safeClick(Select_All_Languages_Dropdown);
        new Actions(driver).moveToElement(driver.findElement(Language_Dropdown_Placeholder)).click().sendKeys(Keys.ENTER).build().perform();
        safeSendKeys(Header_Name, "header_name");
        safeSendKeys(Footer_Name, "footer_name");
        safeClick(Download_Button);

        Thread.sleep(5000);
        assertToasterMessage();
        safeClick(Export_Downloaded_Folder);

        Assert.assertTrue(isFileDownloaded(downloadPath, fileName1, 20), "Download failed for: " + fileName1);
        System.out.println("✅ File downloaded successfully: " + fileName1);

        // --- Signed Off Project Export ---
        String folderName2 = "Dexter_" + new Random().nextInt(10000);
        String fileName2 = folderName2 + ".zip";

        safeClick(LSP_All_Projects);
        safeClick(LSP_Project_Status);
        safeClick(LSP_Signedoff);
        Thread.sleep(1000);

        safeClick(LSP_Published_First_Project);
        Thread.sleep(1000);
        safeClick(LSP_ProjectOverview_Button);

        Assert.assertTrue(waitForVisibility(Project_Overview_Header).isDisplayed(), "Project Overview header not visible!");
        System.out.println("✅ Project Overview header is visible (Signed Off).");

        Assert.assertEquals(waitForVisibility(Project_Overview_Header).getText(), "Project Overview");
        System.out.println("✅ Project Overview header text is correct (Signed Off).");

        safeClick(Export_Button);
        Assert.assertEquals(waitForVisibility(Project_Export_Header).getText(), "Project Export");
        System.out.println("✅ Project Export header is correct (Signed Off).");

        safeSendKeys(Folder_Name, folderName2);
        safeClick(Pdf_as_Docx);
        safeClick(Select_All_Languages_Dropdown);
        new Actions(driver).moveToElement(driver.findElement(Language_Dropdown_Placeholder)).click().sendKeys(Keys.ENTER).build().perform();
        safeSendKeys(Header_Name, "header_name");
        safeSendKeys(Footer_Name, "footer_name");
        safeClick(Download_Button);

        Thread.sleep(5000);
        assertToasterMessage();
        safeClick(Export_Downloaded_Folder);

        Assert.assertTrue(isFileDownloaded(downloadPath, fileName2, 20), "Download failed for: " + fileName2);
        System.out.println("✅ File downloaded successfully: " + fileName2);
    }
    
    public void addTaskProjectExport(String downloadPath, SoftAssert softAssert) throws InterruptedException {
    	
    	
    	String folderName1 = "Automation" + (char)('A' + new Random().nextInt(26)) + (char)('A' + new Random().nextInt(26)) + new Random().nextInt(1000);
        String fileName1 = folderName1 + ".zip";
    	safeClick(Export_Button);
    	safeSendKeys(Folder_Name, folderName1);
    	click(selectAllLangaugeCheckbox);
        safeSendKeys(Header_Name, "header_name");
        safeSendKeys(Footer_Name, "footer_name");
        safeClick(Download_Button);
        wait= new WebDriverWait(driver, Duration.ofSeconds(120));
        assertToasterMessage();
        safeClick(Export_Downloaded_Folder);
        softAssert.assertTrue(isFileDownloaded(downloadPath, fileName1, 20), "Download failed for: " + fileName1);
        System.out.println("✅ File downloaded successfully: " + fileName1);
    	
    }
    
    public void exportUsingPreviousExport(String downloadPath, SoftAssert softAssert) throws InterruptedException {
    	safeClick(Export_Button);
    	safeClick(Export_Downloaded_Folder);
    	String folderName = driver.findElement(olderFolderName).getText();
    	String fileName1=folderName+ " (1)"+ ".zip";
    	softAssert.assertTrue(isFileDownloaded(downloadPath, fileName1, 20), "Download failed for: " + fileName1);
        System.out.println("✅ File downloaded successfully: " + fileName1);
    	
    }
}
