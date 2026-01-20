package Pages;


import static org.testng.Assert.assertTrue;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.github.javafaker.Faker;

import utils.ExtentReportUtil;



public class BasePage {
	protected WebDriver driver;
    protected WebDriverWait wait;
    

	public BasePage(WebDriver driver) {
		this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25)); //
       
	}
	
	public void elementtobeClickable(By Loc) 
	{
		wait= new WebDriverWait(driver, Duration.ofSeconds(180));
		wait.until(ExpectedConditions.elementToBeClickable(Loc));	
	}
	
	public String getToastMessageText(By toastLocator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));
        return driver.findElement(toastLocator).getText();
    }
	
	public void clickWithJS(WebElement element) 
	{
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}
	
	public void scrollwithJS(WebElement element)
	
	{
	    //((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});",element);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

	}
	
	public void assertTrueCheck(WebElement element , String label)
	{
		assertTrue(element.isDisplayed());
		String message= "✅"+ label + " is displayed";
		ExtentReportUtil.logPass(message);
	}
	
	public void elementVisibilityClick(By element)
	{
		try
		{
		WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(element));
		el.click();

	}
		catch (TimeoutException e) {
	        throw new RuntimeException("Element not visible within timeout: " + element.toString(), e);
	    }
	}
	
	public String  RandomNameGenerator(String Text)
	{
		int randomNum = new Random().nextInt(100000); // up to 5-digit random number
        return "Test" + " " +Text + " " +randomNum;
	}
	
	public void SelectDropDownByIndex(WebElement dropdown , int index)
	{
		Actions actions = new Actions(driver);
        actions.moveToElement(dropdown).click().perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'-option')]")));
        List<WebElement> options = driver.findElements(By.xpath("//div[contains(@class,'-option')]"));
        if (options.isEmpty()) {
            throw new NoSuchElementException("No options available in dropdown.");
        }

        if (index >= options.size()) {
            throw new IllegalArgumentException("Dropdown option index out of bounds.");
        }
        WebElement targetOption = options.get(index);
       ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", targetOption);
        wait.until(ExpectedConditions.elementToBeClickable(options.get(index))).click();
	}
	

	public void scrollIntoViewJS(By element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(element));
	}

	public void clickUsingJS(By element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(element));
	}
	
	public void sendKeys_ElementLocated(By locator, String text) {
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
		
		
	}

	public void selectingNoOfValues(By Locator, By Loc, int numberOfValues) {
		wait.until(ExpectedConditions.elementToBeClickable(Locator)).click();
		
		List<WebElement> list = driver.findElements(Loc);
		
		int count = 0;
		for (WebElement element : list) {
			if (count < numberOfValues) {
				element.click();
				count++;
			} else {
				break;
			}
		}	
	}
	
	public void selectingNoofValuesByIndex(By Locator, By Loc, int[] no) {
        
		wait.until(ExpectedConditions.elementToBeClickable(Locator)).click();
        
        List<WebElement> list = driver.findElements(Loc);
        
        
        for (int i = 0; i < no.length; i++) {
            int index= no[i];
            scrollwithJS(list.get(index));
            wait.until(ExpectedConditions.elementToBeClickable(list.get(index)));
            list.get(index).click();
        }     
        
	}
        

	public void selectValueByIndex(By loc, By locator, int index) throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(loc)).click();
		Thread.sleep(2000);		List<WebElement> elements = driver.findElements(locator);
		if (index >= 0 && index < elements.size()) {
			elements.get(index).click();
		} else {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + elements.size());
		}
	}
	
	public void selectValueByText(By loc, By locator, String text) {
		wait.until(ExpectedConditions.elementToBeClickable(loc)).click();
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		List<WebElement> elements = driver.findElements(locator);
		for (WebElement element : elements) {
			if (element.getText().equalsIgnoreCase(text.trim())) {
				element.click();
				return;
			}
		}
		throw new IllegalArgumentException("No element found with text: " + text);
	}
	
	public void selectValue(By locator, String text) {
		
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		List<WebElement> elements = driver.findElements(locator);
		
		for (WebElement element : elements) {
			if (element.getText().equalsIgnoreCase(text.trim())) {
				element.click();
				return;
			}
		}
		throw new IllegalArgumentException("No element found with text: " + text);
	}
	
	public void clickElement(By locator) {
		
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();	
		
	}
	public void click(By loc) {
		//wait.until(ExpectedConditions.presenceOfElementLocated(loc));
		//driver.findElement(loc).click();
		int maxRetries = 3; // Maximum number of retries
		int attempts = 0;
	    while (attempts < maxRetries) {
	        try {
	            wait.until(ExpectedConditions.presenceOfElementLocated(loc)); 
	            driver.findElement(loc).click();
	            return; // Success → exit method
	        } catch (Exception e) {
	            attempts++; 
	            if (attempts == maxRetries) {
	                throw e; 
	            }
	        }
	}
	}

	public void sendKeys(By locator, String text) {
		wait.until(ExpectedConditions.elementToBeClickable(locator));
		driver.findElement(locator).sendKeys(text);
		
	}
	
	public String getAttributeValue(By locator, String attribute) {
		
		return driver.findElement(locator).getAttribute(attribute);
	}
	
	
	public void uploadingFile(By locator, String filePath) throws InterruptedException {
		Thread.sleep(2000); // Wait for 2 seconds to ensure the element is ready);
		driver.findElement(locator).sendKeys(filePath);
		
	}
	
	public void ZoomOutUsingRobot() throws AWTException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.documentElement.style.zoom = '80%';");
		
	/*	Robot robot = new Robot();
        robot.delay(1000);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_SHIFT);
        robot.keyPress(KeyEvent.VK_MINUS);
        robot.keyRelease(KeyEvent.VK_MINUS);
        robot.keyPress(KeyEvent.VK_MINUS);
        robot.keyRelease(KeyEvent.VK_MINUS);
        robot.keyRelease(KeyEvent.VK_SHIFT);
        robot.keyRelease(KeyEvent.VK_CONTROL);	
        */
        
	}
	
	public String getprojectNameValueUsingFaker(String startVlaue) {
		Faker fake=new Faker();
		String projectName = startVlaue + fake.name().name();
		return projectName;
		
	}
	
	public void selectMultipleDropDownOptions(WebElement dropdown, int...indices) {
	    Actions actions = new Actions(driver);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Click dropdown to open it
	    actions.moveToElement(dropdown).click().perform();
	    
	 // Get options once
	    List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	        By.xpath("//div[contains(@class,'-option')]")
	    ));
	    
	    if (options.isEmpty()) {
	        throw new NoSuchElementException("No dropdown options available.");
	    }
	    

	    for (int index : indices) {
	        if (index >= options.size()) {
	            throw new IllegalArgumentException("Index " + index + " is out of bounds.");
	        }

	        WebElement option = options.get(index);
	        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
	    }

      // Optional: click outside to close the dropdown
	    actions.sendKeys(Keys.TAB).perform();
	}
	
	public void SelectLanguageDropdown(WebElement dropdown, int index) {
	    // Click the dropdown to open the options
	    wait.until(ExpectedConditions.elementToBeClickable(dropdown));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);

	    By optionsLocator = By.xpath("//li[@role='option']"); // MUI usually uses <li> for options

	    // Wait until at least one option is present
	    wait.until(ExpectedConditions.presenceOfElementLocated(optionsLocator));

	    List<WebElement> options = driver.findElements(optionsLocator);
	    if (options.isEmpty()) {
	        throw new NoSuchElementException("No dropdown options rendered.");
	    }

	    if (index >= options.size()) {
	        throw new IllegalArgumentException("Dropdown option index out of bounds. Found only " + options.size());
	    }

	    WebElement targetOption = options.get(index);

	    // Scroll into view if necessary (React portals can cause this)
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", targetOption);

	    wait.until(ExpectedConditions.elementToBeClickable(targetOption)).click();
	}
	
	public void Assertion(SoftAssert softassert, int actual, int expected, String pass, String fail)
	{
		if (actual == expected) {
		    ExtentReportUtil.logPass(pass);
			
		} else {
			ExtentReportUtil.logFail(fail);
			softassert.assertEquals(actual, expected, fail);
			
		}
		
		
	}
	public void Assertion(SoftAssert softassert, boolean resu, String pass, String fail)
	{
		if (resu) {
		    ExtentReportUtil.logPass(pass);
			
		} else {
			ExtentReportUtil.logFail(fail);
			
		}
		
		
	}

	public void Assertion(SoftAssert softassert, String actual, String expected, String pass, String fail) {
		if (actual.equalsIgnoreCase(expected)) {
			ExtentReportUtil.logPass(pass);

		} else {
			ExtentReportUtil.logFail(fail);
			softassert.fail(fail);

		}

	}
	
	public void LogoutfromApplication(By User_Profile_Icon, By Logout, By Logout_YES) 
	{
		clickElement(User_Profile_Icon);
		clickElement(Logout);
		clickElement(Logout_YES);
		ExtentReportUtil.logPass("User logged out successfully");
	}

	public void clickUsingActions(By locator) 
	{
		Actions actions = new Actions(driver);
		WebElement element = driver.findElement(locator);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		actions.moveToElement(element).click().perform();
	}
	
	public void selectValueByWebElementText(WebElement ele, By locator, String text) {
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		List<WebElement> elements = driver.findElements(locator);
		for (WebElement element : elements) {
			if (element.getText().equalsIgnoreCase(text.trim())) {
				element.click();
				return;
			}
		}
		throw new IllegalArgumentException("No element found with text: " + text);
	}
	
	public void sendKeysToElement(WebElement el, String text) 
	{
		wait.until(ExpectedConditions.elementToBeClickable(el));
		el.sendKeys(text);
		
	}
	
	public void search(By loc, String name) 
	{
		Actions act=new Actions(driver);
        wait.until(ExpectedConditions.elementToBeClickable(loc)).sendKeys(name);
        act.sendKeys(Keys.ENTER).perform();
    }
	public void logout1() throws InterruptedException {
		
		clickElement((By.xpath("(//button[@type='button'])[5]")));
		clickElement(By.xpath("//li[normalize-space()='Log Out']"));
		clickElement(By.xpath("//span[normalize-space()='Logout']"));
		ExtentReportUtil.logPass("User logged out successfully");
		
	}
	public void logout1(String role) throws InterruptedException {
		
		clickElement((By.xpath("(//button[@type='button'])[6]")));
		clickElement(By.xpath("//li[normalize-space()='Log Out']"));
		clickElement(By.xpath("//span[normalize-space()='Logout']"));
		ExtentReportUtil.logPass("User logged out successfully");
		
	}
	public void selectValueByText(WebElement el, By locator, String text) {
		wait.until(ExpectedConditions.elementToBeClickable(el)).click();
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		List<WebElement> elements = driver.findElements(locator);
		for (WebElement element : elements) {
			if (element.getText().equalsIgnoreCase(text.trim())) {
				element.click();
				return;
			}
		}
		throw new IllegalArgumentException("No element found with text: " + text);
	}
	
	public void clearTextBox(WebElement el) {
		Actions act=new Actions(driver);
		act.click(el).keyDown(Keys.CONTROL)
	    .sendKeys("a")
	    .keyUp(Keys.CONTROL)
	    .sendKeys(Keys.DELETE)
	    .perform();		
	}
	
	public void clickUsingActions(WebElement ele) 
	{
		Actions actions = new Actions(driver);;
		actions.moveToElement(ele).click().perform();
	}
	public boolean isElementLocated(By locator) {
		
		 wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		return true;
		
		
	}
}

