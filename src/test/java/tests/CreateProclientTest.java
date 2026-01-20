package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CreateClientPage;
import utils.ExtentReportUtil;
import utils.TestUtil;

public class CreateProclientTest  extends BaseTest{
	

	@Test
	public void clientCreation() throws InterruptedException {
		TestUtil.loginAsUserByRow(driver,2);
		Thread.sleep(3000);
		CreateClientPage cp = new CreateClientPage(driver);
        String proclientname = cp.creatingProClient();
        cp.assertion(cp.getProClientName(), proclientname, "Newly created Pro-client is found in Manage Client page", "Newly created Pro-client is not found in Manage Client page");
		
	}

}
	
