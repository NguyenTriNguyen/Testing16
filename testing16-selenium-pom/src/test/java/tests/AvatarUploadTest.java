package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PersonaPage;
import utils.ConfigReader;

@Epic("OrangeHRM web")
@Feature("PIM - Employee photo")
public class AvatarUploadTest extends BaseTest{
    private static final String EMP_NUMBER = "7";
    private static final String AVATAR_TEST = "avatar_test.png";
    private PersonaPage personaPage;

    @BeforeMethod
    public void loginAndOpenPersonalPage() throws InterruptedException{
        LoginPage loginPage = new LoginPage(getDriver(), getWait());
        String username = ConfigReader.get("admin.username");
        String password = ConfigReader.get("admin.password");
        loginPage.login(username,password);

        personaPage = new PersonaPage(getDriver(),getWait());
        personaPage.open(EMP_NUMBER);
    }

    @Story("Upload avatar")
    @Severity(SeverityLevel.NORMAL)
    @Description("Upload avatar success")
    @Test(description = "Test upload avatar success")
    public  void testUploadAvatarSuccess() throws InterruptedException{
        personaPage.upLoadAvatar(AVATAR_TEST);

        boolean isUploaded = personaPage.isAvatarUploadSuccessfully();
        Assert.assertTrue(isUploaded,"Avatar upload fail");
    }

}
