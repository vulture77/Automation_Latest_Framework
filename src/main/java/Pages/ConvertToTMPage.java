package Pages;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.mailosaur.MailosaurException;

import utils.ExcelURLManager;
import utils.TestUtil;

public class ConvertToTMPage extends BasePage {

    // Locators
    By Sign_Off = By.xpath("//span[normalize-space()='Sign Off']");
    By Confirmation = By.xpath("//span[normalize-space()='Yes']");
    By Convert_To_TM = By.xpath("//span[normalize-space()='Convert to TM']");
    By ConvertTM_Xlsx = By.xpath("(//button[@type='button'])[22]");
    By ConvertTM_Csv = By.xpath("(//button[@type='button'])[23]");
    By ConvertTM_Tmx = By.xpath("(//button[@type='button'])[24]");
    By ConvertTM_Json = By.xpath("(//button[@type='button'])[25]");
    By Toast_Message_TM_Conversion = By.xpath("//div[contains(text(),'project has been converted to TM successfully')]");
    By Translation_Memory = By.xpath("//span[normalize-space()='Translation Memory']");
    By Translation_Memory_1 = By.xpath("(//a[@role='button'])[3]");
    By Search_TM = By.xpath("//input[@placeholder='Search Translation memory.']");
    By Source_Lang = By.xpath("//td[normalize-space()='english']");
    By Target_Lang = By.xpath("//td[normalize-space()='hindi']");
    By Client_Name = By.xpath("//td[normalize-space()='Dexter']");
    By Domain_Name = By.xpath("//span[@title[contains(.,'Accounting')]]");
    By View_TM = By.xpath("(//*[name()='svg'][@role='presentation'])[12]");
    By Verify_Confirmed_Target = By.xpath("//td[contains(text(),'लेकिन यह मेरे लिए मुश्किल लग रहा है।')]");
    By Verify_Content_Unavailable = By.xpath("//td[normalize-space()='We have even ensured it.']");
    By Download_TM = By.xpath("//button[@title='Download TM']");

    public ConvertToTMPage(WebDriver driver) {
        super(driver);
    }

    // --- Safe Interaction Methods ---
    public void safeClick(By locator) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                
                // Scroll into view and pause
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
                Thread.sleep(300); // short wait after scroll
                
                try {
                    element.click();
                } catch (Exception e1) {
                    // JS click fallback
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                }

                System.out.println("✅ Clicked element: " + locator.toString());
                return;

            } catch (Exception e) {
                System.out.println("⚠️ Attempt " + (attempts + 1) + " failed to click: " + locator);
                attempts++;
                try {
                    Thread.sleep(1000); // small backoff
                } catch (InterruptedException ignored) {}
            }
        }
        throw new RuntimeException("❌ Failed to click after 3 attempts: " + locator);
    }

    public void safeSendKeys(By locator, CharSequence... keys) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            Thread.sleep(200);
            element.clear();
            element.sendKeys(keys);
            System.out.println("✅ Sent keys to: " + locator.toString());
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to send keys to: " + locator.toString(), e);
        }
    }

    public boolean isFileDownloaded(String downloadDir, String fileName) {
        File dir = new File(downloadDir);
        File[] dirContents = dir.listFiles();
        if (dirContents != null) {
            for (File file : dirContents) {
                if (file.getName().contains(fileName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void AccessprojectandConverttoTM() throws InterruptedException, IOException, MailosaurException {
        // Step 1: Navigate to project URL
        String url = ExcelURLManager.readURL();
        Assert.assertNotNull(url, "❌ URL is null from Excel!");
        Assert.assertFalse(url.isEmpty(), "❌ URL is empty in Excel!");
        driver.get(url);
        System.out.println("✅ Navigated to project URL: " + url);

        // Step 2: Login & Convert to TM in all formats
        TestUtil.loginAsUserByRow(driver, 3);
        safeClick(Sign_Off);
        safeClick(Confirmation);
        System.out.println("✅ Project signed off.");

        convertToFormat(ConvertTM_Csv, "CSV");
        convertToFormat(ConvertTM_Tmx, "TMX");
        convertToFormat(ConvertTM_Json, "JSON");
        convertToFormat(ConvertTM_Xlsx, "XLSX");

        // Step 3: Read project code
        String projectCode = ExcelURLManager.readProjectCode();
        Assert.assertNotNull(projectCode, "❌ Project code is null!");
        Assert.assertFalse(projectCode.isEmpty(), "❌ Project code is empty!");
        System.out.println("✅ Project Code from Excel: " + projectCode);

        // Step 4: Access TM page
        safeClick(Translation_Memory);
        safeClick(Translation_Memory_1);

        safeSendKeys(Search_TM, projectCode, Keys.ENTER);
        By projectNameLocator = By.xpath("//td[contains(., '" + projectCode + "')]");
        WebElement projectLink = wait.until(ExpectedConditions.visibilityOfElementLocated(projectNameLocator));
        String fullProjectName = projectLink.getText().trim();
        System.out.println("✅ Full Project Name from TM: " + fullProjectName);

        // Apply filters
        safeClick(Source_Lang);
        safeClick(Target_Lang);
        safeClick(Client_Name);
        safeClick(Domain_Name);

        // Step 5: View TM and verify translation
        safeClick(View_TM);
        Thread.sleep(1000);
        safeClick(Verify_Confirmed_Target);

        boolean isContentPresent = !driver.findElements(Verify_Content_Unavailable).isEmpty();
        Assert.assertFalse(isContentPresent, "❌ Unexpected content found in TM!");
        System.out.println("✅ Verified target translation in TM. Unwanted content not found.");

        // Step 6: Download TM
        driver.navigate().back();
        safeClick(Download_TM);
        System.out.println("⬇️ Clicked on 'Download TM'.");

        // Step 7: Verify downloaded file
        String downloadDir = System.getProperty("user.home") + File.separator + "Downloads";
        boolean isDownloaded = false;
        for (int i = 0; i < 20; i++) {
            if (isFileDownloaded(downloadDir, fullProjectName)) {
                isDownloaded = true;
                break;
            }
            Thread.sleep(1000);
        }

        Assert.assertTrue(isDownloaded, "❌ File '" + fullProjectName + "' was NOT found in Downloads folder.");
        System.out.println("✅ File '" + fullProjectName + "' downloaded successfully to: " + downloadDir);
    }

	private void convertToFormat(By formatLocator, String formatName) {
        safeClick(Convert_To_TM);
        safeClick(formatLocator);
        WebDriverWait formatWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement toast = formatWait.until(ExpectedConditions.visibilityOfElementLocated(Toast_Message_TM_Conversion));
        Assert.assertTrue(toast.isDisplayed(), "❌ Toast not shown for " + formatName + " conversion!");
        System.out.println("✅ Converted to " + formatName + " successfully.");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(Toast_Message_TM_Conversion));
    }
}
