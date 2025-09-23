package JavaTrainings;

import com.aventstack.extentreports.model.Report;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class introduction_02 {
    WebDriver driver = new ChromeDriver();
    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\prana\\IdeaProjects\\AutomationFrameWork\\resources\\chromedriver.exe");

        // Launch Chrome browser

        // Open applicATION
        driver.get("https://www.amazon.in/");
        //maximixe window
        driver.manage().window().maximize();

    }
    @Test
    public void test() throws InterruptedException, IOException {

String LoginNum = "";

        driver.findElement(By.xpath("//span[text()='Hello, sign in']")).click();
        driver.findElement(By.id("ap_email_login")).sendKeys(LoginNum);
        driver.findElement(By.id("continue-announce")).click();
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("");



        driver.findElement(By.id("nav-link-accountList")).click();
        String T = driver.findElement(By.className("yohtmlc-shipment-status-primaryText")).getText();
        System.out.println(T);



    }
    @AfterClass
    public void exit(){
        driver.quit();
    }
    }