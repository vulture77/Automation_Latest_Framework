package Pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;

import utils.ExcelUtils;
import utils.ExtentReportUtil;

public class glossaryProjectCreation extends BasePage {

	String glossaryProjectName;

	public glossaryProjectCreation(WebDriver driver) {
		super(driver);
	}

	// Locators
	By MyGlossaryLink = By.xpath("//span[contains(text(),'My Glossary')]");
	By AddViewGlossaryLink = By.xpath("//span[contains(text(),'Add/View Glossary')]");
	By AddNewGlossayProject = By.xpath("//span[contains(text(),'Add New')]");
	By ClientandIndustryTypeCheckbox = By.xpath("(//input[@type='checkbox'])[2]");
	By ProClientCheckBox = By.xpath("(//input[@type='checkbox'])[3]");
	By SelectClientLabel = By.xpath("//label[text()=' Select Client *']");
	By SelectIndustryTypeLabel = By.xpath("//label[contains(text(),'Select Industry Types *')]");
	By AddnewGlossaryLabel = By.xpath("//h6[text()='Add New Glossary Project']");
	By GlossaryName = By.xpath("//input[@name='glossaryName']");
	By SelectClient = By.xpath("(//div[@class=' css-1hwfws3'])[3]");
	By SelectIndustryType = By.xpath("(//div[@class=' css-1hwfws3'])[4]");
	By SelectSourceLanguage = By.xpath("//div[contains(@id,'select-sourceLanguage')]");
	By SelectTargetLanguage = By.xpath("//div[text()='Select Target Language *']");
	By SelectAllLanguagecheck = By.xpath("(//input[@type='checkbox'])[4]");
	By createButton = By.xpath("//span[text()='Create']");
	By searchGlossaryProject = By.xpath("//input[@placeholder='Search Glossary Projects']");
	By ActionIcon = By.xpath("(//td//*[name()='svg'])[1]");
	By eyeButton = By.xpath("//div[@title='View or Add Terms']//*[name()='svg']");
	By penIcon = By.xpath("/html[1]/body[1]/div[5]/div[2]/li[1]/*[name()='svg'][1]/*[name()='g'][1]/*[name()='path'][1]");
	By DownloadIcon = By.xpath("//a[2]//li[1]//*[name()='svg']");
	By shareIcon = By.xpath("/html[1]/body[1]/div[5]/div[2]/li[2]");
	By Createfolder = By.xpath("/html[1]/body[1]/div[5]/div[2]/li[3]/*[name()='svg'][1]/*[name()='g'][1]/*[name()='path'][1]");
	By deleteIcon = By.xpath("//li[4]//*[name()='svg']");
	By NextPagebutton = By.xpath("(//button[@aria-label='Next Page'])[1]");
	By lastPagebutton = By.xpath("//button[@aria-label='Last Page']");
	By firstPage = By.xpath("//button[@aria-label='First Page']");
	By rowno = By.xpath("//div[contains(text(),'10')]");
	By pagesPerRow = By.xpath("//li[@role='option']");

	public void NewGlossaryProjectCreation(boolean proclientselection) throws InterruptedException {
		WebElement myGlossary = wait.until(ExpectedConditions.presenceOfElementLocated(MyGlossaryLink));
		scrollwithJS(myGlossary);
		elementVisibilityClick(MyGlossaryLink);
		elementVisibilityClick(AddViewGlossaryLink);
		elementVisibilityClick(AddNewGlossayProject);
		Thread.sleep(2000);
		WebElement Sourcelanguagedrop = driver.findElement(SelectSourceLanguage);
		SelectLanguageDropdown(Sourcelanguagedrop, 0);
		driver.findElement(ClientandIndustryTypeCheckbox).click();
		WebElement targetlanguagechk = driver.findElement(SelectAllLanguagecheck);
		targetlanguagechk.click();
		targetlanguagechk.click();
		WebElement Industrytypedropdown = driver.findElement(SelectIndustryType);
		WebElement targetlanguagedropdown = driver.findElement(SelectTargetLanguage);
		if (proclientselection) {
			System.out.println("Selecting ProClient checkbox...");
			driver.findElement(ProClientCheckBox).click();
			selectMultipleDropDownOptions(Industrytypedropdown, 0, 1, 3);
			selectMultipleDropDownOptions(targetlanguagedropdown, 0,1, 2, 3, 4,5,6,7,8,9,10);

		} else 
		{
			System.out.println("continuing with client selection");
			selectMultipleDropDownOptions(Industrytypedropdown, 4,5,6,7,8);
			selectMultipleDropDownOptions(targetlanguagedropdown, 0,1, 2, 3, 4,5,6,7,8,9,10);
		}
		glossaryCreate();
		glossaryVerification();
		glossaryPagination();
	}

	public void glossaryCreate() {
		assertTrueCheck(driver.findElement(AddnewGlossaryLabel), "Add New Glossary Project");
		assertTrueCheck(driver.findElement(SelectClientLabel), "Select Client Label");
		assertTrueCheck(driver.findElement(SelectIndustryTypeLabel), "Select Industry Type");
		WebElement clientdropdown = driver.findElement(SelectClient);
		SelectDropDownByIndex(clientdropdown, 0);
		glossaryProjectName = (RandomNameGenerator("Glossary Project"));
		System.out.println(glossaryProjectName);
		driver.findElement(GlossaryName).sendKeys(glossaryProjectName);
		ExcelUtils.writeValueToExcel("GeneratedEmails.xlsx", "GlossaryProjects", glossaryProjectName);
		driver.findElement(createButton).click();

	}

	//Searching the created glossary
	public void glossaryVerification() throws InterruptedException {
		System.out.println("Starting glossaryVerification for project: " + glossaryProjectName);

		// Step 2: Perform search
		WebElement SearchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchGlossaryProject));
		SearchBox.click();
		SearchBox.sendKeys(glossaryProjectName);
		SearchBox.sendKeys(Keys.ENTER);
		assertTrueCheck(SearchBox, glossaryProjectName);
		System.out.println("Search performed.");
		WebElement threedoticon = wait.until(ExpectedConditions.visibilityOfElementLocated(ActionIcon));
		threedoticon.click();
		WebElement eye = wait.until(ExpectedConditions.visibilityOfElementLocated(eyeButton));
		assertTrueCheck(eye, "the eye button is present");
		WebElement pen = wait.until(ExpectedConditions.visibilityOfElementLocated(penIcon));
		assertTrueCheck(pen, "The edit icon is present");
		WebElement download = wait.until(ExpectedConditions.visibilityOfElementLocated(DownloadIcon));
		assertTrueCheck(download, "The download icon is present");
		WebElement share = wait.until(ExpectedConditions.visibilityOfElementLocated(shareIcon));
		assertTrueCheck(share, "The share icon is present");
		WebElement folder = wait.until(ExpectedConditions.visibilityOfElementLocated(Createfolder));
		assertTrueCheck(folder, "The folder icon is present");
		WebElement delete = wait.until(ExpectedConditions.visibilityOfElementLocated(deleteIcon));
		assertTrueCheck(delete, "The delete icon is present");
		//clearing the search box to get the list of results
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ESCAPE).perform();
		act.moveToElement(SearchBox).click().perform();
		SearchBox.click();
		SearchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
		SearchBox.click();
		Thread.sleep(1000);

	}

	public void glossaryPagination() {
		
		List<WebElement> nextBtns = driver.findElements(NextPagebutton);
		if (nextBtns.isEmpty()) {
		    System.out.println("Pagination not displayed — likely due to fewer records.");
		     // or skip the check
		}

		WebElement nextBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(NextPagebutton));
		scrollwithJS(nextBtn);
		Assert.assertTrue(nextBtn.isEnabled(), "Next button is not enabled.");


		String page1Url1 = driver.getCurrentUrl();
		nextBtn.click();
		String Page2Url2 = driver.getCurrentUrl();
		Assert.assertNotEquals(page1Url1, Page2Url2, "URL should change after clicking Next.");
		Assert.assertTrue(Page2Url2.contains("page=1"), "Expected URL to contain page=2");
		ExtentReportUtil.logPass("✅ Pagination is validated");
		

		WebElement lastBtn = driver.findElement(lastPagebutton);
		scrollwithJS(lastBtn);
		if (!lastBtn.isEnabled() || !lastBtn.isDisplayed()) {
			Assert.fail("Pagination controls not found. Possibly not enough records or not in view.");

		}
		wait.until(ExpectedConditions.visibilityOf(lastBtn)).click();
		Assert.assertFalse(lastBtn.isEnabled(), "Last page button is still enabled — not on the last page");
		WebElement firstbtn = driver.findElement(firstPage);
		wait.until(ExpectedConditions.visibilityOf(firstbtn)).click();

		WebElement noofrecords = driver.findElement(rowno);
		noofrecords.click();

		List<WebElement> options = driver.findElements(pagesPerRow);
		options.get(1).click();

		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("rowsPerPage=25"), "URL does not contain expected parameter: " + url);

	}

}
