package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.glossaryProjectCreation;
import utils.TestUtil;

public class GlossaryProjectForClient extends BaseTest {

	@Test
	public void GlossaryProjectcreationClient() throws InterruptedException 
{
		TestUtil.loginAsUserByRow(driver,8);
		glossaryProjectCreation gpc = new glossaryProjectCreation(driver);
		gpc.NewGlossaryProjectCreation(false);		
}
	
}
