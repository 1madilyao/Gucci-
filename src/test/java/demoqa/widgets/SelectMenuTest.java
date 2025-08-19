package demoqa.widgets;

import com.demoqa.helper.BrowserManager;
import demoqa.BaseTest;
import org.testng.annotations.Test;

import java.util.List;

import static org.apache.commons.lang3.BooleanUtils.forEach;

public class SelectMenuTest extends BaseTest {
    @Test
    public void selectMenuTest() throws InterruptedException {
        browserManager.open("https://demoqa.com/select-menu");
        actions.selectByText(selectMenuPage.selectMenu, "Purple");
        Thread.sleep(3000);
        actions.selectByIndex(selectMenuPage.selectMenu, 2);
        Thread.sleep(3000);
        actions.selectByValue(selectMenuPage.selectMenu, "10");
        Thread.sleep(3000);
        actions.getAllDropdownValues(selectMenuPage.selectMenu).forEach(System.out::println);
    }
  @Test
    public void SelectOneAndValueTest() throws InterruptedException {
        browserManager.open("https://demoqa.com/select-menu");
     // selectMenuPage.selectValueByText("Group 2");
      //Thread.sleep(5000);
      // System.out.println("Select value: " +selectMenuPage.SelectResultValueMenu.getText());

        selectMenuPage.selectOneByText("Mrs");
        Thread.sleep(5000);
        System.out.println("Select one : " +selectMenuPage.selectResultOneMenu.getText());
    }
}
