package demoqa.elements;

import com.demoqa.pages.elements.Buttons;
import demoqa.BaseTest;
import org.testng.annotations.Test;

public class ButtonsTest extends BaseTest {
    @Test
    public void buttonsTest() throws InterruptedException {
        browserManager.open("https://demoqa.com/buttons");
        actions.doubleClick(buttons.doubleClickBtn);
       // Thread.sleep(3000);
        actions.rightClick(buttons.rightClickBtn);
      //  Thread.sleep(3000);
        actions.click(buttons.clickMeBtn);
        Thread.sleep(3000);
    }
}









