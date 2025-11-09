package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeFormPage {
	WebDriver driver;
	 WebDriverWait wait;
	 
By firstName=By.id("firstName")	;
By lastName=By.id("lastName");
By email=By.id("userEmail");
By gender=By.xpath("//label[text()='Female']");
By mobile=By.id("userNumber");
By dob = By.id("dateOfBirthInput");
By subjects = By.id("subjectsInput");
By hobbies=By.xpath("//label[text()='Music']");	
By uploadPicture = By.id("uploadPicture");
By address = By.id("currentAddress");
By state = By.id("react-select-3-input");
By city = By.id("react-select-4-input");
By submitBtn = By.id("submit");
By successTitle = By.id("example-modal-sizes-title-lg"); // popup title after submission

public PracticeFormPage(WebDriver driver) {
    this.driver = driver;
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

public void fillForm() throws InterruptedException {
    driver.findElement(firstName).sendKeys("Sukanya");
    Thread.sleep(3000);
    driver.findElement(lastName).sendKeys("KG");
    Thread.sleep(3000);
    driver.findElement(email).sendKeys("sukanya@example.com");
    Thread.sleep(3000);
    driver.findElement(gender).click();
    Thread.sleep(3000);
    driver.findElement(mobile).sendKeys("9876543210");
    Thread.sleep(3000);
    // Subjects
    driver.findElement(subjects).sendKeys("Maths");
    Thread.sleep(3000);
    driver.findElement(subjects).sendKeys(Keys.ENTER);
    Thread.sleep(3000);

    // Hobbies
    driver.findElement(hobbies).click();
    Thread.sleep(3000);

    // Upload Picture (optional: use a file path that exists on your PC)
    driver.findElement(uploadPicture).sendKeys("C:\\Users\\Ramanathan EH\\Downloads");
    Thread.sleep(3000);

    driver.findElement(address).sendKeys("Palakkad, Kerala");
    Thread.sleep(3000);
 //   ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,400);");
    // Select State and City using sendKeys + ENTER
    WebElement stateInput = driver.findElement(state);
    Thread.sleep(3000);
    stateInput.sendKeys("NCR");
    Thread.sleep(3000);
    stateInput.sendKeys(Keys.ENTER);
    Thread.sleep(3000);

    WebElement cityInput = driver.findElement(city);Thread.sleep(3000);
    cityInput.sendKeys("Delhi");
    Thread.sleep(3000);
    cityInput.sendKeys(Keys.ENTER);
    Thread.sleep(3000);

    // Submit
    driver.findElement(submitBtn).click();

   Thread.sleep(3000);
}

public String getPopupTitle() {
    // Wait for popup to appear
    WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(successTitle));
    return title.getText();
}
}

