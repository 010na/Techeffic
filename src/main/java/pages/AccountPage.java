package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {
    WebDriver driver;

    By logoutBtn = By.xpath("//a[contains(text(),'Logout')]");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    public void logout() {
        driver.findElement(logoutBtn).click();
    }
}

