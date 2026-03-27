package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
public class StudentPage {
    WebDriver driver;
    WebDriverWait wait;

    public StudentPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By email = By.id("userEmail");
    By mobile = By.id("userNumber");
    By upload = By.id("uploadPicture");
    By submit = By.id("submit");
    By genderMale = By.xpath("//label[text()='Male']");
    By genderFemale = By.xpath("//label[text()='Female']");
    By genderOther = By.xpath("//label[text()='Other']");
    By address = By.id("currentAddress");
    By state = By.id("react-select-3-input");
    By city = By.id("react-select-4-input");

    public void enterFirstName(String name){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        element.sendKeys(name);
    }

    public void enterLastName(String name){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(lastName));
        element.sendKeys(name);
    }

    public void enterEmail(String mail){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
        element.sendKeys(mail);
    }

    public void selectGender(String gender){

        if(gender.equalsIgnoreCase("Male")){
            driver.findElement(genderMale).click();
        }
        else if(gender.equalsIgnoreCase("Female")){
            driver.findElement(genderFemale).click();
        }
        else{
            driver.findElement(genderOther).click();
        }
    }

    public void enterMobile(String num){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(mobile));
        element.sendKeys(num);
    }

    public void enterDOB(String dob) {
        WebElement dobField = driver.findElement(By.id("dateOfBirthInput"));
        dobField.clear();                  // clear existing date
        dobField.sendKeys(dob);            // type DOB from Excel
        dobField.sendKeys(Keys.ENTER);     // press enter
    }

    public void uploadPhoto(String path){
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(upload));
        element.sendKeys(path);
    }

    public void selectHobbies(String hobbies){
        String[] hobbyList = hobbies.split(",");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for(String hobby : hobbyList){
            By hobbyLocator = By.xpath("//label[text()='"+hobby.trim()+"']");
            js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(hobbyLocator));
            js.executeScript("arguments[0].click();", driver.findElement(hobbyLocator));
        }
    }

    public void enterAddress(String addr){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(address));
        element.sendKeys(addr);
    }

    public void selectStateCity(String st, String ct){
        WebElement stateElement = wait.until(ExpectedConditions.visibilityOfElementLocated(state));
        stateElement.sendKeys(st);
        stateElement.sendKeys(Keys.ENTER);

        WebElement cityElement = wait.until(ExpectedConditions.visibilityOfElementLocated(city));
        cityElement.sendKeys(ct);
        cityElement.sendKeys(Keys.ENTER);
    }

    public void submitForm(){
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(submit));

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(submit));
        js.executeScript("arguments[0].click();", button);
    }

}