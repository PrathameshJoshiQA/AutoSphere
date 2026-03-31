package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Attachment;

public class ScreenshotUtils {
	 @Attachment(value = "{stepName}", type = "image/png")
	    public static byte[] captureStep(WebDriver driver, String stepName) {
	        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	 }

}
