package demoqa.elements;

import demoqa.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static io.qameta.allure.Allure.step;

public class TextBoxTest  extends BaseTest {

    @Test
    public void textBoxTest() {
        driver.get("https://demoqa.com/text-box");
        String randomName = dataService.generateRandomFirstName();
        String randomEmail = dataService.generateRandomEmail();
        String randomCurrentAddress = "Moskvskaya";
        String randomPermanentAddress = "Moskvskaya312";


        textBoxPage.inputUserName(randomName)
                .inputUserEmail(randomEmail)
                .inputCurrentAddress(randomCurrentAddress)
                .inputPermanentAddress(randomPermanentAddress)
                .clickSubmit();
        // hard assert -> если значения не совпадают , то программа дальше не идет
//        step("Проверка имени", () -> {
//                    Assert.assertEquals(textBoxPage.equalsElement(textBoxPage.resultName), randomName);
//                }
//        );
//        step("Проверка email", () -> {
//                    Assert.assertEquals(textBoxPage.equalsElement(textBoxPage.resultEmail), randomEmail);
//                }
//        );
//        step("Проверка адрес", () -> {
//                    Assert.assertEquals(textBoxPage.equalsElement(textBoxPage.resultName), randomName);
//                }
//        );
//        step("Проверка адрес", () -> {
//                    Assert.assertEquals(textBoxPage.equalsElement(textBoxPage.resultCurrentAddress), randomCurrentAddress);
//                }
//        );
        // soft assert - не прирывает выполнения теста поле первого fail
        SoftAssert softAssert = new SoftAssert();
        step("Проверка имени", () -> {
                    softAssert.assertEquals(textBoxPage.equalsElement(textBoxPage.resultName), randomName);
                }
        );
        step("Проверка email", () -> {
                    softAssert.assertEquals(textBoxPage.equalsElement(textBoxPage.resultEmail), randomEmail);
                }
        );
        step("Проверка адреса", () -> {
                    softAssert.assertEquals(textBoxPage.equalsElement(textBoxPage.resultName), randomName);
                }
        );
        step("Проверка адреса", () -> {
                    softAssert.assertEquals(textBoxPage.equalsElement(textBoxPage.resultCurrentAddress), randomCurrentAddress);
                }
        );
        // выводит все накопленные ошибки и
        softAssert.assertAll(); // обязательно вызывать ассерт ол иначе все зеленные будут

    }
}

