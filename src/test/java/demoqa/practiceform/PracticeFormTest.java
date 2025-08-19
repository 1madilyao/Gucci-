package demoqa.practiceform;

import demoqa.BaseTest;
import io.qameta.allure.Issue;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import jdk.jfr.Description;
import org.testng.annotations.Test;

public class PracticeFormTest extends BaseTest {
    @Test
    @Description("select")
    @Owner("Madina")
    @Issue("jira")
    @Link("www.google.com")
    public void dateOfBirthTest() throws InterruptedException {
        browserManager.open("https://demoqa.com/automation-practice-form");
        elementActions.scrollToElement(practiceForm.practiceFormWrapper);

        practiceForm.fillFirstName()
                .fillLastName()
                .fillEmail()
                .randomElementSelection(practiceForm.gender)
                .fillNumber()
                .selectDateMonthYear("30 November 1995")   // ✅ теперь выбирается и год
                .subjectsInput(practiceForm.subjectInput, "Math", "Arts", "Commerce")
                .randomElementSelection(practiceForm.hobbies)
                .uploadFile("/Users/1madilyao/Desktop/image.jpg")
                .fillCurrentAddress()
                .chooseRandomState()   // ✅ исправлено
                .chooseRandomCity();   // ✅ исправлено

        elementActions.jsClick(practiceForm.submit);

        Thread.sleep(5000); // позже заменим на WebDriverWait
    }
}
