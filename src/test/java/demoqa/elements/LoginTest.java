package demoqa.elements;

import demoqa.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;


import static com.demoqa.drivers.DriverManager.getDriver;

public class LoginTest extends BaseTest {
    @BeforeMethod
    void openLoginPage() {
        // Открываем страницу перед каждым тестом
        browserManager.open("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    void positiveLoginTest() {
        loginPage.clickElement(loginPage.userNameInput)
                .inputText(loginPage.userNameInput, "admin")
                .clickElement(loginPage.userPasswordInput)
                .inputText(loginPage.userPasswordInput, "admin123")
                .clickElement(loginPage.submitButton);

        // Ждем, пока URL изменится на дашборд
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index"));

        Assert.assertEquals(driver.getCurrentUrl(),
                "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index",
                "Correct URL after login!");
    }

    @Test
    void negativeLoginTest() {
        loginPage.clickElement(loginPage.userNameInput)
                .inputText(loginPage.userNameInput, "wrongUser")
                .clickElement(loginPage.userPasswordInput)
                .inputText(loginPage.userPasswordInput, "wrongPass")
                .clickElement(loginPage.submitButton);

        // Ждем появления сообщения об ошибке
        new WebDriverWait(driver, Duration.ofSeconds(6))
                .until(ExpectedConditions.visibilityOf(loginPage.InvalidCredentialMessage));

        Assert.assertTrue(loginPage.InvalidCredentialMessage.isDisplayed(),
                "Error message is displayed for invalid login!");
    }
   /* @BeforeClass
    void setup() {
        browserManager.open("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
       // driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test(enabled = true)
    void positiveLoginTest() throws InterruptedException {
        loginPage.clickElement(loginPage.userNameInput)
                .inputText(loginPage.userNameInput, "admin")
                .clickElement(loginPage.userPasswordInput)
                .inputText(loginPage.userPasswordInput, "admin123")
                .clickElement(loginPage.submitButton);
        Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index", "Correct!");
        Thread.sleep(3000);
        browserManager.goBack();
        Thread.sleep(3000);
        browserManager.goForward();
        Thread.sleep(3000);
        browserManager.refreshThePage();

    }

    @Test(enabled = false)
    void negativeLoginText() {
        loginPage.clickElement(loginPage.userNameInput)
                .inputText(loginPage.userNameInput, loginPage.correctLogin.getText())
                .clickElement(loginPage.userPasswordInput)
                .inputText(loginPage.userPasswordInput, loginPage.correctPassword.getText())
                .clickElement(loginPage.submitButton);

        new WebDriverWait(driver, Duration.ofSeconds(6)).until(ExpectedConditions.visibilityOf(loginPage.InvalidCredentialMessage));
        Assert.assertTrue(loginPage.InvalidCredentialMessage.isDisplayed());


    }*/
}
