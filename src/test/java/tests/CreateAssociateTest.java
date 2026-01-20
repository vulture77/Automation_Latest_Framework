package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CreateAssociate;
import utils.TestUtil;

public class CreateAssociateTest extends BaseTest{
	
	@Test
	public void  associateCreation() throws InterruptedException {
		
		TestUtil.loginAsUserByRow(driver,2);
		Thread.sleep(3000);
		CreateAssociate ca = new CreateAssociate(driver);
		String name = ca.creatingAnAssociate();
		ca.assertion(ca.getUserName(), name,"Newly created Associate is found in Manage User page", "Newly created Associate is not found in Manage User page");
	}
	

}
