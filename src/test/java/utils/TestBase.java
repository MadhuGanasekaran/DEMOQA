package utils;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import java.io.FileInputStream;
import java.util.Properties;

public class TestBase {

    protected WebDriver driver;
    protected Properties prop = new Properties();

    @BeforeMethod
    public void setUp() throws Exception {
        prop.load(new FileInputStream("src/test/resources/config.properties"));
        boolean headless = Boolean.parseBoolean(prop.getProperty("headless"));
        DriverFactory.initDriver(headless);
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        driver.get(prop.getProperty("base.url"));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
