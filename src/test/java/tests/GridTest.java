package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;

import org.testng.Assert;
import org.testng.annotations.Test;

public class GridTest extends BaseTest {

    // TEST SCENARIO 1 - SIMPLE FORM DEMO

    @Test(timeOut = 20000)
    public void simpleFormDemo() {

        driver.get("https://www.testmuai.com/selenium-playground/");

        driver.findElement(By.linkText("Simple Form Demo")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("simple-form-demo"),
                "URL does not contain simple-form-demo"
        );

        String message = "Welcome to TestMu AI";

        WebElement input = driver.findElement(By.id("user-message"));
        input.clear();
        input.sendKeys(message);

        driver.findElement(By.id("showInput")).click();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(5)
        );

        WebElement messageElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("message")
                )
        );

        String displayedMessage = messageElement.getText().trim();

        if (displayedMessage.isEmpty()) {
            displayedMessage =
                    messageElement.getAttribute("textContent").trim();
        }

        Assert.assertEquals(
                displayedMessage,
                message,
                "Displayed message does not match entered message"
        );
    }

    // TEST SCENARIO 2 - DRAG & DROP SLIDER

    @Test(timeOut = 20000)
    public void dragAndDropSlider() {

        driver.get("https://www.testmuai.com/selenium-playground/");

        driver.findElement(
                By.linkText("Drag & Drop Sliders")
        ).click();

        WebElement slider = driver.findElement(
                By.xpath("//input[@value='15']")
        );

        Actions actions = new Actions(driver);

        actions.click(slider).perform();

        int target = 95;

        while (Integer.parseInt(slider.getAttribute("value")) < target) {

            actions.sendKeys(Keys.ARROW_RIGHT).perform();
        }

        String actualValue = slider.getAttribute("value");

        Assert.assertEquals(
                actualValue,
                "95",
                "Slider value is not 95"
        );
    }

    // TEST SCENARIO 3 - INPUT FORM SUBMIT

    @Test(timeOut = 20000)
    public void inputFormSubmit() {

        driver.get("https://www.testmuai.com/selenium-playground/");

        driver.findElement(
                By.linkText("Input Form Submit")
        ).click();

        // Submit empty form
        driver.findElement(
                By.xpath("//button[normalize-space()='Submit']")
        ).click();

        // Validate browser validation message
        WebElement nameField = driver.findElement(By.name("name"));

        String validationMessage =
                nameField.getDomProperty("validationMessage");

        Assert.assertFalse(
                validationMessage.isEmpty(),
                "Expected validation message was not generated"
        );

        // Fill form details
        nameField.sendKeys("User");

        driver.findElement(By.id("inputEmail4"))
                .sendKeys("user@example.com");

        driver.findElement(By.id("inputPassword4"))
                .sendKeys("Selenium Test");

        driver.findElement(By.id("company"))
                .sendKeys("Company");

        driver.findElement(By.id("websitename"))
                .sendKeys("Website");

        WebElement country = driver.findElement(By.name("country"));

        Select select = new Select(country);
        select.selectByVisibleText("United States");

        driver.findElement(By.id("inputCity"))
                .sendKeys("Vijayawada");

        driver.findElement(By.id("inputAddress1"))
                .sendKeys("street 1");

        driver.findElement(By.id("inputAddress2"))
                .sendKeys("street 2");

        driver.findElement(By.id("inputState"))
                .sendKeys("state");

        driver.findElement(By.id("inputZip"))
                .sendKeys("520600");

        // Submit completed form
        WebElement submitButton = driver.findElement(
                By.xpath("//button[normalize-space()='Submit']")
        );

        submitButton.click();

        // Wait for success message
        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        WebElement successMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                "//*[contains(normalize-space(), " +
                                "'Thanks for contacting us, we will get back to you shortly.')]"
                        )
                )
        );

        Assert.assertTrue(
                successMessage.isDisplayed(),
                "Success message was not displayed"
        );
    }
}
