package tests;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Base.BaseTest;
import Pages.CatToolPage_Assign;
import Pages.InvitationDetails;
import Pages.ProjectCreation;
import Pages.ProjectOverviewPage;
import Pages.ProjectOverview_AssignmentPage;
import utils.ExtentReportUtil;
import utils.TestUtil;

@Listeners(listeners.ExtentTestListener.class)
public class UserAssignmentTest extends BaseTest
{

	String lsp2URL;
	String project2nelsp;
	
	@Test(priority = 1, retryAnalyzer = RetryAnalyzer.class)
	public void userAssignment_ProjectOverview_Inhouse_LSP(ITestContext context) throws InterruptedException, AWTException 
	{
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,1); 
		ExtentReportUtil.logPass("LSP is logged in successfully");
		ProjectCreation pc=new ProjectCreation(driver);
		String projectName = pc.InhouseProjectCreation();
		ProjectOverviewPage po=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(3)));
		po.clickPublish();
		context.setAttribute("inhouseProjectId", driver.getCurrentUrl());
		Thread.sleep(5000);
		ProjectOverview_AssignmentPage user=new ProjectOverview_AssignmentPage(driver);
		user.PerformingUserAssignment(softAssert);
		user.logout();
		Thread.sleep(5000);
		TestUtil.loginAsUserByRow(driver, 11);	
		ExtentReportUtil.logPass("Associate-1 is logged in successfully");
		CatToolPage_Assign ap=new CatToolPage_Assign(driver);
		ap.associate1(projectName, softAssert);
		Thread.sleep(5000);
		TestUtil.loginAsUserByRow(driver, 12);
		ExtentReportUtil.logPass("Associate-2 is logged in successfully");
		ap.associate2(projectName, softAssert);
		Thread.sleep(5000);
		TestUtil.loginAsUserByRow(driver, 13);
		ExtentReportUtil.logPass("Associate-3 is logged in successfully");
		ap.associate3(projectName, softAssert);
		Thread.sleep(7000);
		softAssert.assertAll();		
	}
	
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void userAssignment_ProjectOverview_Outsource_LSP(ITestContext context) throws InterruptedException, AWTException 
	{
		SoftAssert softAssert = new SoftAssert();
		TestUtil.loginAsUserByRow(driver, 1);
		ExtentReportUtil.logPass("LSP is logged in successfully");
		ProjectCreation pc = new ProjectCreation(driver);
		String projectName = pc.outsourceProjectCreationwithSingleFile();
		ProjectOverviewPage po=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(3)));
		po.clickPublish();
		String URL = driver.getCurrentUrl();
		context.setAttribute("indianlang", URL);
		Thread.sleep(5000);
		ProjectOverview_AssignmentPage user=new ProjectOverview_AssignmentPage(driver);
		user.PerformingUserAssignmentOutsource(softAssert);
		user.logout();
		ExtentReportUtil.logPass("LSP is logged Out successfully");
		Thread.sleep(5000);
		TestUtil.loginAsUserByRow(driver, 11);
		CatToolPage_Assign ap=new CatToolPage_Assign(driver);
		ap.associate1(projectName, softAssert);	
		Thread.sleep(5000);
		TestUtil.loginAsUserByRow(driver, 14);
		InvitationDetails inv=new InvitationDetails(driver);
		inv.freelancerAcceptingProject(softAssert, projectName, 207, 2070);
		ap.freelancerNavigationtoCatTool(softAssert, 207, 10);
		Thread.sleep(5000);
		TestUtil.loginAsUserByRow(driver, 1);
		ExtentReportUtil.logPass("LSP is logged in successfully");
		System.out.println(URL);
		driver.get(URL);
		Thread.sleep(6000);
		driver.navigate().to(URL);
		user.teamBoardVerificationpostAssignement(softAssert);
		softAssert.assertAll();	
	}
	
	@Test(priority=3, retryAnalyzer = RetryAnalyzer.class)
	public void userAssignment2ndlevelLSP() throws InterruptedException, AWTException 
	{
		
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
		lsp2URL=inviDetail.userAssignmentFrom2ndlevelLSP(softAssert, projectName);
		Thread.sleep(4000);
		TestUtil.loginAsUserByRow(driver, 16);
		CatToolPage_Assign page=new CatToolPage_Assign(driver);
		page.associate11(projectName, softAssert);	
		Thread.sleep(4000);
		TestUtil.loginAsUserByRow(driver, 14);
		int wcCount = inviDetail.freelancerAcceptingProject(softAssert, projectName);
		page.freelancerWordcountVerification(softAssert, wcCount);
		softAssert.assertAll();
	}
	
	
	@Test(dependsOnMethods = "userAssignment2ndlevelLSP", retryAnalyzer = RetryAnalyzer.class)
	public void userAssignment2ndlevelLSP_reAssigning() throws InterruptedException {
		SoftAssert softAssert = new SoftAssert();
		TestUtil.loginAsUserByRow(driver, 15);
		ExtentReportUtil.logPass("LSP is logged in successfully");
		Thread.sleep(2000);
		driver.get("https://staging.prabandhak.in/#/app/marketplace/invitation");
		Thread.sleep(4000);
		InvitationDetails inviDetail = new InvitationDetails(driver);
		inviDetail.deActivateUser_ReAssignement(softAssert, project2nelsp);
		softAssert.assertAll();
		
	}
	
		
		
		


}
