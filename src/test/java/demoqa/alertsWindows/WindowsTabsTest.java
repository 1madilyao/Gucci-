package demoqa.alertsWindows;

import com.demoqa.drivers.DriverManager;
import demoqa.BaseTest;
import org.testng.annotations.Test;

public class WindowsTabsTest extends BaseTest {
    @Test
    public void testWindowTab() throws InterruptedException{
        DriverManager.getDriver().get("https://demoqa.com/browser-windows");  // открываем страницу
        browserWindows.clickTab();
        browserWindows.clickTab();
        browserWindows.clickTab();// кликаем

        Thread.sleep(5000);
        windowManager.switchToParent();// переключаемся на самую первую вкладку // переходим на родителя
        Thread.sleep(5000);
        windowManager.switchToWindow(2);//переключаемся  по вкладкам тндекс начинается с нуля
        Thread.sleep(5000);
        windowManager.switchToParentWithChildClose(); // переходим к родтелю потом закрываем все вкладки
        Thread.sleep(5000);
    }
}
