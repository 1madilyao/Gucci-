package com.demoqa.drivers;

import com.demoqa.config.FileReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {
//Taf - test automation framework
private static WebDriver driver;

    private DriverManager() {
        // закрываем возможность создавать объект
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    private static WebDriver createDriver() {
        String browser = FileReader.getValue("browser").toLowerCase();

        switch (browser) {
            case "chrome":
                return ChromeWebDriver.loadChromeDriver();
            case "firefox":
                return FireFoxWebDriver.loadFireFoxDriver();
            default:
                throw new IllegalArgumentException("❌ Browser not supported: " + browser);
        }
    }

    public static void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

   /* private DriverManager() {

    }

    public static WebDriver driver;

    public static WebDriver getDriver() {
        if(driver == null) {
            switch (FileReader.getValue("browser").toLowerCase()) {
                case "chrome" :
                    driver = ChromeWebDriver.loadChromeDriver();
                    break;
                case "firefox":
                    driver = FireFoxWebDriver.loadFireFoxDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Вы передали неправильный вид браузера");
            }
        }
        return driver;
    }

    public static void closeDriver(){
        try {
            if(driver != null) {
                driver.close();
                driver.quit();
                driver = null;
            }
        } catch (Exception e) {
            System.out.println("Error while closing driver");
        }
    }*/
}