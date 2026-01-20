package tests;
import java.io.IOException;
import org.testng.annotations.Test;
import com.mailosaur.MailosaurException;
import Base.BaseTest;
import Pages.OutsourceAssignmentPage;

public class UserAssignmentDeactivationandReassignmentTest extends BaseTest {

    @Test
    public void UserAssignmentandDeactivationLifecycleTest() throws InterruptedException, IOException, MailosaurException {
        OutsourceAssignmentPage page = new OutsourceAssignmentPage(driver);
        String projectName = page.ProjectSetupforMTPEProofreading();
        page.AssigmentfromProjectOverviewPageMTPE(projectName);
        page.acceptProjectAsFreelancer(projectName,false);
        page.acceptProjectAsLSPandAssignAssociates(projectName, false);
        page.CreatorDeactivatingRolesandReassigning(projectName);
        page.AssigmentfromProjectOverviewPageMTPEAssocaite(projectName);
        page.VerifyAssociateWordcount(projectName);
                    
    }
}








