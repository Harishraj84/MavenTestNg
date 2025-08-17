package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class CrossBrowserTesting {
    public WebDriver driver;
    private String userName = "Harish";
    private String accessKey = "";
    private String hub = "@hub.lambdatest.com/wd/hub";
    DesiredCapabilities caps = new DesiredCapabilities();

    @Parameters(value = {"Browser", "Version", "Platform"})
    @BeforeMethod
    public void setUp(String browser,String version,String platform) {
        caps.setCapability("build", "2.1");
        caps.setCapability("name","Cross Browser Testing");
        caps.setCapability("browserName", browser);
        caps.setCapability("version", version);
        caps.setCapability("platform", platform);

        caps.setCapability("network", true);
        caps.setCapability("console", true);
        caps.setCapability("visual", true);

        try {
            driver = new RemoteWebDriver(new URL("https://" +    // RemoteWebDriver(URL remoteAddress,Capabilities capabilities)
                    userName + ":" + accessKey + hub), caps);
        } catch (MalformedURLException e){
            e.printStackTrace();
        }
        driver.get("https://www.lambdatest.com/selenium-playground/");

    }

    @Test
    public void testNew() {
        System.out.println("Executed");
    }
}
