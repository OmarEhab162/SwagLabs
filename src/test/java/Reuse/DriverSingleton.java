package Reuse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSingleton {
    private static DriverSingleton driverSingleton = null;
    private static WebDriver driver;
    private DriverSingleton(){
        setDriver();
    }
    public static DriverSingleton getDriverSingleton(){
        if(driverSingleton == null)
        {
            driverSingleton = new DriverSingleton();
        }
        return driverSingleton;
    }
    public static void setDriverSingleton()
    {
        driverSingleton = null;
    }
    private void setDriver()
    {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }
    public WebDriver getDriver(){
        return driver;
    }
}
