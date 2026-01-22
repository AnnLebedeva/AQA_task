package tests;

import actions.LoginActions;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.DriverManagerType;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.time.Duration;

public class LoginTests{

    @Test
    public void LoginWithCorrectCredentials(){

        // Использую библиотеку WebDriverManager,чтобы не скачивать chromedriver.exe
        DriverManagerType driverManagerType = DriverManagerType.CHROME;
        WebDriverManager.getInstance(driverManagerType).setup();
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        //работаю с экземпляром класса LoginActions и его методами
        LoginActions loginActions = new LoginActions(driver);
        loginActions.login("standard_user","secret_sauce" );

        driver.quit();

    }
    @Test
    public void LoginWithIncorrectPassword() {
        DriverManagerType driverManagerType = DriverManagerType.CHROME;
        WebDriverManager.getInstance(driverManagerType).setup();
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        LoginActions loginActions = new LoginActions(driver);
        loginActions.login("standard_user","wrongPassword" );

        WebElement errorMessage = driver.findElement(By.xpath("//h3"));
        System.out.println(errorMessage.getText());
        Assert.assertEquals(errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
        driver.quit();
    }

    @Test
    public void LoginLockedUser(){
        DriverManagerType driverManagerType = DriverManagerType.CHROME;
        WebDriverManager.getInstance(driverManagerType).setup();
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        LoginActions loginActions = new LoginActions(driver);
        loginActions.login("locked_out_user","secret_sauce" );

        WebElement errorMessage = driver.findElement(By.xpath("//h3"));
        System.out.println(errorMessage.getText());
        Assert.assertEquals(errorMessage.getText(), "Epic sadface: Sorry, this user has been locked out.");
        driver.quit();
    }

    @Test
    public void loginWithEmptyFields(){
        DriverManagerType driverManagerType = DriverManagerType.CHROME;
        WebDriverManager.getInstance(driverManagerType).setup();
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        LoginActions loginActions = new LoginActions(driver);
        loginActions.login("","" );

        WebElement errorMessage = driver.findElement(By.xpath("//h3"));
        System.out.println(errorMessage.getText());
        Assert.assertEquals(errorMessage.getText(), "Epic sadface: Username is required");
        driver.quit();
    }

    @Test
    public void loginPerformanceGlitchUser() {
        DriverManagerType driverManagerType = DriverManagerType.CHROME;
        WebDriverManager.getInstance(driverManagerType).setup();
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        LoginActions loginActions = new LoginActions(driver);
        loginActions.login("performance_glitch_user","secret_sauce" );

        WebElement appLogo = driver.findElement(By.className("app_logo"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.className("app_logo")));

        // Проверки на то, что страница открылась при успешном логине

        System.out.println(appLogo.getText());  // проверяю для себя, что записывается в переменную
        Assert.assertEquals(appLogo.getText(), "Swag Labs");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        System.out.println(driver.getCurrentUrl());  // проверяю для себя, какой адрес получаем

        driver.quit();
    }
}
