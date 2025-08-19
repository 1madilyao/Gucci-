package demoqa.homework;

import com.demoqa.drivers.DriverManager;
import com.demoqa.pages.BasePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class WaitExamples extends BasePage {

        @Test
        void testHM() {
            // Используем драйвер через DriverManager
            DriverManager.getDriver().get("file:///Users/1madilyao/Desktop/test_page.html");

            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));

            // Ожидаем, пока заголовок страницы точно равен указанному
            wait.until(ExpectedConditions.titleIs("ExpectedConditions Test Page"));

            // Ожидаем, что заголовок страницы содержит часть текста
            wait.until(ExpectedConditions.titleContains("Test"));

            // Ждем, пока текущий URL точно равен указанному
            wait.until(ExpectedConditions.urlToBe("file:///Users/1madilyao/Desktop/test_page.html"));

            // Ждем, чтобы URL содержал слово "test_page"
            wait.until(ExpectedConditions.urlContains("test_page"));
        }
  /*  @Test
    void testHM(){
        driver.get("file:///Users/1madilyao/Desktop/test_page.html");

        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
        //ожидает , пока заголовок страницы станет точно равным переданному значению
        wait.until(ExpectedConditions.titleIs("ExpectedConditions Test Page"));

        //ожидает , что заголовок страницы будет содержать часть текста
        wait.until(ExpectedConditions.titleContains("Test"));

        // ждет , пока текущий URL будет точно равен указанному:
        wait.until(ExpectedConditions.urlToBe("file:///Users/1madilyao/Desktop/test_page.html"));

        // ждёт, чтобы URL просто содержал слово "test_page".
        wait.until(ExpectedConditions.urlContains("test_page"));

    }*/
}
