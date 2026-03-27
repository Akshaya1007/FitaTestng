package tests;

import org.openqa.selenium.WebDriver;
import pages.StudentPage;
import utilities.DriverManager;
import utilities.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class StudentTest {

    WebDriver driver;
    StudentPage page;

    @BeforeClass
    public void setup(){
        driver = DriverManager.getDriver();
        driver.get("https://demoqa.com/automation-practice-form");
        page = new StudentPage(driver);
    }

    @Test
    public void completeFormTest() throws InterruptedException {

        page.enterFirstName(ExcelReader.getData(1,0));
        Thread.sleep(1000);

        page.enterLastName(ExcelReader.getData(1,1));
        Thread.sleep(1000);

        page.enterEmail(ExcelReader.getData(1,2));
        Thread.sleep(1000);

        page.selectGender(ExcelReader.getData(1,5));
        Thread.sleep(1000);

        page.enterMobile(ExcelReader.getData(1,3));
        Thread.sleep(1000);

        page.enterDOB(ExcelReader.getData(1,4));
        Thread.sleep(1000);

        driver.findElement(By.id("subjectsInput")).sendKeys("Maths");
        Thread.sleep(1000);

        driver.findElement(By.id("subjectsInput")).sendKeys(Keys.ENTER);
        Thread.sleep(1000);

        page.selectHobbies(ExcelReader.getData(1,6));
        Thread.sleep(1000);

        page.uploadPhoto(System.getProperty("user.dir") + "/testdata/photo.jpg");
        Thread.sleep(1000);

        page.enterAddress(ExcelReader.getData(1,7));
        Thread.sleep(1000);

        page.selectStateCity(
                ExcelReader.getData(1,8),
                ExcelReader.getData(1,9)
        );
        Thread.sleep(1000);

        page.submitForm();
        Thread.sleep(2000);

        String text = driver.getPageSource();
        Assert.assertTrue(text.contains("Thanks for submitting the form"), "Form not submitted");
    }
    @AfterClass
    public void tearDown(){
        DriverManager.quitDriver();
    }
}
