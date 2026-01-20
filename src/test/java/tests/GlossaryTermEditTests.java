package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.GlossaryTermEditPage;
import utils.TestUtil;

public class GlossaryTermEditTests extends BaseTest {
	
	@Test
	public void glossaryTermsEdit() throws InterruptedException
	{
		TestUtil.loginAsUserByRow(driver,8);
		GlossaryTermEditPage gep = new GlossaryTermEditPage(driver);
		gep.GlossaryEdit();
	}

}
