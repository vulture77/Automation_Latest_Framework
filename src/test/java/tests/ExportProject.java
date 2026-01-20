package tests;

import java.io.IOException;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.mailosaur.MailosaurException;

import Base.BaseTest;
import Pages.ExportProjectOverviewPage;
import Pages.ExportTaskOverviewPage;
import Pages.ProjectOverviewPage;
import Pages.TaskListPage;
import utils.TestUtil;

public class ExportProject extends BaseTest {
    
    @Test
    public void ExportProjectOverviewPageValidation() throws InterruptedException, IOException, MailosaurException {
        
        ExportProjectOverviewPage page = new ExportProjectOverviewPage(driver);
        
        // Use system-independent download path
        String downloadPath = System.getProperty("user.home") + "\\Downloads";
        
        // Call the method with the required parameter
        page.ProjectExport(downloadPath);
    }
    
    @Test(dependsOnMethods="tests.ProjecCreationTestCase.projectFor_TPE_AddingTask_LSP")
    
    public void exportAddTask(ITestContext context) throws InterruptedException {
    	SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,1); 
		String downloadPath = System.getProperty("user.home") + "\\Downloads";
		context.getAttribute("addTaskprojectId");
		driver.get((String)context.getAttribute("addTaskprojectId"));
		ExportProjectOverviewPage po=new ExportProjectOverviewPage(driver);
		po.addTaskProjectExport(downloadPath, softAssert);
		ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(20)));
		overview.clickOnViewTask("afterPublish");
		TaskListPage tl=new TaskListPage(driver);
    	tl.selectTask();
    	ExportTaskOverviewPage po1=new ExportTaskOverviewPage(driver);
    	po1.addTask_TaskExport(downloadPath, softAssert);
		softAssert.assertAll();	
    }
    
    
    @Test(dependsOnMethods="tests.UserAssignmentTest.userAssignment_ProjectOverview_Inhouse_LSP")
	public void exportAllService(ITestContext context) throws InterruptedException {
		SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,1); 
		String downloadPath = System.getProperty("user.home") + "\\Downloads";	
		driver.get((String)context.getAttribute("inhouseProjectId"));
		ExportProjectOverviewPage po=new ExportProjectOverviewPage(driver);
		po.addTaskProjectExport(downloadPath, softAssert);
		ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(20)));
		overview.clickOnViewTask("afterPublish");
		TaskListPage tl=new TaskListPage(driver);
    	tl.selectTask();
    	ExportTaskOverviewPage po1=new ExportTaskOverviewPage(driver);
    	po1.addTask_TaskExport(downloadPath, softAssert);
    
}
    
    @Test(dependsOnMethods="tests.UserAssignmentTest.userAssignment_ProjectOverview_Outsource_LSP")
  	public void export11IndianLang(ITestContext context) throws InterruptedException {
  		SoftAssert softAssert=new SoftAssert();
  		TestUtil.loginAsUserByRow(driver,1); 
  		String downloadPath = System.getProperty("user.home") + "\\Downloads";	
  		driver.get((String)context.getAttribute("indianlang"));
  		ExportProjectOverviewPage po=new ExportProjectOverviewPage(driver);
  		po.addTaskProjectExport(downloadPath, softAssert);
  		ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(20)));
  		overview.clickOnViewTask("afterPublish");
  		TaskListPage tl=new TaskListPage(driver);
      	tl.selectTask();
      	ExportTaskOverviewPage po1=new ExportTaskOverviewPage(driver);
      	po1.addTask_TaskExport(downloadPath, softAssert);
		String taskURL = driver.getCurrentUrl();
		context.setAttribute("indianlangTask", taskURL);
      	softAssert.assertAll();
      
  }
  
    @Test(dependsOnMethods="tests.ExportProject.export11IndianLang")
	public void exportUsingPreviousExport(ITestContext context) throws InterruptedException {
		SoftAssert softAssert = new SoftAssert();
		TestUtil.loginAsUserByRow(driver, 1);
		String downloadPath = System.getProperty("user.home") + "\\Downloads";	
  		driver.get((String)context.getAttribute("indianlang"));
  		Thread.sleep(5000);
  		ExportProjectOverviewPage po=new ExportProjectOverviewPage(driver);
		po.exportUsingPreviousExport(downloadPath, softAssert);
		Thread.sleep(4000);
		ProjectOverviewPage overview=new ProjectOverviewPage(driver, new WebDriverWait(driver, Duration.ofSeconds(20)));
  		overview.clickOnViewTask("afterPublish");
  		TaskListPage tl=new TaskListPage(driver);
      	tl.selectTask();
		Thread.sleep(4000);
		ExportTaskOverviewPage epoTask=new ExportTaskOverviewPage(driver);
		epoTask.exportUsingPreviousTask(downloadPath, softAssert);
		softAssert.assertAll();
  		
    }
    

    
    
}