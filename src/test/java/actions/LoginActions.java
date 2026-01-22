package actions;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class LoginActions {
    private WebDriver driver;

    public LoginActions(WebDriver driver) {
        this.driver = driver;
    }

    // Создала класс для методов логирования, чтобы избавиться от повторяющихся действий в коде
    public void login(String name, String psw){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.username().sendKeys(name);
        loginPage.password().sendKeys(psw);
        loginPage.loginButton().click();

    }
}
