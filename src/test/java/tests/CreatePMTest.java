package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CreateAssociate;
import utils.TestUtil;

public class CreatePMTest extends BaseTest {
    
	@Test
	public void  pmCreation() throws InterruptedException {
		TestUtil.loginAsUserByRow(driver,2);
		Thread.sleep(3000);
		CreateAssociate ca = new CreateAssociate(driver);
		String name = ca.creatingAnPM();
		ca.assertion(ca.getUserName(), name,"Newly created PM is found in Manage User page", "Newly created PM is not found in Manage User page");
	}
}
