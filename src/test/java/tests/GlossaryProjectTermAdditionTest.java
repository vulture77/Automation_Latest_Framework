package tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.GlossaryTermAdditionPage;
import utils.TestUtil;

public class GlossaryProjectTermAdditionTest extends BaseTest {
	
	@Test
	public void glossaryTermsCreation() throws InterruptedException
	{
		TestUtil.loginAsUserByRow(driver,8);
		GlossaryTermAdditionPage term = new GlossaryTermAdditionPage(driver);
		term.navigateToAddNewTerm();
	}

}
