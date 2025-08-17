package Tests;

//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class FirstClassWithPriority {

//    WebDriver driver;

    @BeforeMethod
    public void setUp() {
//        WebDriverManager.chromedriver().setup();
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.lambdatest.com/selenium-playground/");
    }

    @AfterMethod
    public void tearDown() {
//        driver.quit();
    }

    @Test(priority = 1)
    public void testTableSortAndSearch() {
//        driver.findElement(By.linkText("Table Sort & Search")).click();
//        driver.findElement(By.xpath("//div[@id='example_filter']//input")).sendKeys("Rombos");
    System.out.println("Hi");
    }

    @Test(priority = 2)
    public void testBootStrapDatePicker() {
//        driver.findElement(By.linkText("Bootstrap Date Picker")).click();
//        driver.findElement(By.id("birthday")).sendKeys("06/07/2002");
        System.out.println("It is from second");
    }
}
