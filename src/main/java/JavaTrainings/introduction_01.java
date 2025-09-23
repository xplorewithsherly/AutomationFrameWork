package JavaTrainings;

import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;

public class introduction_01 {
    WebDriver driver = new ChromeDriver();
    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\prana\\IdeaProjects\\AutomationFrameWork\\resources\\chromedriver.exe");
        // Launch Chrome browser

        // Open applicATION
        driver.get("https://www.selenium.dev/");
        //maximixe window
        driver.manage().window().maximize();

    }
    @Test
    public void test() throws InterruptedException, IOException {
        driver.findElement(By.xpath("//button[@class='DocSearch DocSearch-Button']")).sendKeys("Selenium IDE" + Keys.ENTER);
        Thread.sleep(10000);
        //driver.findElement(By.xpath("//input[@class='DocSearch-Input']")).click();


                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='DocSearch-Input']")));
        element.click();

        driver.findElement(By.xpath("//input[@class='DocSearch-Input']")).sendKeys(Keys.ENTER);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        //Screenshot
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\Users\\prana\\IdeaProjects\\AutomationFrameWork\\screenshots\\Screenshot2.png");
        FileUtils.copyFile(src,dest);

        String text = driver.findElement(By.xpath("//div[@class='lead']")).getText();
        System.out.println(text);
    }
    @AfterClass
    public void exit(){
        driver.quit();
    }
    }