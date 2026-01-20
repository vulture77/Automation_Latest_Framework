package tests;

import java.io.IOException;
import org.testng.annotations.Test;
import com.mailosaur.MailosaurException;
import Base.BaseTest;
import Pages.OutsourceAssignmentPage;

public class VerifyUserAssignmentToLSPAndtohisAssociatesFromTaskOverview extends BaseTest {

    @Test
    public void VerifydifferentroleAssignment() throws InterruptedException, IOException, MailosaurException {
        OutsourceAssignmentPage page = new OutsourceAssignmentPage(driver);
        
        String projectName = page.AssigmentfromTaskOverviewPageAddTask();
        page.acceptProjectAsLSPandAssignAssociates(projectName, true);
        page.loginAsCreatorAndValidateActionsonLSPAssignment(projectName,"file2");       

    }
}








