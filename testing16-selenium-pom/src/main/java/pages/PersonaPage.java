package pages;

import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;

public class PersonaPage extends BasePage{
//    Flow: click vào avatar -> click nút + -> upload hình
//    kiểm tra: success toast, button save

    private static final By AVATAR_IMG = By.xpath("//div[@class='orangehrm-edit-employee-image']//img[@class='employee-image']");

    private static final By UPLOAD_BTN = By.xpath("//button[contains(@class,'employee-image-action')]");

    private static final By FILE_INPUT = By.xpath("//input[@type='file']");

    private static final By SAVE_BTN = By.xpath("//button[@type='submit']");

    private static final By SUCCESS_TOAST = By.xpath("//div[contains(@class,'oxd-toast')]");

    public PersonaPage (WebDriver driver, WebDriverWait wait){
        super(driver,wait);
    }

    public void open(String empNumber){
        Allure.step("Open personal detail page",() ->{
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewPhotograph/empNumber/" + empNumber);

            wait.until(ExpectedConditions.visibilityOfElementLocated(AVATAR_IMG));
        });
    }

    public void upLoadAvatar(String fileName) throws InterruptedException{
        Allure.step("upload avatar file" + fileName,()->{
//            B1 Click vao avatar
            WebElement avatarImg = wait.until(ExpectedConditions.elementToBeClickable(AVATAR_IMG));
            highlight(avatarImg);
            avatarImg.click();
            unhighlight(avatarImg);

//            B2 click vào nút + de upload avatar
            WebElement uploadbtn = wait.until(ExpectedConditions.elementToBeClickable(UPLOAD_BTN));
            highlight(uploadbtn);
            uploadbtn.click();
            unhighlight(uploadbtn);

//            B3 đợi hiển thị file input -> truyen path image vào file input

            WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(FILE_INPUT));
//            ghép path tuyệt đối -> src/test/resouces/images
            String filePath = new File("src/test/resources/images/" + fileName).getAbsolutePath();
            fileInput.sendKeys(filePath);
            Thread.sleep(2000);

//            B4 click nút save
            WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(SAVE_BTN));
            highlight(saveBtn);
            saveBtn.click();
            unhighlight(saveBtn);

            Thread.sleep(2000);
        });
    }
    public boolean isAvatarUploadSuccessfully(){
        return Allure.step("Check avatar upload successfully",() ->{
            WebElement successToast = wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_TOAST));
            return successToast.isDisplayed();
        });
    }
}
