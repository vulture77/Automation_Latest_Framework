package Base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners; 

 // ✅ This is key
public class BaseTest {


    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void SetUp() {
        ChromeOptions options = new ChromeOptions();
        // Check if we are running in a CI environment
        boolean isCI = Boolean.parseBoolean(System.getenv("CI")) 
        || System.getenv("GITHUB_ACTIONS") != null;
        System.out.println("CI = " + System.getenv("CI"));
        System.out.println("GITHUB_ACTIONS = " + System.getenv("GITHUB_ACTIONS"));
        options.addArguments("--disable-features=AutofillServerResponse");
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("autofill.profile_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        
        if (isCI) {
            options.addArguments("--headless=new");
            options.addArguments("window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            System.out.println("✅ CI mode: Headless");
        } else {
            System.out.println("🖥️ Dev mode: Non-headless");
        }
        options.addArguments("--disable-notifications");
        options.addArguments("--ignore-certificate-errors");  // <-- Ignore SSL certificate errors
        options.addArguments("--allow-insecure-localhost");   // <-- Allow insecure localhost
       

        driver = new ChromeDriver(options);
        if (!isCI) {
            driver.manage().window().maximize();  // ✅ only locally
        }
      //  driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get("https://staging.prabandhak.in/login"); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
    }
 
    	@AfterMethod
    public void TearDown() 
     {
    	if (driver != null) 
    	{
    		driver.quit();
    	}

     }   

    WebElement waitforElement(By locator, int timeout) 
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public String getToastMessageText(By toastLocator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));
        return driver.findElement(toastLocator).getText();
    }
	

}
