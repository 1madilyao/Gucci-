package com.demoqa.drivers;

import com.demoqa.config.FileReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FireFoxWebDriver {
    public static WebDriver loadFireFoxDriver(){
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--disable-extensions");
        options.addArguments("--window-size=1920,1080");

        if (Boolean.parseBoolean(FileReader.getValue("headless"))) {
            options.addArguments("--headless");
        }

        WebDriver driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
        return driver;
    }
    /*
    public static WebDriver loadFireFoxDriver(){
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options =new FirefoxOptions();
        options.addArguments("--disable-extensions");
        options.addArguments("--no-sendbox");
        options.addArguments("--window-size=1920,1080");

        WebDriver driver =new FirefoxDriver(options);
        driver.manage().window().maximize();
        return driver;
    }*/
}
