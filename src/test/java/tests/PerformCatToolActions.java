package tests;

import java.io.IOException;
import org.testng.annotations.Test;
import com.mailosaur.MailosaurException;
import Base.BaseTest;
import Pages.CatToolPage;

public class PerformCatToolActions extends BaseTest {
    
    @Test
    public void CaTToolAllFunctionality() throws InterruptedException, IOException, MailosaurException {
        CatToolPage page = new CatToolPage(driver);
        page.PerformCatToolActions();
    }
}