package Pages;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.io.File;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JScrollBar;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import utils.ExtentReportUtil;

public class GlossaryTermAdditionPage extends BasePage {

	public GlossaryTermAdditionPage(WebDriver driver) {
		super(driver);
	}

	// Locators
	By MyGlossaryLink = By.xpath("//span[contains(text(),'My Glossary')]");
	By AddViewGlossaryLink = By.xpath("//span[contains(text(),'Add/View Glossary')]");
	By searchGlossaryProject = By.xpath("//input[@placeholder='Search Glossary Projects']");
	By ActionIcon = By.xpath("(//td//*[name()='svg'])[1]");
	By eyeButton = By.xpath("//div[@title='View or Add Terms']//*[name()='svg']");
	By termsPageTitle = By.xpath("//h5[normalize-space()='terms']");
	By uploadGlossaryArea = By.xpath("//p[@class='glossaryDropzoneParagraph']");
	By addNewTermButton = By.xpath("//span[text()='Add New Term']");
	By searchGlossaryTerm = By.xpath("//input[@placeholder='Search Glossary Terms']");
	By domainName = By.xpath("//strong[normalize-space()='Domain:']");
	By clientName = By.xpath("//strong[normalize-space()='Client Name :']");
	By backToButn = By.xpath("//span[normalize-space()='Back to']");
	By fileUpload =By.xpath("//input[@type='file']");
	By clickToUploadFileBtn = By.xpath("//span[contains(text(),'Click to Upload File')]");
	By toastMessageLocator = By.xpath("//div[@class='toast-message']");
	By colHeaderEnglish = By.xpath("//th[normalize-space()='english']");
	By colHeaderInstruction = By.xpath("//th[normalize-space()='instruction']");
	By colHeaderLanguagecol = By.xpath("//th[normalize-space()='gujarati']");
	By colHeaderNotes = By.xpath("//th[normalize-space()='notes']");
	By colHeaderCreatedBy = By.xpath("//th[normalize-space()='Created By']");
	By colHeaderAction = By.xpath("//th[normalize-space()='Action']");
	By termInGlossary =By.xpath("//td[normalize-space()='aadhar']");
	By NextPagebutton = By.xpath("//button[@aria-label='Next Page']");
	By lastPagebutton = By.xpath("//button[@aria-label='Last Page']");
	By rowno = By.xpath("//div[contains(text(),'10')]");
	By pagesPerRow = By.xpath("//li[@role='option']");
	By pageslabel = By.xpath("//span[normalize-space()='Rows per page:']");
	By paginationFirst = By.xpath("//span[normalize-space()='11-20 of 3555']");
	By paginationLast=By.xpath("//span[normalize-space()='3551-3555 of 3555']");
	
	// Add  new term Page elements
	By indicToggle = By.xpath("//span[contains(text(),'Indic Typing')]");
	By termTextBox = By.xpath("//input[@id='edit_term']");
	By instructionDrop = By.xpath("//div[@id='select-instruction']");
	By noteText = By.xpath("//input[@id='edit_notes']");
	By addButton = By.xpath("//span[normalize-space()='Add']");
	By hindiText = By.xpath("//input[@id='edit-term-hindi']");
	By gujaratiText = By.xpath("//input[@id='edit-term-gujarati']");
	By marathiText = By.xpath("//input[@id='edit-term-marathi']");
	By odiaText = By.xpath("//input[@id='edit-term-odia']");
	By assameseText = By.xpath("//input[@id='edit-term-assamese']");
	By bengaliText = By.xpath("//input[@id='edit-term-bengali']");
	By teluguText = By.xpath("//input[@id='edit-term-telugu']");
	By tamilText = By.xpath("//input[@id='edit-term-tamil']");
	By malayalamText = By.xpath("//input[@id='edit-term-malayalam']");
	By punjabiText = By.xpath("//input[@id='edit-term-punjabi']");
	By kannadaText = By.xpath("//input[@id='edit-term-kannada']");

	
	WebElement uploadArea;
	String newGlossaryTerm ;
	
	public void navigateToAddNewTerm() throws InterruptedException {
		WebElement myGlossary = wait.until(ExpectedConditions.presenceOfElementLocated(MyGlossaryLink));
		scrollwithJS(myGlossary);
		elementVisibilityClick(MyGlossaryLink);
		elementVisibilityClick(AddViewGlossaryLink);
		String glossaryProjectName = utils.ExcelReader.getExcelData("test-data/GeneratedEmails.xlsx",
				"GlossaryProjects", 0);
		if (glossaryProjectName == null || glossaryProjectName.isEmpty()) {
			throw new RuntimeException("Glossary project name is missing in Excel.");
		}
		// Step 2: Perform search
		WebElement SearchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchGlossaryProject));
		SearchBox.click();
		SearchBox.sendKeys(glossaryProjectName);
		assertTrueCheck(SearchBox, glossaryProjectName);
		WebElement threedoticon = wait.until(ExpectedConditions.visibilityOfElementLocated(ActionIcon));
		threedoticon.click();
		WebElement eye = wait.until(ExpectedConditions.visibilityOfElementLocated((eyeButton)));
		eye.click();
		
		// call different function for different scenarios
		uiVerification();
		glossaryUpload();
        tableVerification();
		glossaryPagination();
		addNewTerm();
	}

	public void uiVerification() {

		// Verification of terms Page
		WebElement pageTitle = wait.until(ExpectedConditions.visibilityOfElementLocated((termsPageTitle)));
		assertTrueCheck(pageTitle, "Navigated to terms Page");
		uploadArea = wait.until(ExpectedConditions.visibilityOfElementLocated(uploadGlossaryArea));
		assertTrueCheck(uploadArea, "Upload Glossary file");
		WebElement newbtn = wait.until(ExpectedConditions.visibilityOfElementLocated(addNewTermButton));
		assertTrueCheck(newbtn, "Add new Term");
		WebElement searchTerm = wait.until(ExpectedConditions.visibilityOfElementLocated(searchGlossaryTerm));
		assertTrueCheck(searchTerm, "Search Glossary terms ");
		WebElement domainField = wait.until(ExpectedConditions.visibilityOfElementLocated(domainName));
		assertTrueCheck(domainField, "Domain");
		WebElement clientNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(clientName));
		assertTrueCheck(clientNameField, "Client Name field");
		WebElement backBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(backToButn));
		assertTrueCheck(backBtn, "Back to Prject");
	}
	
	public void glossaryUpload()
	{
		String filePath=System.getProperty("user.dir")+"\\\\test-data\\\\Cleaned_Glossary.xlsx";
		WebElement upload = driver.findElement(fileUpload);
		upload.sendKeys(filePath);
		WebElement btn= wait.until(ExpectedConditions.visibilityOfElementLocated(clickToUploadFileBtn));
		btn.click();
		//Toast Message Validation
		String sucessMessage=getToastMessageText(toastMessageLocator);
		System.out.println("Toast message shown: " + sucessMessage);
		String expectedSuccessMessage = "Successful Upload";
		assertTrue(sucessMessage.trim().contains(expectedSuccessMessage.trim()),"Toast message did not contain expected text. Actual toast: " + sucessMessage);
		System.out.println("✅ Toast message appeared correctly: " + sucessMessage);
		new WebDriverWait(driver, Duration.ofSeconds(3)).until(driver1 -> true);

	}
	
	public void tableVerification() throws InterruptedException
	{
		WebElement englishHeader = driver.findElement(colHeaderEnglish);
		WebElement instructionCol = driver.findElement(colHeaderInstruction);
		WebElement languagecol  = driver.findElement(colHeaderLanguagecol);
		WebElement notesCol  = driver.findElement(colHeaderNotes);
		WebElement createdByCol  = driver.findElement(colHeaderCreatedBy);
		WebElement actionCol  = driver.findElement(colHeaderAction);

		assertTrueCheck(englishHeader, "English Terms header is present");
		assertTrueCheck(instructionCol, "Instruction Terms header is present");
		assertTrueCheck(languagecol, "Language  header is present");
		assertTrueCheck(notesCol, "Notes header is present");
		assertTrueCheck(actionCol, "Action header is present");
		assertTrueCheck(createdByCol, "Created By header is present");
		
		//search for newly added element
		WebElement searchBar = driver.findElement(searchGlossaryTerm);
		wait.until(ExpectedConditions.visibilityOf(searchBar)).click();
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ENTER).perform();		
		searchBar.sendKeys("aadhar");
		Thread.sleep(2000);
		act.sendKeys(Keys.ENTER).perform();
		WebElement term = driver.findElement(termInGlossary);
		assertTrueCheck(term, "Search result is populated");
		searchBar.click();
		searchBar.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
		
	}
	
public void glossaryPagination() throws InterruptedException {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    WebElement scrollableDiv = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/main[1]/div[2]/main[1]/section[1]/div[2]/div[1]/div[2]/div[3]/div[1]"));	    
	    js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", scrollableDiv);
	    Thread.sleep(2000); // wait for scroll to settle
	 // 2. Scroll the inner horizontal scrollable div manually
	    js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;", scrollableDiv);
	    Thread.sleep(1000);
		List<WebElement> nextBtns = driver.findElements(NextPagebutton);
		if (nextBtns.isEmpty()) {
		    System.out.println("Pagination not displayed — likely due to fewer records.");
		     // or skip the check
		}
    
		WebElement nextBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(NextPagebutton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", nextBtn);
		Assert.assertTrue(nextBtn.isEnabled(), "Next button is not enabled.");
        nextBtn.click();
        WebElement rows = driver.findElement(paginationFirst);
		assertTrueCheck(rows, "Pagination Next Button" );
		ExtentReportUtil.logPass("✅ Pagination is validated");
		
		WebElement lastBtn = driver.findElement(lastPagebutton);
		scrollwithJS(lastBtn);
		if (!lastBtn.isEnabled() || !lastBtn.isDisplayed()) {
			Assert.fail("Pagination controls not found. Possibly not enough records or not in view.");

		}
		wait.until(ExpectedConditions.visibilityOf(lastBtn)).click();
		Assert.assertFalse(lastBtn.isEnabled(), "Last page button is still enabled — not on the last page");
	    WebElement lastrow = driver.findElement(paginationLast);
		assertTrueCheck(lastrow, "Pagination Last Button" );
	}

public void addNewTerm()
{
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollTo(0, 0);");
	WebElement btn= driver.findElement(addNewTermButton);
	wait.until(ExpectedConditions.visibilityOf(btn)).click();
	WebElement indicTogglebtn = driver.findElement(indicToggle);
	assertTrueCheck(indicTogglebtn, "Indic Toggle");
	WebElement termtest = driver.findElement(termTextBox);
	assertTrueCheck(termtest, "Term field");
	WebElement instructionDropDown = driver.findElement(instructionDrop);
	assertTrueCheck(instructionDropDown, "Instruction drop down");
	WebElement noteTextBox = driver.findElement(noteText);
	assertTrueCheck(noteTextBox, "Note field");
	WebElement addbtn = driver.findElement(addButton);
	assertTrueCheck(addbtn, "Add Button");
	WebElement hindidata = driver.findElement(hindiText);
	assertTrueCheck(hindidata, "Hindi Language Col");
	WebElement gujdata = driver.findElement(gujaratiText);
	assertTrueCheck(gujdata, "Gujarati Language Col");
	WebElement marathidata = driver.findElement(marathiText);
	assertTrueCheck(marathidata, "Marathi Language Col");
	WebElement odiadata = driver.findElement(odiaText);
	assertTrueCheck(odiadata, "Odia Language Col");
	WebElement assamesedata = driver.findElement(assameseText);
	assertTrueCheck(assamesedata, "Assamese Language Col");
	WebElement bengalidata = driver.findElement(bengaliText);
	assertTrueCheck(bengalidata, "Bengali Language Col");
	WebElement telugudata = driver.findElement(teluguText);
	assertTrueCheck(telugudata, "Telugu Language Col");
	WebElement tamildata = driver.findElement(tamilText);
	assertTrueCheck(tamildata, "Tamil Language Col");
	WebElement malayalamdata = driver.findElement(malayalamText);
	assertTrueCheck(malayalamdata, "Malayalam Language Col");
	WebElement punjabidata = driver.findElement(punjabiText);
	assertTrueCheck(punjabidata, "Punjabi Language Col");
	WebElement kannadadata = driver.findElement(kannadaText);
	assertTrueCheck(kannadadata, "Kannada Language Col");
	
	// Verify the Toggle state
	// Locate the checkbox input
	WebElement toggleInput = driver.findElement(By.xpath("//input[@type='checkbox']"));

	// Get the preceding sibling <span> which holds the visual indicator
	WebElement visualSpan = toggleInput.findElement(By.xpath("./preceding-sibling::span[1]"));

	// Count number of classes (don't rely on exact class names)
	String classAttr = visualSpan.getAttribute("class");
	int classCount = classAttr.trim().split("\\s+").length;

	if (classCount > 1) {
	    System.out.println("Toggle is ON");
	} else {
	    System.out.println("Toggle is OFF");
	}
	
	newGlossaryTerm = RandomNameGenerator("glossary");
	driver.findElement(termTextBox).sendKeys(newGlossaryTerm);
	driver.findElement(instructionDrop).click();
	 
	  // Step 2: Wait for dropdown options to be visible
    List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
            By.xpath("//li[@role='option']") // Adjust this based on actual option tags
    ));
    
    // Step 3: Check if required options exist
    boolean translate = false;
    boolean transliterate = false;
    boolean unchanged = false;

    for (WebElement option : options) {
        String text = option.getText().trim();
        if (text.equals("Translate")) translate = true;
        if (text.equals("Transliterate")) transliterate = true;
        if (text.equals("Unchanged")) unchanged = true;
    }

    if (translate && transliterate && unchanged) {
        System.out.println("✅ All options found!");
    } 
    
    //Choose the Translate option
    WebElement trans = options.get(0);
    trans.click(); wait.until(driver -> {
        WebElement field = driver.findElement(kannadaText);
        return !field.getAttribute("value").trim().isEmpty();
    });
    driver.findElement(noteText).sendKeys("Test Note");
    driver.findElement(addButton).click(); 
    
  //Toast message validation
    String toastText = getToastMessageText(toastMessageLocator);
    System.out.println("Toast message shown: " + toastText);
    String ExpectedPartialMessage = "New term Added Successfully";
    //assertTrueCheck(toastText, ExpectedPartialMessage);
    assertTrue(toastText.contains(ExpectedPartialMessage),"Toast message did not contain expected text. Actual toast: " + toastText);
    System.out.println("✅ Toast message appeared correctly: " + toastText);
    
}
 
}
