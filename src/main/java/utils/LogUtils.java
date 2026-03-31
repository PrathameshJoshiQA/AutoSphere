package utils;

import io.qameta.allure.Attachment;

public class LogUtils {
	 @Attachment(value = "{message}", type = "text/plain")
	    public static String attachLog(String message) {
	        System.out.println(message); // still prints to console
	        return message;              // attaches to Allure report
	 }
}
