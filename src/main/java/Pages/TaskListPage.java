package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ExcelReader;
import utils.ExtentReportUtil;

public class TaskListPage  extends BasePage{

	
	private By TaskList = By.xpath("//tr/td[2]"); // Common Xpath for all tasks in the list
	private By AddTask = By.xpath("//span[text()='Add task']"); // Add Task Button
	private By UploadSorce = By.xpath("(//input[@type='file'])[1]"); // Upload Source File
	private By AddTaskButton = By.xpath("(//span[text()='Add task'])[2]"); // Add Task Button in the modal
	private By ProjectOverview = By.xpath("//span[contains(text(),'Project Overview')]");
	private By LastTask = By.xpath("(//tr/td[2])[3]"); // Last task in the list
	private By toastMessageLocator = By.xpath("//div[@class='toast-message']");
	
	
	public TaskListPage(WebDriver driver) 
	{
		super(driver);
	
	}
	
	public void clickOnProjectOverview() {
		
		elementtobeClickable(ProjectOverview);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessageLocator));
		click(ProjectOverview);
	}
	
	public void selectDocxTask(String TaskName) 
	
	{
		
		selectValue(TaskList, TaskName);
	}
	public void selectnewlyaddedTask(String TaskName) {
		wait=new WebDriverWait(driver, Duration.ofSeconds(180));
		wait.until(ExpectedConditions.visibilityOfElementLocated(LastTask));
		selectValue(TaskList, TaskName);
		
	}
	
	public void clickOnAddTask(By Loc) 
	{
		elementtobeClickable(Loc);
		click(Loc);
	}
		
	public void uploadFile(String Path1) throws InterruptedException 
    {
		uploadingFile(UploadSorce, Path1);
    }
	
	
	public void addNewTask(int row, int colmn) throws InterruptedException {
		String FilePath=System.getProperty("user.dir")+"\\test-data\\GeneratedEmails.xlsx";
    	String Sheetname="ProjectCreationData";   
    	String FilePa=System.getProperty("user.dir");
    	String File1=FilePa+ExcelReader.getStringValue(FilePath, Sheetname, row, colmn);
    	clickOnAddTask(AddTask);
    	uploadFile(File1);
    	clickOnAddTask(AddTaskButton);
    	elementtobeClickable(AddTask);
    	ExtentReportUtil.logPass("Task added successfully");
    	
    	
	}
	
	public void selectTask() {
		wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(TaskList)).click();
		
	}
	
	

}
