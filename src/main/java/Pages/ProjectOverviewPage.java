package Pages;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import utils.ExcelReader;
import utils.ExtentReportUtil;

public class ProjectOverviewPage extends BasePage {

	// Class variables
	
	
	

    // Locators
    By ViewTask = By.xpath("//*[text()='View Tasks']");
    By Publish = By.xpath("//span[text()='Publish']");
    By AttachGlossary = By.xpath("//span[contains(text(), 'Attach Glossary')]");
    By ApplyNMT = By.xpath("//span[contains(text(), 'Apply NMT')]");
    By AttachTM = By.xpath("//span[contains(text(), 'Attach TM')]");
    By Activitylog = By.xpath("//span[contains(text(), 'Activity Log')]");
    By Report = By.xpath("//a[contains(text(),'Report')]");
    By SourceWC = By.xpath("(//div[@class='wc-count'])[1]");
    By UniqueWC = By.xpath("(//div[@class='wc-count'])[2]");
    By EffectiveWC = By.xpath("(//div[@class='wc-count'])[3]");   
    By Yes = By.xpath("//span[text()='Yes']");
    By ViewMore = By.xpath("//div[@class='wc-image']/button");
    By Tar_lang= By.xpath("//tr/td[1]");
    By SourceWc_li= By.xpath("//tr/td[2]");
    By UniqueWC_li = By.xpath("//tr/td[3]");
    By EffectiveWC_li= By.xpath("//tr/td[4]");
    By CloseBtn = By.xpath("//span[contains(text(),'Close')]");    
    By ProjectDetails = By.xpath("//div/li//p");
    By Metrics = By.xpath("//span[text()='Metrics']");
    By SignOff = By.xpath("//span[text()='Sign Off']");
    By ViewAttachedTM = By.xpath("//span[text()='View Attached TM']");
    By toastMessageLocator = By.xpath("//div[@class='toast-message']");
    By applyNMT=By.xpath("//span[text()='Apply NMT']");
    
    
    
  
    	//Constructor
		public ProjectOverviewPage(WebDriver driver, WebDriverWait wait) 
		{
			super(driver);
		}
    	
    	public int getSourceWC() throws InterruptedException
    	{
    		Thread.sleep(3000);  
    		String WC = driver.findElement(SourceWC).getText();
    		return Integer.parseInt(WC);
    	}
    	    
    	public int getUniqueWC() 
    	{	
    		String WC = driver.findElement(UniqueWC).getText();
    		return Integer.parseInt(WC);  	
    	}
    	
    	public int getEffectiveWC() 
        {
        	String WC=driver.findElement(EffectiveWC).getText();
        	return Integer.parseInt(WC);  	
        }
    	
    	public void clickViewMore() throws InterruptedException 
    	{	
    		Thread.sleep(2000);
    		driver.findElement(ViewMore).click();
    	}
    	public int[] getSourceWClist() throws InterruptedException 
    	{
    		Thread.sleep(2000);
    		List<WebElement> wclist = driver.findElements(SourceWc_li);
    		return provideWCList(wclist);
    	}
    	
    	
    	public int[] getUniqueWClist() throws InterruptedException 
    	{	
    		List<WebElement> wclist = driver.findElements(UniqueWC_li);
    		return provideWCList(wclist);
    	}
    	
    	
    	public int[] getEffectiveWClist() throws InterruptedException
    	{
    		List<WebElement> wclist = driver.findElements(EffectiveWC_li);
    		return provideWCList(wclist);   	
    	}

    
    	private int[] provideWCList(List<WebElement> l) 
    	{	
    		int[] arr=new int[l.size()];
    		for(int i=0; i<l.size(); i++) 
    		{
    		arr[i]=Integer.parseInt(l.get(i).getText());
    		}
    		return arr;  	
    	}
    	
    	public String[] getProjectDetails() throws InterruptedException 
    	{
    		Thread.sleep(2000);
    		List<WebElement> project = driver.findElements(ProjectDetails);
    		return returnStringValues(project);	
    	}
    	
    	public void clickPublish() 
    	{
    		elementtobeClickable(Publish);
    		driver.findElement(Publish).click();
    		driver.findElement(Yes).click();
			ExtentReportUtil.logPass("Project Published Successfully");
    	
    	}
    	
    	public boolean isButtonsareDisplayed()
        {
        	if(driver.findElement(Publish).isDisplayed() && driver.findElement(AttachGlossary).isDisplayed() &&
        		driver.findElement(ApplyNMT).isDisplayed() && driver.findElement(AttachTM).isDisplayed()
        		&& driver.findElement(Activitylog).isDisplayed() && driver.findElement(Report).isDisplayed()) 
        	{	
        		return true;
        	}
        	else 
        	{
        		return false;		
        	}	
        }
    	
    	public boolean isMetrics_SignOff_AttachedTMDisplayed() throws InterruptedException 
    	{
    		Thread.sleep(2000);
    		elementtobeClickable(Metrics);
    		if(driver.findElement(Metrics).isDisplayed() && driver.findElement(SignOff).isDisplayed() &&
    				driver.findElement(ViewAttachedTM).isDisplayed())
    		{
    			return true;
    		}
    		else 
    		{
    			return false;
    		} 		
    	}
    	
    	
    
    	
    
    	public String[] getTargetLangaugeList() throws InterruptedException 
    	{
    		Thread.sleep(2000);
    		List<WebElement> l2 = driver.findElements(Tar_lang);
    	 	return returnStringValues(l2); 	
    	
    	}
    	
    	private String[] returnStringValues(List<WebElement> l2) 
    	{
    		String[] arr=new String[l2.size()];
        	for(int i=0; i<l2.size(); i++) 
        	{
        		arr[i]=l2.get(i).getText();
        	}
        	return arr;
    		
    	}
    	
    
    	public void clickClose()
    	{
    		driver.findElement(CloseBtn).click();
    	}
    	
    
    
    public void clickActivity() throws InterruptedException {
    	Thread.sleep(2000);
    	driver.findElement(Activitylog).click();
    }
    
    public boolean waitingForPublishBtn() throws InterruptedException {
    	 try {
    	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    	        wait.until(ExpectedConditions.visibilityOfElementLocated(Publish));
    	        return true;
    	    } catch (TimeoutException e) {
    	        return false;
    	    }
    	
    }
    public void clickReport() {
    	wait=new WebDriverWait(driver, Duration.ofSeconds(60));
    	wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessageLocator));
    	wait.until(ExpectedConditions.elementToBeClickable(Report));
    	driver.findElement(Report).click();
    	ExtentReportUtil.logPass("User is directed to the Report page");
    	
    }
    
  
    public void VerifyProjectOverviewPage(String[] ar, SoftAssert softAssert) throws InterruptedException {
  
    	String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
    	String Sheetname="ProjectCreationData";
    	elementtobeClickable(Publish);
    	ExtentReportUtil.logPass("Project Created Successfully");
    	Thread.sleep(5000);
    	int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 15, 1);
    	Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");
    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 16, 1);
  		Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");	
  		int EffectiveWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 17, 1);
  		Assertion(softAssert, getEffectiveWC(), EffectiveWC, "Effective WordCount is correct", "Effective WordCount is incorrect");
  		clickViewMore();
  		int[] SrcList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 18, 1);
  		int[] srcli = getSourceWClist();
  		boolean areEqual = Arrays.equals(srcli, SrcList);
  		Assertion(softAssert, areEqual, "Source WordCount List is correct", "Source Word Count List is incorrect");
  		softAssert.assertTrue(
  	            areEqual,
  	            "Mismatch in SourceWC List.\nExpected: " + Arrays.toString(SrcList) +
  	            "\nActual: " + Arrays.toString(srcli)
  	        );
  		int[] UniqueList=ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 19, 1);
  		int[] unili = getUniqueWClist();
  		boolean areEqualUnique = Arrays.equals(unili, UniqueList);
  		Assertion(softAssert, areEqualUnique, "Unique WordCount List is correct", "Unique WordCount List is incorrect");
		softAssert.assertTrue(areEqualUnique, "Mismatch in UniqueWC List.\nExpected: " + Arrays.toString(UniqueList)
				+ "\nActual: " + Arrays.toString(unili));
  		int[] EffectList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 20, 1);
  		int[] effli = getEffectiveWClist();
  		boolean areEqualEff = Arrays.equals(effli, EffectList);
  		Assertion(softAssert, areEqualEff, "Effective WordCount List is correct", "Effective WordCount List is incorrect");
		softAssert.assertTrue(areEqualEff, "Mismatch in EffectiveWC List.\nExpected: " + Arrays.toString(EffectList)
				+ "\nActual: " + Arrays.toString(effli));
		clickClose();
  		String[] ActualDetails = getProjectDetails();	
  		String[] expectedDetails= ExcelReader.getStringListFromSheet(FilePath, Sheetname, 22, 1);
  		expectedDetails[0]=ar[0];
  		expectedDetails[1]=ar[1];
  		expectedDetails[2]=ar[2];
  		expectedDetails[9]=ar[3];
  		softAssert.assertEquals(ActualDetails.length, expectedDetails.length, "Project Details Mismatch");
  		Assertion(softAssert,  ActualDetails.length, expectedDetails.length, "Values at the Project Details Sections are correct", "Values at the Project Details Sections are Incorrect");	
  		Assertion(softAssert, isButtonsareDisplayed(), "View Task, Publish, Attach Glossary, Apply NMT, Attach TM, Activity log & Report button are displayed in the Project Overview page", "Few Buttons are not displayed in the Project Overview Page");
  		clickPublish();
  		Assertion(softAssert, isMetrics_SignOff_AttachedTMDisplayed(), "Metrics, Sign Off & View Attached TM are displayed", "Metrics, Sign Off & View Attached TM are not displayed");
  		clickReport();
  		
  		
    }
    
    
    public void VerifyProjectOverviewPageforFolderUpload(String[] ar, SoftAssert softAssert) throws InterruptedException {
    	String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
    	String Sheetname="ProjectCreationData";
    	elementtobeClickable(Publish);
    	ExtentReportUtil.logPass("Project Created Successfully");
    	
    	int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 32, 1);
    	Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");
    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 33, 1);
    	Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");	
  		int EffectiveWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 34, 1);
  		Assertion(softAssert, getEffectiveWC(), EffectiveWC, "Effective WordCount is correct", "Effective WordCount is incorrect");
  		clickViewMore();
  		
  		int[] SrcList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 35, 1);
  		int[] srcli = getSourceWClist();
  		boolean areEqual = Arrays.equals(srcli, SrcList);
  		Assertion(softAssert, areEqual, "Source WordCount List is correct", "Source Word Count List is incorrect");
  		softAssert.assertTrue(
  	            areEqual,
  	            "Mismatch in SourceWC List.\nExpected: " + Arrays.toString(SrcList) +
  	            "\nActual: " + Arrays.toString(srcli)
  	        );
  		
  		int[] UniqueList=ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 36, 1);
  		int[] unili = getUniqueWClist();
  		boolean areEqualUnique = Arrays.equals(unili, UniqueList);
  		Assertion(softAssert, areEqualUnique, "Unique WordCount List is correct", "Unique WordCount List is incorrect");
		softAssert.assertTrue(areEqualUnique, "Mismatch in UniqueWC List.\nExpected: " + Arrays.toString(UniqueList)
				+ "\nActual: " + Arrays.toString(unili));
  		
  		
  		int[] EffectList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 37, 1);
  		int[] effli = getEffectiveWClist();
  		boolean areEqualEff = Arrays.equals(effli, EffectList);
  		Assertion(softAssert, areEqualEff, "Effective WordCount List is correct", "Effective WordCount List is incorrect");
		softAssert.assertTrue(areEqualEff, "Mismatch in EffectiveWC List.\nExpected: " + Arrays.toString(EffectList)
				+ "\nActual: " + Arrays.toString(effli));
  		clickClose();	
  		
  		String[] ActualDetails = getProjectDetails();
  		String[] expectedDetails= ExcelReader.getStringListFromSheet(FilePath, Sheetname, 39, 1);
  		expectedDetails[0]=ar[0];
  		expectedDetails[1]=ar[1];
  		expectedDetails[2]=ar[2];
  		Assertion(softAssert,  ActualDetails.length, expectedDetails.length, "Values at the Project Details Sections are correct", "Values at the Project Details Sections are Incorrect");
  		Assertion(softAssert, isButtonsareDisplayed(), "View Task, Publish, Attach Glossary, Apply NMT, Attach TM, Activity log & Report button are displayed in the Project Overview page", "Few Buttons are not displayed in the Project Overview Page");
  		clickPublish();
  		Assertion(softAssert, isMetrics_SignOff_AttachedTMDisplayed(), "Metrics, Sign Off & View Attached TM Buttons are displayed", "Metrics, Sign Off & View Attached TM Buttons are not displayed");
  		clickReport();
  		
    }
    

    public void VerifyProjectOverviewPageMTPE(String[] ar, SoftAssert softAssert) throws InterruptedException {
    	String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
    	String Sheetname="ProjectCreationData";
    	elementtobeClickable(Publish);
    	ExtentReportUtil.logPass("Project Created Successfully");
    	
    	int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 14, 4);
    	Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");
    
    	
    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 15, 4);
  		Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");
  		
  		int EffectiveWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 16, 4);
  		Assertion(softAssert, getEffectiveWC(), EffectiveWC, "Effective WordCount is correct", "Effective WordCount is incorrect");	
  		
  		clickViewMore();
  		
  		int[] SrcList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 17, 4);
  		int[] srcli = getSourceWClist();
  		boolean areEqual = Arrays.equals(srcli, SrcList);
  		Assertion(softAssert, areEqual, "Source WordCount List is correct", "Source Word Count List is incorrect");
		softAssert.assertTrue(areEqual, "Mismatch in SourceWC List.\nExpected: " + Arrays.toString(SrcList)
				+ "\nActual: " + Arrays.toString(srcli));
			
  		
  		int[] UniqueList=ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 18, 4);
  		int[] unili = getUniqueWClist();
  		boolean areEqualUnique = Arrays.equals(unili, UniqueList);
  		Assertion(softAssert, areEqualUnique, "Unique WordCount List is correct", "Unique WordCount List is incorrect");
  		softAssert.assertTrue(areEqualUnique, "Mismatch in UniqueWC List.\nExpected: " + Arrays.toString(UniqueList)
  		                        + "\nActual: " + Arrays.toString(unili));
  		        
  		
  		int[] EffectList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 19, 4);
  		int[] effli = getEffectiveWClist();
  		boolean areEqualEff = Arrays.equals(effli, EffectList);
  		Assertion(softAssert, areEqualEff, "Effective WordCount List is correct", "Effective WordCount List is incorrect");
  		softAssert.assertTrue(areEqualEff, "Mismatch in EffectiveWC List.\nExpected: " + Arrays.toString(EffectList)
  		                        + "\nActual: " + Arrays.toString(effli));        
  		clickClose();	
  		
  		String[] ActualDetails = getProjectDetails();
  		String[] expectedDetails= ExcelReader.getStringListFromSheet(FilePath, Sheetname, 21, 4);	
  		Assertion(softAssert,  ActualDetails.length, expectedDetails.length, "Values at the Project Details Sections are correct", "Values at the Project Details Sections are Incorrect");
  		softAssert.assertEquals(ActualDetails.length, expectedDetails.length, "Values at the Project Details Sections are Incorrect");
  		clickPublish();
  		Thread.sleep(4000);
  		clickReport();
  		
  		
    }

		public void VerifyProjectOverviewPageRTL(SoftAssert softAssert) throws InterruptedException 
		{
		String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
    	String Sheetname="ProjectCreationData";
    	elementtobeClickable(Publish);
    	ExtentReportUtil.logPass("Project Created Successfully");
		Thread.sleep(5000);
		clickPublish();	
		int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 38, 4);
    	Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");
    	
    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 39, 4);
    	Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");
  		
  		int EffectiveWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 40, 4);
  		Assertion(softAssert, getEffectiveWC(), EffectiveWC, "Effective WordCount is correct", "Effective WordCount is incorrect");
		clickReport();	    	
		}
		
		
		public void clickOnViewTask() throws InterruptedException 
		{
			
			elementtobeClickable(Publish);
			ExtentReportUtil.logPass("Project Created Successfully");
			click(ViewTask);
		}
		public void clickOnViewTask(String afterPublish) throws InterruptedException 
		{
			
			elementtobeClickable(ViewTask);
			click(ViewTask);
		}
		
		public void VerifyProjectOverviewPageforHindi(SoftAssert softAssert) throws InterruptedException 
        {
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String Sheetname="ProjectCreationData"; 
	    	elementtobeClickable(Publish);
			Thread.sleep(5000);
			clickPublish();	
	    	Thread.sleep(5000);
	    	int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 57, 1);
	    	Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect") ;
	    	
	    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 58, 1);
	    	Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");
	  		
	  		int EffectiveWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 59, 1);
	  		Assertion(softAssert, getEffectiveWC(), EffectiveWC, "Effective WordCount is correct", "Effective WordCount is incorrect");
	  		clickReport();
	  		

        }
		
		public void VerifyProjectOverviewforProofreading(SoftAssert softAssert) throws InterruptedException {
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String Sheetname="ProjectCreationData"; 
			Thread.sleep(30000);
			ExtentReportUtil.logPass("Project Created Successfully");	
	    	int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 55, 4);
	    	Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");    	
	    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 56, 4);
	    	Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");
	  		
		}
		
		public void VerifyProjectOverviewforTPE(SoftAssert softAssert) throws InterruptedException {
			
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String Sheetname="ProjectCreationData"; 
	    	elementtobeClickable(Publish);
			Thread.sleep(5000);
	    	int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 76, 1); 
			Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");
	    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 77, 1);
	    	softAssert.assertEquals(getUniqueWC(), UniqueWC, "Incorrect Unique WordCount!");
	    	Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");
	    	int effective=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 78, 1);
	    	Assertion(softAssert, getEffectiveWC(), effective, "Effective WordCount is correct", "Effective WordCount is incorrect");
	  		clickPublish();
			
		}
		
		public void VerifyProjectOverviewpageforProclientrequestedProject(SoftAssert softAssert) throws InterruptedException{
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String Sheetname="ProjectCreationData"; 
			elementtobeClickable(Publish);
			ExtentReportUtil.logPass("Project Created Successfully");
			Assertion(softAssert, isButtonsareDisplayed(), "View Task, Publish, Attach Glossary, Apply NMT, Attach TM, Activity log & Report button are displayed in the Project Overview page", "Few Buttons are not displayed in the Project Overview Page");
			
			int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 87, 1);
	    	Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");
	    	
	    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 88, 1);
	  		Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");	
	  		
	  		int EffectiveWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 89, 1);
	  		Assertion(softAssert, getEffectiveWC(), EffectiveWC, "Effective WordCount is correct", "Effective WordCount is incorrect");
	  		
	  		clickViewMore();
	  		
	  		int[] SrcList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 90, 1);
	  		int[] srcli = getSourceWClist();
	  		boolean areEqual = Arrays.equals(srcli, SrcList);
	  		Assertion(softAssert, areEqual, "Source WordCount List is correct", "Source Word Count List is incorrect");
	  		softAssert.assertTrue(
	  	            areEqual,
	  	            "Mismatch in SourceWC List.\nExpected: " + Arrays.toString(SrcList) +
	  	            "\nActual: " + Arrays.toString(srcli)
	  	        );
	  		
	  		int[] UniqueList=ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 91, 1);
	  		int[] unili = getUniqueWClist();
	  		boolean areEqualUnique = Arrays.equals(unili, UniqueList);
	  		Assertion(softAssert, areEqualUnique, "Unique WordCount List is correct", "Unique WordCount List is incorrect");
			softAssert.assertTrue(areEqualUnique, "Mismatch in UniqueWC List.\nExpected: " + Arrays.toString(UniqueList)
					+ "\nActual: " + Arrays.toString(unili));
	  		
			int[] EffectList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 92, 1);
	  		int[] effli = getEffectiveWClist();
	  		boolean areEqualEff = Arrays.equals(effli, EffectList);
	  		Assertion(softAssert, areEqualEff, "Effective WordCount List is correct", "Effective WordCount List is incorrect");
			softAssert.assertTrue(areEqualEff, "Mismatch in EffectiveWC List.\nExpected: " + Arrays.toString(EffectList)
					+ "\nActual: " + Arrays.toString(effli));
			
			clickClose();
			ExtentReportUtil.logPass("Pop up 'Effective Word Count Based On Languages. 'is closed");
	  		clickPublish();		
	  		Assertion(softAssert, isMetrics_SignOff_AttachedTMDisplayed(), "Metrics, Sign Off & View Attached TM are displayed", "Metrics, Sign Off & View Attached TM are not displayed");
	  		clickReport();
	  		
			
			
		}
		
		public void VerifyProjectOverviewpageforProclientPMrequestedProject(SoftAssert softAssert) throws InterruptedException{
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String Sheetname="ProjectCreationData"; 
			elementtobeClickable(Publish);
			ExtentReportUtil.logPass("Project Created Successfully");
			Assertion(softAssert, isButtonsareDisplayed(), "View Task, Publish, Attach Glossary, Apply NMT, Attach TM, Activity log & Report button are displayed in the Project Overview page", "Few Buttons are not displayed in the Project Overview Page");
			
			int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 68, 4);
	    	Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");
	    	
	    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 69, 4);
	  		Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");	
	  		
	  		int EffectiveWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 70, 4);
	  		Assertion(softAssert, getEffectiveWC(), EffectiveWC, "Effective WordCount is correct", "Effective WordCount is incorrect");
	  		
	  		clickViewMore();
	  		
	  		int[] SrcList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 71, 4);
	  		int[] srcli = getSourceWClist();
	  		boolean areEqual = Arrays.equals(srcli, SrcList);
	  		Assertion(softAssert, areEqual, "Source WordCount List is correct", "Source Word Count List is incorrect");
	  		softAssert.assertTrue(
	  	            areEqual,
	  	            "Mismatch in SourceWC List.\nExpected: " + Arrays.toString(SrcList) +
	  	            "\nActual: " + Arrays.toString(srcli)
	  	        );
	  		
	  		int[] UniqueList=ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 72, 4);
	  		int[] unili = getUniqueWClist();
	  		boolean areEqualUnique = Arrays.equals(unili, UniqueList);
	  		Assertion(softAssert, areEqualUnique, "Unique WordCount List is correct", "Unique WordCount List is incorrect");
			softAssert.assertTrue(areEqualUnique, "Mismatch in UniqueWC List.\nExpected: " + Arrays.toString(UniqueList)
					+ "\nActual: " + Arrays.toString(unili));
	  		
			int[] EffectList = ExcelReader.getIntegerListFromSheet(FilePath, Sheetname, 73, 4);
	  		int[] effli = getEffectiveWClist();
	  		boolean areEqualEff = Arrays.equals(effli, EffectList);
	  		Assertion(softAssert, areEqualEff, "Effective WordCount List is correct", "Effective WordCount List is incorrect");
			softAssert.assertTrue(areEqualEff, "Mismatch in EffectiveWC List.\nExpected: " + Arrays.toString(EffectList)
					+ "\nActual: " + Arrays.toString(effli));
			
			clickClose();
			ExtentReportUtil.logPass("Pop up 'Effective Word Count Based On Languages. 'is closed");
	  		clickPublish();		
	  		Assertion(softAssert, isMetrics_SignOff_AttachedTMDisplayed(), "Metrics, Sign Off & View Attached TM are displayed", "Metrics, Sign Off & View Attached TM are not displayed");
	  		clickReport();
	  		
			
			
		}
		
		public void verifyProjectOverviewforFreelancer(SoftAssert softAssert) throws InterruptedException {
			
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String Sheetname="ProjectCreationData"; 
	    	elementtobeClickable(Publish);
			Thread.sleep(5000);
	    	int srcWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 103, 1); 
			Assertion(softAssert, getSourceWC(), srcWC, "Source WordCount is correct", "Source WordCount is incorrect");
	    	int UniqueWC=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 104, 1);
	    	softAssert.assertEquals(getUniqueWC(), UniqueWC, "Incorrect Unique WordCount!");
	    	Assertion(softAssert, getUniqueWC(), UniqueWC, "Unique WordCount is correct", "Unique WordCount is incorrect");
	    	int effective=ExcelReader.getIntegerValueFromSheet(FilePath, Sheetname, 105, 1);
	    	Assertion(softAssert, getEffectiveWC(), effective, "Effective WordCount is correct", "Effective WordCount is incorrect");
	  		clickPublish();
			
		}
		public void verifyNMTproofreading(SoftAssert soft) throws InterruptedException {
			String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
	    	String Sheetname="ProjectCreationData"; 
	    	elementtobeClickable(Publish);
			Thread.sleep(5000);
			clickPublish();
			Assertion(soft, driver.findElements(applyNMT).isEmpty(), "Apply NMT button is not displayed at the Project level for proofreadingproject", "Apply NMT button is displayed for proofreading project");		
		}
		
		public void navigationToTaskList() throws InterruptedException {
			elementtobeClickable(Publish);
			Thread.sleep(5000);
			clickPublish();
			clickOnViewTask();
			
			
		}
		
		
		
		

    
		// Util method to handle dynamic date formats
		private LocalDateTime parseFlexibleDate(String dateStr)
		{
	    DateTimeFormatter[] formatters = new DateTimeFormatter[]{
	        DateTimeFormatter.ofPattern("MMM d", Locale.ENGLISH),
	        DateTimeFormatter.ofPattern("MMM dd", Locale.ENGLISH),
	    };

	    for (DateTimeFormatter formatter : formatters) {
	        try {
	            return LocalDateTime.parse(dateStr, formatter);
	        } catch (DateTimeParseException ignored) {
	            // Try next format
	        }
	    }

	    throw new IllegalArgumentException("Unrecognized date format: " + dateStr);
		}
		
		
    
    
	
	

}
