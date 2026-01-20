package Pages;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class GlossaryTermEditPage extends BasePage  {
	
	By MyGlossaryLink = By.xpath("//span[contains(text(),'My Glossary')]");
	By AddViewGlossaryLink = By.xpath("//span[contains(text(),'Add/View Glossary')]");
	By searchGlossaryProject = By.xpath("//input[@placeholder='Search Glossary Projects']");
	By ActionIcon = By.xpath("(//td//*[name()='svg'])[1]");
	By eyeButton = By.xpath("//div[@title='View or Add Terms']//*[name()='svg']");
	By termsPageTitle = By.xpath("//h5[normalize-space()='terms']");
	By glossaryTermSearch = By.xpath("//input[@placeholder='Search Glossary Terms']");
	By noOfRecords =By.xpath("//span[contains(text(),'1-2 of 2')]");
	By NextPagebutton = By.xpath("//button[@aria-label='Next Page']");
	By editIcon = By.xpath("(//*[name()='svg'][@role='presentation'])[11]");
	By hindiTermEdit = By.xpath("//input[@id='edit-term-hindi']");
	By updateButton = By.xpath("//span[contains(text(),'Update')]");
	By toastMessageLocator = By.xpath("//div[@class='toast-message']");


	
	public GlossaryTermEditPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void GlossaryEdit() throws InterruptedException{
		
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
		WebElement searchbar = wait.until(ExpectedConditions.visibilityOfElementLocated(glossaryTermSearch));
		searchbar.sendKeys("aadhar");
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ENTER).perform();
		WebElement nextBtn = driver.findElement(NextPagebutton);
	   ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", nextBtn);
	   WebElement edit = wait.until(ExpectedConditions.elementToBeClickable(editIcon));
	   ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", edit);
	   edit.click();
	   String data = RandomNameGenerator("आदर");
	   WebElement hindidata =  driver.findElement(hindiTermEdit);
	   //hindidata.clear();
	   hindidata.sendKeys(data);
	   driver.findElement(updateButton).click();
	   String toast = getToastMessageText(toastMessageLocator);
	   System.out.println(toast);
	   String expectedSuccessMessage = "Term Updated Successfully";
	   assertTrue(toast.trim().contains(expectedSuccessMessage.trim()),"Toast message did not contain expected text. Actual toast: " + toast);
	   System.out.println("✅ Toast message appeared correctly: " + toast);

	   
	   

		
	}

}
