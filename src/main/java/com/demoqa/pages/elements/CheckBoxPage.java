package com.demoqa.pages.elements;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckBoxPage extends BasePage {
    @FindBy(css = "div.check-box-tree-wrapper")
    public WebElement checkBoxTreeWrapper;
    @FindBy(xpath = "//span[text()='Home']/../preceding-sibling::button")
    public WebElement homeToggle;
    @FindBy(xpath = "//span[text()='Desktop']/../preceding-sibling::button")
    public WebElement desktopToggle;
    @FindBy(xpath = "//span[text()='Documents']/../preceding-sibling::button")
    public WebElement documentsToggle;
    @FindBy(xpath = "//span[text()='WorkSpace']/../preceding-sibling::button")
    public WebElement workspaceToggle;
    @FindBy(xpath = "//span[text()='Office']/../preceding-sibling::button")
    public WebElement officeToggle;
    @FindBy(xpath = "//span[text()='Downloads']/../preceding-sibling::button")
    public WebElement downloadsToggle;
    @FindBy(xpath = "//label[@for = 'tree-node-notes']")
    public WebElement notes;
    @FindBy(xpath = "//label[@for = 'tree-node-commands']")
    public WebElement commands;
    @FindBy(xpath = "//label[@for = 'tree-node-react']")
    public WebElement react;
    @FindBy(xpath = "//label[@for = 'tree-node-angular']")
    public WebElement angular;
    @FindBy(xpath = "//label[@for = 'tree-node-veu']")
    public WebElement veu;
    @FindBy(xpath = "//label[@for = 'tree-node-public']")
    public WebElement public_;
    @FindBy(xpath = "//label[@for = 'tree-node-private']")
    public WebElement private_;
    @FindBy(xpath = "//label[@for = 'tree-node-classified']")
    public WebElement classified;
    @FindBy(xpath = "//label[@for = 'tree-node-general']")
    public WebElement general;
    @FindBy(xpath = "//label[@for = 'tree-node-wordFile']")
    public WebElement wordFile;
    @FindBy(xpath = "//label[@for = 'tree-node-excelFile']")
    public WebElement excelFile;
    @FindBy(xpath = "(//span[@class = 'text-success'])[1]")
    public WebElement textSuccess;
    @FindBy(xpath = "div[id = 'result']")
    public WebElement resulText;

    public String equalsElement(WebElement element) {
        String text = element.getText();
        String[] words = text.split(":");
        return words[1];
    }

}
