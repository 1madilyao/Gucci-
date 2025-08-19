package com.demoqa.pages.elements;
import com.demoqa.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class TextBoxPage extends BasePage {
    @FindBy(id = "userName")
    public WebElement userName;
    @FindBy(id = "userEmail")
    public WebElement userEmail;
    @FindBy(id = "currentAddress")
    public WebElement currentAddress;
    @FindBy(id = "permanentAddress")
    public WebElement permanentAddress;
    @FindBy(id = "submit")
    public WebElement submit;

    @FindBy(id = "name")
    public WebElement resultName;
    @FindBy(id = "email")
    public WebElement resultEmail;
    @FindBy(css = "p#currentAddress")
    public WebElement resultCurrentAddress;
    @FindBy(css = "p#permanentAddress")
    public WebElement resultPermanentAddress;
    @FindBy(xpath = "//p[@id='name']/text()[2]")
    public WebElement randomAt;

    @Step("Input userName{0}")
    public TextBoxPage inputUserName(String name) {
        actions.type(userName, name);
        return this;
    }

    @Step("Input email{0}")
    public TextBoxPage inputUserEmail(String email) {
        actions.type(userEmail, email);
        return this;
    }
    @Step("Input address{0}")
    public TextBoxPage inputCurrentAddress(String adress) {
        actions.type(currentAddress, adress);
        return this;
    }
    @Step("Input permanent address{0}")
    public TextBoxPage inputPermanentAddress(String adress) {
        actions.type(permanentAddress, adress);
        return this;
    }
    @Step("Input click submit button{0}")
    public TextBoxPage clickSubmit() {
        actions.clickScroll(submit);
        return this;
    }
    @Step("Input equals element{0}")
    public String equalsElement(WebElement element) {
        String text = element.getText();
        String[] words = text.split(":");
        return words[1];
    }
}
