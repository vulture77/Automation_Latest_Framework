
package tests;
import java.io.IOException;
import org.testng.annotations.Test;
import com.mailosaur.MailosaurException;
import Base.BaseTest;
import Pages.AttachTMandValidationPage;

public class AttachandvalidateTM extends BaseTest {

    @Test
    public void VerifyAttahTMsandValidation() throws InterruptedException, MailosaurException, IOException {
    	AttachTMandValidationPage page = new AttachTMandValidationPage(driver);
        page.setupProjectandvalidateattachedTM(); // Fixed method name
    }
}