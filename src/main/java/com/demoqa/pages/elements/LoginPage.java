package com.demoqa.pages.elements;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    @FindBy(xpath = "//input[@name='username']")
    public WebElement userNameInput;

    @FindBy(xpath = "//input[@name='password']")
    public WebElement userPasswordInput;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement submitButton;

    @FindBy(xpath = "//p[text()='Username : Admin']")
    public WebElement correctLogin;

    @FindBy(xpath = "//p[text()='Password : admin123']")
    public WebElement correctPassword;

  @FindBy(xpath = "//div[@role='alert']")
    public WebElement InvalidCredentialMessage;

  public LoginPage clickElement (WebElement element){
      actions.click(element);
      return this;
  }
  public LoginPage inputText(WebElement element, String text){
      actions.type(element,text);
      return this;
  }
}
