package com.demoqa.pages.practice_form;

import com.demoqa.data.MockDataService;
import com.demoqa.drivers.DriverManager;
import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PracticeForm extends BasePage {
    private final MockDataService mockDataService = new MockDataService();

    @FindBy(className="practice-form-wrapper")
    public WebElement practiceFormWrapper;

    @FindBy(id="firstName")
    public WebElement firstName;

    @FindBy(id="lastName")
    public WebElement lastName;

    @FindBy(id = "userEmail")
    public WebElement userEmail;

    @FindBy(id="dateOfBirthInput")
    public WebElement dateOfBirthInput;

    @FindBy(xpath = "//div[@id='genterWrapper']/div/div/label")
    public List<WebElement> gender;

    @FindBy(id="userNumber")
    public WebElement userNumber;

    @FindBy(css = ".react-datepicker__month-select")
    public WebElement monthSelect;

    @FindBy(css = ".react-datepicker__year-select")
    public WebElement yearSelect;

    @FindBy(id="subjectsInput")
    public WebElement subjectInput;

    @FindBy(xpath = "//div[@id='hobbiesWrapper']/div/div/label")
    public List<WebElement> hobbies ;

    @FindBy(id="uploadPicture")
    public WebElement uploadPicture;

    @FindBy(id ="currentAddress")
    public WebElement currentAddress;

    @FindBy(id="state")
    public WebElement state;

    @FindBy(id="city")
    public WebElement city;

    // ✅ разные локаторы для state и city списков
    @FindBy(xpath = "//div[@id='stateCity-wrapper']//div[contains(@id,'react-select') and contains(@class,'option')]")
    public List<WebElement> stateList;

    @FindBy(xpath = "//div[@id='stateCity-wrapper']//div[contains(@id,'react-select') and contains(@class,'option')]")
    public List<WebElement> cityList;

    @FindBy(id="submit")
    public WebElement submit;


    // ====== методы ======

    public PracticeForm fillFirstName(){
        actions.type(firstName, mockDataService.generateRandomFirstName());
        return this;
    }

    public PracticeForm fillLastName(){
        actions.type(lastName,mockDataService.generateRandomLastName());
        return this;
    }

    public PracticeForm fillEmail(){
        actions.type(userEmail,mockDataService.generateRandomAddress());
        return this;
    }

    public PracticeForm fillNumber(){
        actions.type(userNumber,mockDataService.generateRandomMobileNumber());
        return this;
    }

    // ✅ теперь используем и month, и year
    public PracticeForm selectDateMonthYear(String dateMonthYear){
        String[] dateParts = dateMonthYear.split(" ");
        String day = dateParts[0];
        String month = dateParts[1];
        String year = dateParts[2];

        actions.click(dateOfBirthInput);
        actions.selectByText(monthSelect, month);
        actions.selectByText(yearSelect, year);

        WebElement dayElement = DriverManager.getDriver().findElement(
                By.xpath("//div[contains(@class, 'react-datepicker__day') " +
                        "and not(contains(@class, 'react-datepicker__day--outside-month')) " +
                        "and text()='" + day + "']")
        );
        actions.click(dayElement);
        return this;
    }

    public PracticeForm subjectsInput(WebElement element, String... subjects){
        actions.jsClick(element);
        for (String s : subjects){
            element.clear();
            actions.type(element, s);
            element.sendKeys(Keys.ENTER);
        }
        return this;
    }

    public PracticeForm uploadFile(String url){
        uploadPicture.sendKeys(url);
        return this;
    }

    public PracticeForm fillCurrentAddress(){
        actions.type(currentAddress,mockDataService.generateRandomEmail());
        return this;
    }

    // ✅ выбор случайного элемента из списка (например, gender, hobbies)
    public PracticeForm randomElementSelection(List<WebElement> elements){
        Random random = new Random();
        List<WebElement> list = new ArrayList<>(elements);
        actions.click(list.get(random.nextInt(list.size())));
        return this;
    }

    // ✅ выбор случайного state или city (отдельно!)
    public PracticeForm chooseRandomState(){
        actions.scrollToElement(state);
        actions.click(state);
        Random random = new Random();
        actions.click(stateList.get(random.nextInt(stateList.size())));
        return this;
    }

    public PracticeForm chooseRandomCity(){
        actions.scrollToElement(city);
        actions.click(city);
        Random random = new Random();
        actions.click(cityList.get(random.nextInt(cityList.size())));
        return this;
    }
}
