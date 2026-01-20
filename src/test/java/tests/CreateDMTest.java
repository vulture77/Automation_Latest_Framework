package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CreateAssociate;
import utils.TestUtil;

public class CreateDMTest extends BaseTest{

	@Test
	public void  dmCreation() throws InterruptedException {
		TestUtil.loginAsUserByRow(driver,2);
		Thread.sleep(3000);
		CreateAssociate ca = new CreateAssociate(driver);
		String name = ca.creatingAnDM();
		ca.assertion(ca.getUserName(), name,"Newly created DM is found in Manage User page", "Newly created DM is not found in Manage User page");
	}

}
	
	


