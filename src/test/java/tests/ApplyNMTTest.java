package tests;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Base.BaseTest;
import Pages.ApplyNMTProjectOverview;
import Pages.CatToolPage_Assign;
import Pages.InvitationDetails;
import Pages.ProjectCreation;
import Pages.ProjectOverviewPage;
import Pages.ProjectOverview_AssignmentPage;
import Pages.ReportPage;
import Pages.TaskListPage;
import Pages.TaskOverviewPage;
import utils.ExtentReportUtil;
import utils.TestUtil;

@Listeners(listeners.ExtentTestListener.class)

public class ApplyNMTTest extends BaseTest {
	String lsp2URL;
	String project2nelsp;

    @Test
	public void verifyApplyNmt() throws InterruptedException, AWTException {
		
		TestUtil.loginAsUserByRow(driver,1);
		ProjectCreation PC=new ProjectCreation(driver);
	    PC.providingValuestotheProjectCreation();
		ApplyNMTProjectOverview po = new ApplyNMTProjectOverview(driver);
		po.applyNMT();
		po.report();
		ReportPage rp = new ReportPage(driver, wait);
		rp.reportpage();
		Assert.assertEquals(rp.isNmtApplied(), "nmt-reverie", "NMT is not applied");
		System.out.println("NMT is Applied");
		
	}
	
	
	@Test
	public void nmtSecondLevelLSP() throws InterruptedException, AWTException {
		SoftAssert softAssert = new SoftAssert();
		TestUtil.loginAsUserByRow(driver, 1);
		ExtentReportUtil.logPass("LSP is logged in successfully");
		ProjectCreation pc = new ProjectCreation(driver);
		String projectName = pc.outsourceProjectCreationwithSingleFile();
		project2nelsp=projectName;
		ProjectOverviewPage po=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(3)));
		po.clickPublish();
		String URL = driver.getCurrentUrl();
		Thread.sleep(5000);
		ProjectOverview_AssignmentPage user=new ProjectOverview_AssignmentPage(driver);
		user.assignmentTo2ndlevelLSP();	
		Thread.sleep(6000);
		TestUtil.loginAsUserByRow(driver, 15);
		InvitationDetails inviDetail=new InvitationDetails(driver);
		inviDetail.applyNMTfromSecondLSP(softAssert, projectName);
		softAssert.assertAll();
	}

	@Test
	public void nmtProofreading_LSP() throws InterruptedException, AWTException {
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,1); 
    	ProjectCreation PC=new ProjectCreation(driver);
    	String projectName=PC.valuestotheProofreadingProject();
    	ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(2)));
    	overview.verifyNMTproofreading(softAssert);
    	ProjectOverview_AssignmentPage user=new ProjectOverview_AssignmentPage(driver);
    	user.clickAddTeam();	
    	user.enterUserName("sainath+123ass@reverieinc.com");
    	user.enterWordCount("100");
    	user.clickAssignUser();
    	user.logout();
    	Thread.sleep(5000);
    	TestUtil.loginAsUserByRow(driver, 11);
		CatToolPage_Assign ap=new CatToolPage_Assign(driver);
		ap.nmtCattoolProofreading(projectName, softAssert);	
		softAssert.assertAll(); 	
	}
	
	@Test
	public void nmtProofreading_Freelacner() throws InterruptedException, AWTException {
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,18); 
    	ProjectCreation PC=new ProjectCreation(driver);
    	String projectName = PC.providingValuesToProofreading_Freelancer();
    	ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(20)));
    	overview.navigationToTaskList();
    	TaskListPage tl=new TaskListPage(driver);
    	tl.selectTask();
    	TaskOverviewPage to=new TaskOverviewPage(driver);
    	to.clickOnCatTool();
    	CatToolPage_Assign cap=new CatToolPage_Assign(driver);
    	cap.verifyNMTCattoolFreelancer(projectName, softAssert);
    	softAssert.assertAll();
 	
	}
	
	
	
}
