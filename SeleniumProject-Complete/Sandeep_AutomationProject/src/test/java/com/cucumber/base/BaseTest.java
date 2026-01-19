package com.cucumber.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    private static WebDriver driver;
    private static Properties prop;

    // Load config.properties
    static {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties");
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties");
        }
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            initialiseBrowser();
        }
        return driver;
    }

    public static void initialiseBrowser() {
        String browser = prop.getProperty("browser-name");
        if (browser == null || browser.isEmpty()) {
            throw new RuntimeException("browser-name not defined in config.properties");
        }

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();

                // ChromeOptions for incognito
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--incognito");         // Incognito mode
                options.addArguments("--start-maximized");   // Maximize window

                driver = new ChromeDriver(options);
                break;

            default:
                throw new RuntimeException("Unsupported browser: " + browser);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}