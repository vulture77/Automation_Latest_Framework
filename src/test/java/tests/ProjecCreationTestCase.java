
package tests;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Base.BaseTest;
import Pages.ProClientDetailsPage;
import Pages.ProClientProjectPage;
import Pages.ProjectCreation;
import Pages.ProjectOverviewPage;
import Pages.ReportPage;
import Pages.RequestProjectPage;
import Pages.TaskListPage;
import Pages.TaskOverviewPage;
import utils.ExtentReportUtil;
import utils.TestUtil;

@Listeners(listeners.ExtentTestListener.class)
public class ProjecCreationTestCase extends BaseTest {
    
	
	public static String projectId;
	
	
	
	
	@Test(priority = 1)
	void inhouseProjectGlobalTM_LSP() throws InterruptedException, AWTException 
	{

		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,1); 
    	ProjectCreation PC=new ProjectCreation(driver);
    	String[] test = PC.providingValuestotheProjectCreation();
    	ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
    	projectId=driver.getCurrentUrl();
    	overview.VerifyProjectOverviewPage(test, softAssert);
    	ReportPage rp = new ReportPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
		rp.isTMApplied(softAssert);
		softAssert.assertAll();
		
	}
   
	@Test(priority = 2)
   void outsourceProject_NoTM_FolderUpload_LSP() throws InterruptedException, AWTException 
   {
	   	SoftAssert softAssert=new SoftAssert();
	   	TestUtil.loginAsUserByRow(driver,1); 
   		ProjectCreation PC=new ProjectCreation(driver);
   		String[] arr = PC.ValuestotheProjectCreationforFolderUpload();
   		ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
   		overview.VerifyProjectOverviewPageforFolderUpload(arr, softAssert);
   		ReportPage rp = new ReportPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
		rp.isNoTMApplied(softAssert);
		softAssert.assertAll();
   		
	   
   }
  
   @Test(priority = 3)
   void mtpe_Project_ClientTM_LSP() throws InterruptedException, AWTException {
	SoftAssert softAssert=new SoftAssert();
	TestUtil.loginAsUserByRow(driver,1); 
	ProjectCreation PC=new ProjectCreation(driver);
   	String[] values =PC.providingValuestotheProjectCreationMTPE();
   	Thread.sleep(20000);
   	ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
   	projectId=driver.getCurrentUrl();
   	overview.VerifyProjectOverviewPageMTPE(values, softAssert);
   	ReportPage rp = new ReportPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
	rp.isTMApplied(softAssert);
   	softAssert.assertAll();	   
   }
   
   
   
   @Test(priority = 4)
   void rtl_langauge_Project_ClientTM_LSP() throws InterruptedException, AWTException 
   {
	   SoftAssert softAssert=new SoftAssert();
	   TestUtil.loginAsUserByRow(driver,1);
	   ProjectCreation PC=new ProjectCreation(driver);
	   PC.providingValuestotheProjectCreationRTL();
	   ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
	   overview.VerifyProjectOverviewPageRTL(softAssert);
	   ReportPage rp = new ReportPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
	   rp.isTMApplied(softAssert);
	   softAssert.assertAll();	   
   }
   
   @Test(priority=4, retryAnalyzer = RetryAnalyzer.class)
   void adding_Task_Hindi_LSP() throws InterruptedException, AWTException 
   {
		SoftAssert softAssert = new SoftAssert();
		TestUtil.loginAsUserByRow(driver, 1);
		ProjectCreation PC = new ProjectCreation(driver);
		PC.providingValuestotheProjectCreationHindi();
		ProjectOverviewPage overview = new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
		overview.clickOnViewTask();
		TaskListPage taskList = new TaskListPage(driver);
		taskList.selectDocxTask("Hindi Source File.docx");
		TaskOverviewPage taskOverview = new TaskOverviewPage(driver);
		taskOverview.VerifyTaskOverviewPage(softAssert, 5);
		taskList.addNewTask(49, 1);
		taskList.selectnewlyaddedTask("Hindi Source File2.docx");
		taskOverview.VerifyTaskOverviewPage(softAssert, 4);
		taskList.clickOnProjectOverview();
		overview.VerifyProjectOverviewPageforHindi(softAssert);
		ReportPage rp = new ReportPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
		rp.isTMApplied(softAssert);
    }
   
   @Test(priority = 5)
   void projectFor_Proofreading_LSP() throws InterruptedException, AWTException {
	   
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,1); 
    	ProjectCreation PC=new ProjectCreation(driver);
    	PC.providingValuetotheProofreadingProject();
    	ProjectOverviewPage overview = new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
    	overview.VerifyProjectOverviewforProofreading(softAssert);   
    	softAssert.assertAll();
   }
   
   @Test(priority = 6, retryAnalyzer = RetryAnalyzer.class)
   void projectFor_TPE_AddingTask_LSP(ITestContext context) throws InterruptedException, AWTException 
	{
        
    	SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,1); 
    	ProjectCreation PC=new ProjectCreation(driver);
    	PC.providingValuetotheProject_allChekboxesEnabled();
    	String url=driver.getCurrentUrl();
    	context.setAttribute("addTaskprojectId", url);	
    	ProjectOverviewPage overview = new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
		overview.clickOnViewTask();
		TaskListPage taskList = new TaskListPage(driver);
		taskList.addNewTask(67, 1);
		taskList.clickOnProjectOverview();
		overview.VerifyProjectOverviewforTPE(softAssert);
		softAssert.assertAll();		
    }
   
   @Test(priority = 0, retryAnalyzer = RetryAnalyzer.class)
   void proClientProjectRequest_File() throws InterruptedException, AWTException {
	   SoftAssert softAssert = new SoftAssert();
	   TestUtil.loginAsUserByRow(driver, 20);
	   ExtentReportUtil.logPass("ProClient user Logged in Successfully");
	   RequestProjectPage PC = new RequestProjectPage(driver);
	   PC.providingValueToRequestProject();
	   Thread.sleep(5000);
	   TestUtil.loginAsUserByRow(driver, 1);
	   ExtentReportUtil.logPass("LSP user Logged in Successfully");
	   ProClientProjectPage pro = new ProClientProjectPage(driver);
	   pro.accpetingProClientProject();
	   ProjectOverviewPage overview = new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
	   overview.VerifyProjectOverviewpageforProclientrequestedProject(softAssert);
	   ReportPage rp = new ReportPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
	   rp.isTMApplied(softAssert);
	   rp.logout();
	   Thread.sleep(5000);
	   TestUtil.loginAsUserByRow(driver, 20);
	   ExtentReportUtil.logPass("ProClient user Logged in Successfully");
	   ProClientDetailsPage vp=new ProClientDetailsPage(driver);
	   vp.VerifyProClientDetailsPage(softAssert);
	   softAssert.assertAll();   
	   
   }
   
   @Test(priority=0, retryAnalyzer = RetryAnalyzer.class)
   void proClientPMProjectRequest_Folder() throws InterruptedException, AWTException {
	   SoftAssert softAssert = new SoftAssert();
	   TestUtil.loginAsUserByRow(driver, 21);
	   ExtentReportUtil.logPass("ProClient PM user Logged in Successfully");
	   RequestProjectPage PC = new RequestProjectPage(driver);
	   PC.providingValueToRequestProject_Folder();
	   Thread.sleep(5000);
	   TestUtil.loginAsUserByRow(driver, 1);
	   ExtentReportUtil.logPass("LSP user Logged in Successfully");
	   ProClientProjectPage pro = new ProClientProjectPage(driver);
	   pro.accpetingProClientPMProject();
	   ProjectOverviewPage overview = new ProjectOverviewPage(driver,  new WebDriverWait(driver, Duration.ofSeconds(2)));
	   overview.VerifyProjectOverviewpageforProclientPMrequestedProject(softAssert);
	   ReportPage rp = new ReportPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
	   rp.isTMApplied(softAssert);
	   rp.logout();
	   Thread.sleep(5000);
	   TestUtil.loginAsUserByRow(driver, 21);
	   ExtentReportUtil.logPass("ProClient PM user Logged in Successfully");
	   ProClientDetailsPage vp=new ProClientDetailsPage(driver);
	   vp.VerifyProClientPMDetailsPage(softAssert);
	   softAssert.assertAll();   
	   
   }
   
   
  
   
   
   
   
   
  
   
  
   
   
   
	
		
	
	
}

	

