package tests;

import java.io.IOException;
import org.testng.annotations.Test;
import com.mailosaur.MailosaurException;
import Base.BaseTest;
import Pages.CatToolPage;

public class VerifyCatToolActions extends BaseTest {

    @Test
    public void VerifyCatToolPerfomedActions() throws InterruptedException, IOException, MailosaurException {
        CatToolPage page = new CatToolPage(driver);
        page.VerifyCatToolActionss(); // Fixed method name
    }
}