package com.ashwini.los.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private final WebDriver driver;
    @FindBy(name="username") private WebElement username;
    @FindBy(name="password") private WebElement password;
    @FindBy(css="input[type='submit']") private WebElement loginBtn;

    public LoginPage(WebDriver d) { this.driver=d; PageFactory.initElements(d,this); }
    public void navigate() { driver.get("https://parabank.parasoft.com/parabank/index.htm"); }
    public void login(String u, String p) {
        username.sendKeys(u); password.sendKeys(p); loginBtn.click();
    }
}
