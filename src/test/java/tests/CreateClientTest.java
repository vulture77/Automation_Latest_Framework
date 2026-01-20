package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CreateClientPage;
import utils.TestUtil;

public class CreateClientTest extends BaseTest{

		@Test
		public void  clientCreation() throws InterruptedException {
			TestUtil.loginAsUserByRow(driver,2);
			Thread.sleep(3000);
			CreateClientPage cc = new CreateClientPage(driver);
			String name = cc.creatingClient();
			cc.assertion(cc.getClientName(), name, "Newly created Client is found in Manage Client page", "Newly created Client is not found in Manage Client page");
		}

}
