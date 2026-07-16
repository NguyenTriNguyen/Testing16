package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtil {
//    thuộc tính để tạo folder lưu evidence cho các testcase
    private static final ThreadLocal<String> testFolder = new ThreadLocal<>();

//    thuộc tính để lưu các step trong từng test case
    private static final ThreadLocal<Integer> stepCount = new ThreadLocal<>();

    public static void setTestFolder(String folderPath){
        testFolder.set(folderPath);

//        reset step count về 0 mới tạo folder test mới
        stepCount.set(0);
    }

    public static void clear(){
        testFolder.remove();
        stepCount.remove();
    }

    public static void takeScreenshot(WebDriver driver, String stepName){
        try {
            String testFolderName = testFolder.get();

            String screenshotFolderName = testFolderName + File.separator + "screenshots";
            Files.createDirectories(Paths.get(screenshotFolderName));

//            tăng số bước lên 1 đơn vị
            Integer stepNumber = stepCount.get();
            stepNumber = (stepNumber == null) ? 1 : stepNumber + 1;
            stepCount.set(stepNumber);

//            quy tắc đặt tên file: step_01_enterUsername.png
            String fileName = String.format("step_%02d_%s.png", stepNumber, stepName);

//            chụp màn hình hiện tại -> lưu tạm thời vào cache(Ram)
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);


//            copy ảnh vào folder được tạo
            File destFile = new File(screenshotFolderName, fileName);
            Files.copy(srcFile.toPath(),destFile.toPath());


        } catch (Exception e) {
            System.out.println("Error talking screenshot" + e.getMessage());
        }
    }

}
