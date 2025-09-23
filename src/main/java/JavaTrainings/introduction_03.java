package JavaTrainings;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class introduction_03 {
    WebDriver driver = new ChromeDriver();
    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\prana\\IdeaProjects\\AutomationFrameWork\\resources\\chromedriver.exe");
        // Open applicATION
        driver.get("https://the-internet.herokuapp.com/");
        //maximixe window
        driver.manage().window().maximize();
    }
    @Test
    public void test() throws InterruptedException, IOException, AWTException {
        String folder = "C:\\Users\\prana\\IdeaProjects\\AutomationFrameWork\\screenshots";
        String excelFilePath = "C:\\Users\\prana\\OneDrive\\Desktop\\testData.xlsx";

        driver.findElement(By.xpath("//a[text()='Add/Remove Elements']")).click();
takeScreenshot(driver,folder,"introScnsht_01");
        driver.findElement(By.xpath("//button[@onclick='addElement()']")).click();
        takeScreenshot(driver,folder,"introScnsht_01");
        driver.findElement(By.xpath("//button[@onclick='deleteElement()']")).click();
        takeScreenshot(driver,folder,"introScnsht_01");
        driver.navigate().back();

        driver.findElement(By.xpath("//a[text()='Basic Auth']")).click();



    }
    public static void takeScreenshot(WebDriver driver, String folderPath, String baseName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Ensure folder exists
            File folder = new File(folderPath);
            if (!folder.exists()) {
                folder.mkdirs();
            }
            // Find next available filename
            int count = 1;
            File dest;
            do {
                dest = new File(folderPath + "\\" + baseName + count + ".png");
                count++;
            } while (dest.exists());

            FileUtils.copyFile(src, dest);
            System.out.println("Screenshot saved: " + dest.getAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void readColumnByHeader(String filePath, String sheetName, String headerName) throws Exception {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);

        // Find column index
        Row headerRow = sheet.getRow(0);
        int colIndex = -1;
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            if (headerRow.getCell(i).getStringCellValue().equalsIgnoreCase(headerName)) {
                colIndex = i;
                break;
            }
        }

        if (colIndex == -1) {
            System.out.println(headerName + " column not found!");
            workbook.close();
            return;
        }

        // Read data under that column
        for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
            Row row = sheet.getRow(i);
            if (row != null && row.getCell(colIndex) != null) {
                System.out.println(row.getCell(colIndex).toString());
            }
        }

        workbook.close();
        fis.close();
    }
    @AfterClass
    public void exit(){
        driver.quit();
    }
    }