package tests;

import java.io.IOException;
import org.testng.annotations.Test;
import com.mailosaur.MailosaurException;
import Base.BaseTest;
import Pages.ApplyNMTTaskOverviewPage;

public class ApplyNMTTaskOverview extends BaseTest {

    @Test
    public void VerifyNMTTask() throws InterruptedException, IOException, MailosaurException {
    	ApplyNMTTaskOverviewPage page = new ApplyNMTTaskOverviewPage(driver);
        page.AppyTMfromTaskPage(); // Fixed method name
    }
}




