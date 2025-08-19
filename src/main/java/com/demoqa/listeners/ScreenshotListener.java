package com.demoqa.listeners;

import com.demoqa.drivers.DriverManager;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;

public class ScreenshotListener extends TestListenerAdapter {
    @Attachment(value = "Page screenshot",type ="image/png")    // просто делает скриншот
    public byte [] saveScreenshotAsPng() {
        return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
    }
 // csv file autoTestsResul

    @Override
    public void onTestFailure(ITestResult result ){  //делает скриншот падающего теста
        saveScreenshotAsPng();
     //обращаемся к autoTestsResult  и добавлять туда упавшие тексты
    }

    public void onTestSuccess(ITestResult tr){
        // обращаемся и добавляем туда пройденные тесты в этот файл
    }
}
