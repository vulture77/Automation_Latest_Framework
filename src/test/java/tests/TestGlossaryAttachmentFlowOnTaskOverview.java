package tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;


import Base.BaseTest;
import Pages.AttachGlossaryProjectOverview;
import utils.TestUtil;

public class TestGlossaryAttachmentFlowOnTaskOverview extends BaseTest {
	
	@Test
	
	public  void VerifyGlossaryAttachmentInTaskOverview() throws InterruptedException 
	{
		AttachGlossaryProjectOverview APO = new AttachGlossaryProjectOverview(driver);
		TestUtil.loginAsUserByRow(driver,9);
		APO.taskOverViewGlossary();

		
	}
	
	

}
