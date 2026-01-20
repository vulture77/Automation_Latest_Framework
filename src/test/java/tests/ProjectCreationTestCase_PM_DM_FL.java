package tests;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Base.BaseTest;
import Pages.ProjectCreation;
import Pages.ProjectOverviewPage;
import Pages.ReportPage;
import Pages.TaskListPage;
import utils.TestUtil;


@Listeners(listeners.ExtentTestListener.class)
public class ProjectCreationTestCase_PM_DM_FL extends BaseTest
{

	public static String projectId;
	
	@Test(priority = 1)
	void inhouseProjectGlobalTM_PM() throws InterruptedException, AWTException 
	{

		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,19); 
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
	void mtpe_Project_ClientTM_PM() throws InterruptedException, AWTException {
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,19); 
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
	
	
	
	@Test(priority = 3)
	void projectFor_Proofreading_PM() throws InterruptedException, AWTException {
		   
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,19); 
    	ProjectCreation PC=new ProjectCreation(driver);
    	PC.providingValuetotheProofreadingProject();
    	ProjectOverviewPage overview = new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
    	overview.VerifyProjectOverviewforProofreading(softAssert);   
    	softAssert.assertAll();
   }
	
	@Test(priority = 4, retryAnalyzer = RetryAnalyzer.class)
	void projectFor_TPE_AddingTask_PM() throws InterruptedException, AWTException 
	{
        
    	SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,19); 
    	ProjectCreation PC=new ProjectCreation(driver);
    	PC.providingValuetotheProject_allChekboxesEnabled();
    	ProjectOverviewPage overview = new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
		overview.clickOnViewTask();
		TaskListPage taskList = new TaskListPage(driver);
		taskList.addNewTask(67, 1);
		taskList.clickOnProjectOverview();
		overview.VerifyProjectOverviewforTPE(softAssert);
		softAssert.assertAll();		
    }
	
	@Test(priority=5)
	void projectFor_Proofreading_DM() throws InterruptedException, AWTException 
	{
		   
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,22); 
    	ProjectCreation PC=new ProjectCreation(driver);
    	PC.providingValuetotheProofreadingProject_Dm();
    	ProjectOverviewPage overview = new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
    	overview.VerifyProjectOverviewforProofreading(softAssert);   
    	softAssert.assertAll();
   }
	
	
	@Test(priority=6)
	void translation_Freelancer() throws InterruptedException, AWTException 
	{
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,24); 
		ProjectCreation PC=new ProjectCreation(driver);
		PC.providingValuesToTranslation_Freelancer();
    	ProjectOverviewPage overview = new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
    	overview.verifyProjectOverviewforFreelancer(softAssert);
    	softAssert.assertAll();
		
	}
	

	
}
