package tests;

import java.io.IOException;
import org.testng.annotations.Test;
import com.mailosaur.MailosaurException;
import Base.BaseTest;
import Pages.CatToolPage;

public class CatToolSearhSegment extends BaseTest {

    @Test
    public void VerifyCatToolSearhSegment() throws InterruptedException, IOException, MailosaurException {
        CatToolPage page = new CatToolPage(driver);
        page.SearchsourceandTarget(); // Fixed method name
    }
}