package tests;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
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
public class UserAssignmentTest_PM extends BaseTest {
	
	
	String projectName=null;
	String URL=null;
	
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void userAssignment_ProjectOverview_Outsource_PM() throws InterruptedException, AWTException 
	{
		SoftAssert softAssert = new SoftAssert();
		TestUtil.loginAsUserByRow(driver, 23);
		ExtentReportUtil.logPass("PM is logged in successfully");
		ProjectCreation pc = new ProjectCreation(driver);
		String projectName = pc.outsourceProjectCreationwithSingleFile();
		ProjectOverviewPage po=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(3)));
		po.clickPublish();
		String URL = driver.getCurrentUrl();
		Thread.sleep(5000);
		ProjectOverview_AssignmentPage user=new ProjectOverview_AssignmentPage(driver);
		user.PerformingUserAssignmentOutsource(softAssert);
		user.logoutPM();
		ExtentReportUtil.logPass("PM is logged Out successfully");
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
		TestUtil.loginAsUserByRow(driver, 23);
		ExtentReportUtil.logPass("PM is logged in successfully");
		System.out.println(URL);
		driver.get(URL);
		Thread.sleep(6000);
		driver.navigate().to(URL);
		user.teamBoardVerificationpostAssignement(softAssert);
		softAssert.assertAll();	
	}
	

}
