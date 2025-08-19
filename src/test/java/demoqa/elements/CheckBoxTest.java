package demoqa.elements;

import com.demoqa.drivers.DriverManager;
import com.demoqa.helper.WebElementActions;
import demoqa.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckBoxTest extends BaseTest {
   @Test
    public void checkBoxTest() throws InterruptedException {
        DriverManager.getDriver().get("https://demoqa.com/checkbox");
        actions.scrollToElement(checkBoxPage.checkBoxTreeWrapper);
        actions.click(checkBoxPage.homeToggle)
                .click(checkBoxPage.desktopToggle)
                .click(checkBoxPage.documentsToggle)
                .click(checkBoxPage.workspaceToggle)
                .click(checkBoxPage.officeToggle)
                .click(checkBoxPage.downloadsToggle);
        actions.click(checkBoxPage.notes)
                .click(checkBoxPage.commands)
                .click(checkBoxPage.react)
                .click(checkBoxPage.veu)
                .click(checkBoxPage.public_)
                .click(checkBoxPage.private_)
                .click(checkBoxPage.classified)
                .click(checkBoxPage.general)
                .click(checkBoxPage.wordFile)
                .click(checkBoxPage.excelFile);

        Thread.sleep(10000);

        String actualText = "desktop";


        Assert.assertEquals(checkBoxPage.textSuccess.getText(),actualText);

        //System.out.println(checkBoxPage.resulText.getText());

    }
}
