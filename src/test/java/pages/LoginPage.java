package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver; // добавила приватный драйвер для корректной работы методов поиска элементов

    // Сюда я вынесла селекторы для Логина
    protected By usernameBy = By.id("user-name");
    protected By passwordBy = By.id("password");
    protected By loginButtonBy = By.id("login-button");

    // Инициализирую класс, чтобы передавать драйвер, иначе ошибка driver = null
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }
    // Здесь я написала методы для поиска веб элементов
    public WebElement username() { return driver.findElement(usernameBy); }
    public WebElement password() { return driver.findElement(passwordBy);}
    public WebElement loginButton() { return driver.findElement(loginButtonBy);}

}
