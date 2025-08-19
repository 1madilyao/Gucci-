package com.demoqa.pages.widgest;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SelectMenuPage extends BasePage {
    @FindBy(id="oldSelectMenu")
    public  WebElement selectMenu;

    @FindBy(id="react-select-2-input")
    public WebElement selectValueMenu;
//xpath = "//div/input[@id='react-select-2-input']/parent::div/parent::div/parent::div/child::div[1]"
    @FindBy(id = "react-select-3-option-0-3")
    public WebElement SelectResultValueMenu;
    //react-select-2-option-1-1

    @FindBy(id="react-select-3-input")
    public WebElement selectOneMenu;
//react-select-3-option-0-3
    @FindBy(id = "react-select-3-option-0-3")
    public WebElement selectResultOneMenu;

    public void selectValueByText(String text){
        actions.type(selectValueMenu,text);
        selectOneMenu.sendKeys(Keys.ENTER);
    }
   public void selectOneByText(String text){
       actions.type(selectOneMenu,text);
       selectOneMenu.sendKeys(Keys.ENTER);
   }


}
