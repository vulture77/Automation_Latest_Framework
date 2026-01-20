package tests;

import java.io.IOException;
import org.testng.annotations.Test;
import com.mailosaur.MailosaurException;
import Base.BaseTest;
import Pages.OutsourceAssignmentPage;

public class TestFreelancerAssignmentViaTaskOverview extends BaseTest {

    @Test
    public void VerifyFreelancerAssignment() throws InterruptedException, IOException, MailosaurException {
        OutsourceAssignmentPage page = new OutsourceAssignmentPage(driver);
        
		String projectName = page.AssigmentfromTaskOverviewPage();
        page.acceptProjectAsFreelancer(projectName,true);
        page.loginAsCreatorAndOpenProject(projectName,"file1");
        page.AcceptProjectasFreelancertwo(projectName);
        page.loginAsCreatorAndValidateActions(projectName,"file1");  


    }
}








