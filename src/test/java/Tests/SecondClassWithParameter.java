package Tests;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SecondClassWithParameter {

    @Parameters({"nameC"})
    @Test(priority = 2)
    public void testSomething(String name) throws Exception {
//        driver.findElement(By.linkText("Bootstrap Date Picker")).click();
//        driver.findElement(By.id("birthday")).sendKeys("06/07/2002");
        System.out.println("It is from Another class");
        System.out.println(name);
        throw new Exception("Urike");
    }
}
