package demoqa;

import com.demoqa.data.MockDataService;
import com.demoqa.drivers.DriverManager;
import com.demoqa.helper.BrowserManager;
import com.demoqa.helper.WebElementActions;
import com.demoqa.pages.alertsWindows.BrowserWindows;
import com.demoqa.pages.elements.*;
import com.demoqa.pages.practice_form.PracticeForm;
import com.demoqa.pages.widgest.SelectMenuPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

public class BaseTest {
    protected WebDriver driver;
    protected BrowserManager browserManager;
    protected WebElementActions actions;
    protected MockDataService dataService;
    protected SoftAssert softAssert;


    public TextBoxPage textBoxPage;
    public CheckBoxPage checkBoxPage;
    public BrowserWindows browserWindows;
    public BrowserManager.WindowManager windowManager;
    public LoginPage loginPage;
    public BrowserManager.IframeManager iframeManager;
    public SelectMenuPage selectMenuPage;
    public Buttons buttons;
    public PracticeForm practiceForm;
    public WebElementActions elementActions;


    @BeforeMethod
    public void setUp() {
        // теперь драйвер берём из DriverManager
        driver = DriverManager.getDriver();

        browserManager = new BrowserManager(driver);
        actions = new WebElementActions();
        dataService = new MockDataService();

        textBoxPage = new TextBoxPage();
        checkBoxPage = new CheckBoxPage();
        browserWindows = new BrowserWindows();
        windowManager = new BrowserManager.WindowManager(driver);
        loginPage = new LoginPage();
        iframeManager = new BrowserManager.IframeManager(driver);
        selectMenuPage = new SelectMenuPage();
        buttons = new Buttons();
        practiceForm = new PracticeForm();
        elementActions = new WebElementActions();
        softAssert = new SoftAssert();

    }
    public <T> T open(Class<T> clazz) {
        // 1. Открываем страницу логина
        driver.get("https://automationexercise.com/");
        // 2. Логинимся (пример — зависит от вашей реализации LoginPage)
        // 4. Открываем целевую страницу
        return PageFactory.initElements(driver, clazz);
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.closeDriver();
    }
    public void afterSuite() {
        System.out.println("ALL TESTS FINISHED!"); // Это сообщение появится в консоли только после завершения всех тестов
    }

   /* protected WebDriver driver;
    protected BrowserManager browserManager;
    protected WebElementActions actions;
    protected MocDataService dataService;

    public TextBoxPage textBoxPage;
    public CheckBoxPage checkBoxPage;
    public BrowserWindows browserWindows;
    public BrowserManager.WindowManager windowManager;
    public LoginPage loginPage;
    public BrowserManager.IframeManager iframeManager;
    public SelectMenuPage selectMenuPage;
    public Buttons buttons;
    public PracticeForm practiceForm;
    public WebElementActions elementActions;

    @BeforeMethod
    public void setUp() {
        // создаём драйвер для каждого теста
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();


        // инициализация хелперов и страниц
        browserManager = new BrowserManager(driver);
        actions = new WebElementActions();
        dataService = new MocDataService();

        textBoxPage = new TextBoxPage();
        checkBoxPage = new CheckBoxPage();
        browserWindows = new BrowserWindows();
        windowManager = new BrowserManager.WindowManager(driver);
        loginPage = new LoginPage();
        iframeManager = new BrowserManager.IframeManager(driver);
        selectMenuPage = new SelectMenuPage();
        buttons = new Buttons();
        practiceForm = new PracticeForm();
        elementActions = new WebElementActions();
    }

    @AfterMethod
    public void tearDown() {
        if(driver != null) {
            driver.quit(); // закрываем драйвер после каждого теста
        }
    }*/
}
