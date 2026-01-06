package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;
import java.beans.Transient;
import java.net.http.WebSocket;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @Test
    public void testCase01() throws InterruptedException {
        //Step 1: Open the Google Form Link
        driver.get("https://forms.gle/wjPkzeSEk1CM7KgGA");

        //Step 2: Fill the Name and why
        Wrappers.enterText(driver, By.xpath("//div[contains(@data-params, '342785155')]//input"), "Crio Learner");

        
        long epochTime = System.currentTimeMillis()/1000;
        String message = "I want to be the best QA Engineer! "+ epochTime;
        Wrappers.enterText(driver, By.xpath("//div[contains(@data-params, '148901048')]//textarea"), message);
        System.out.println("Message entered: " + message); //SOPL 1
        
        //Step 3: Select Experience and Tools
        Wrappers.clickElement(driver, By.xpath("(//div[contains(@data-params, '659263373')]//div[@role='radio'])[1]"));

        Wrappers.clickElement(driver, By.xpath("(//div[contains(@data-params, '332166784')]//div[@role='checkbox'])[1]"));
        Wrappers.clickElement(driver, By.xpath("(//div[contains(@data-params, '332166784')]//div[@role='checkbox'])[2]"));
        Wrappers.clickElement(driver, By.xpath("(//div[contains(@data-params, '332166784')]//div[@role='checkbox'])[4]"));

        // Step 4: Handle Dropdown and Date/Time
        Wrappers.clickElement(driver, By.xpath("//div[contains(@data-params, '1460285204')]//div[@role='listbox']"));
        Wrappers.selectDropDownOption(driver, "Mr");

        
        LocalDate sevenDays = LocalDate.now().minusDays(7);
        String typeDate = sevenDays.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        Wrappers.enterText(driver, By.xpath("//div[contains(@data-params, '1595031146')]//input"), typeDate);
        System.out.println("Date entered: " + typeDate); //SOPL 2


        Wrappers.enterText(driver, By.xpath("//input[@aria-label='Hour']"), "07");
        Wrappers.enterText(driver, By.xpath("//input[@aria-label='Minute']"), "30");

        // Step 5: Submit Form and capture success message
        Wrappers.clickElement(driver, By.xpath("//span[contains(text(),'Submit')]"));

        String successMsg = Wrappers.getElementText(driver, By.xpath("//div[@role='heading']/following-sibling::div[1]"));
        System.out.println("Confirmation Message: " + successMsg); //SOPL 3
    } 

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}