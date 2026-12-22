package tests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    @Parameters({"browser", "browserVersion", "platform"})
    public void setup(
            String browser,
            String browserVersion,
            String platform) throws MalformedURLException {

        String username = System.getenv("LT_USERNAME");
        String accessKey = System.getenv("LT_ACCESS_KEY");

        MutableCapabilities options;

        if (browser.equalsIgnoreCase("chrome")) {
            options = new ChromeOptions();

        } else if (browser.equalsIgnoreCase("MicrosoftEdge")) {
            options = new EdgeOptions();

        } else if (browser.equalsIgnoreCase("firefox")) {
            options = new FirefoxOptions();

        } else {
            options = new DesiredCapabilities();
        }

        options.setCapability("browserName", browser);
        options.setCapability("browserVersion", browserVersion);
        options.setCapability("platformName", platform);

        Map<String, Object> ltOptions = new HashMap<>();

        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("video", true);
        ltOptions.put("visual", true);
        ltOptions.put("network", true);
        ltOptions.put("console", true);

        options.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(
                new URL("https://hub.lambdatest.com/wd/hub"),
                options
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
