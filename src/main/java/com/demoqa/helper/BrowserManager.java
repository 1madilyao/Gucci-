package com.demoqa.helper;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.LinkedList;
import java.util.Set;

public class BrowserManager {

    private WebDriver driver;

    public BrowserManager(WebDriver driver) {
        this.driver = driver;
    }

    public void open(final String URL) {
        driver.navigate().to(URL); // navigate to  сохраняет историю посещений
        // driver.get  не сохраняет
    }

    public void goBack() {  // нажимает кнопку назад
        driver.navigate().back();
    }

    public void goForward() {  // нажимает кнопку вперед
        driver.navigate().forward();
    }

    public void refreshThePage() {
        driver.navigate().refresh();  // обновляет страницу
    }

    public static class WindowManager {
        private WebDriver driver;
        private WebDriverWait wait;

        public WindowManager(WebDriver driver) {
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        public Set<String> getWindowTab() {
            return driver.getWindowHandles(); // метод берет все вкладки у браузера и сохраняет в сет // возваращает список вкладок
        }

        public void switchToWindow(int index) {  // linked  использвали потому что нужен порядок
            LinkedList<String> windowsID = new LinkedList<>(getWindowTab()); //переключаемся вкладки
            if (index < 0 || index > windowsID.size()) { // если больше вкладок чем список
                throw new IllegalArgumentException("Вы указали не верный индекс");
            }
            driver.switchTo().window(windowsID.get(index)); // переключаемся к окошке по индексу
        }

        public void switchToParent() { // переключаемся на самую первую вкладку // переходим на родителя
            LinkedList<String> windowsID = new LinkedList<>(getWindowTab());
            driver.switchTo().window(windowsID.getFirst());
        }

        public void switchToParentWithChildClose() { // переходим к родтелю потом закрываем все вкладки
            switchToParent();
            LinkedList<String> windowsID = new LinkedList<>(getWindowTab());
            for (int i = 0; i < windowsID.size(); i++) {
                driver.switchTo().window(windowsID.get(i));// каждому переключаемя проходится по дочерним вкладкам
                driver.close(); // закрываем вкладку
            }
        }
    }
    public static class IframeManager {
        private WebDriver driver;
        private WebDriverWait webDriverWait;

        public IframeManager(WebDriver driver) {
            this.webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            this.driver = driver;
        }

        public IframeManager switchToFrame(WebElement element) {
            try {
                webDriverWait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
            } catch (TimeoutException e) {
                e.printStackTrace();
            }
            return this;
        }

        public IframeManager switchtoParent() {
            driver.switchTo().parentFrame();
            return this;
        }

        public IframeManager switchToFrameByIndex(int index) {
            driver.switchTo().frame(index);
            return this;
        }
    }

}
