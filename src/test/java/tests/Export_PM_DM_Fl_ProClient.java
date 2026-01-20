package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Base.BaseTest;
import Pages.ExportProjectOverviewPage;
import Pages.ExportTaskOverviewPage;
import Pages.ProjectOverviewPage;
import Pages.TaskListPage;
import utils.TestUtil;

public class Export_PM_DM_Fl_ProClient extends BaseTest {
	
	
  //  @Test(dependsOnMethods="tests.ProjecCreationTestCase.projectFor_TPE_AddingTask_LSP")
    
    public void exportAddTask_PM(ITestContext context) throws InterruptedException {
    	SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,19); 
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
    
   // @Test(dependsOnMethods="tests.UserAssignmentTest.userAssignment_ProjectOverview_Inhouse_LSP")
   	public void exportAllService_PM(ITestContext context) throws InterruptedException {
   		SoftAssert softAssert=new SoftAssert();
   		TestUtil.loginAsUserByRow(driver,19); 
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
    
 //   @Test(dependsOnMethods="tests.UserAssignmentTest.userAssignment_ProjectOverview_Outsource_LSP")
  	public void export11IndianLang_PM(ITestContext context) throws InterruptedException {
  		SoftAssert softAssert=new SoftAssert();
  		TestUtil.loginAsUserByRow(driver,19); 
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
    

  
  	@Test(dependsOnMethods="tests.ProjecCreationTestCase.projectFor_TPE_AddingTask_LSP")
    public void exportAddTask_DM(ITestContext context) throws InterruptedException {
    	SoftAssert softAssert=new SoftAssert();
		TestUtil.loginAsUserByRow(driver,19); 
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
   	public void exportAllService_DM(ITestContext context) throws InterruptedException {
   		SoftAssert softAssert=new SoftAssert();
   		TestUtil.loginAsUserByRow(driver,19); 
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
  	public void export11IndianLang_DM(ITestContext context) throws InterruptedException {
  		SoftAssert softAssert=new SoftAssert();
  		TestUtil.loginAsUserByRow(driver,19); 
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
}
