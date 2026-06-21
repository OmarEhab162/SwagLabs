package Reuse;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class BaseTest
{
    public ConfigManager configManager;
    public JsonFileManager jsonFileManagerValidLogin;
    public JsonFileManager jsonFileManagerInvalidLogin;
    public JsonFileManager jsonFileManagerCheckoutInformation;
    public ExcelFileManager excelFileManager;
    public CSVFileManager csvFileManager;
    private WebDriver driver;
    public SoftAssert softAssert;
    private Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {
        jsonFileManagerInvalidLogin = new JsonFileManager("src/main/resources/LoginData/InvalidCredential.json");
        log.debug("Json file manager initialization");
        //jsonFileManagerCheckoutInformation = new JsonFileManager("src/main/resources/InformationData/data.json");
        //log.debug("Json file manager initialization");
        configManager = new ConfigManager("src/main/resources/LoginData/Config.properties");
        log.debug("Configuration file manager initialization");
        excelFileManager = new ExcelFileManager("src/main/resources/data.xlsx","Sheet1");
        log.debug("Excel file manager initialization");
        csvFileManager = new CSVFileManager("src/main/resources/CSVData.csv");
        log.debug("CSV file manager initialization");
        driver = WebDriverFactory.getDriver(configManager.getValue("browser"));
        driver.get(configManager.getValue("url"));
        SwagLabsObjects.loginPage = new LoginPage(driver);
        softAssert = new SoftAssert();
    }
    @AfterMethod
    public void tearDown()
    {
        try {
            Allure.addAttachment("log file",new FileInputStream("logs/application.log"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        driver.quit();
        log.info("Driver Closed");
    }
    @AfterMethod
    public void checkFail(ITestResult result) throws IOException {
        if(result.getStatus() == ITestResult.FAILURE)
        {
            File scrShot = Screenshots.takesshots(driver, "Screenshots/" + result.getName() + ".png");
            Allure.addAttachment("Screenshots",new FileInputStream(scrShot));
        }
    }
}
