import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class OrangeHRMLoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }

    // TC01 - Valid Login
    @Test
    public void validLoginTest() {
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        username.sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        wait.until(ExpectedConditions.titleContains("OrangeHRM"));
        Assert.assertTrue(driver.getTitle().contains("OrangeHRM"), "Dashboard page title mismatch");
    }

    // TC02 - Invalid Username
    @Test
    public void invalidUsernameTest() {
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        username.sendKeys("InvalidUser");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(@class,'oxd-text')]")));
        Assert.assertTrue(error.getText().contains("Invalid"), "Error message not displayed for invalid username");
    }

    // TC03 - Invalid Password
    @Test
    public void invalidPasswordTest() {
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        username.sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("WrongPass");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(@class,'oxd-text')]")));
        Assert.assertTrue(error.getText().contains("Invalid"), "Error message not displayed for invalid password");
    }

    // TC04 - Empty Username
    @Test
    public void emptyUsernameTest() {
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
        loginBtn.click();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.oxd-input-field-error-message")));
        Assert.assertTrue(error.getText().contains("Required"), "Error message not displayed for empty password");
    }

    // TC05 - Empty Password
    @Test
    public void emptyPasswordTest() {
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        username.sendKeys("Admin");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.oxd-input-field-error-message")));
        Assert.assertTrue(error.getText().contains("Required"), "Error message not displayed for empty password");
    }

}
