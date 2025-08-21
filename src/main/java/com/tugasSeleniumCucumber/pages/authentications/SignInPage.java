package com.tugasSeleniumCucumber.pages.authentications;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignInPage {
    private String baseURL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private WebDriver driver;

    @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement usernameElement;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passwordElement;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement buttonSignInElement;

    public SignInPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openPage() {
        driver.get(baseURL);
    }

    public void fillUsername(String username) {
        usernameElement.sendKeys(username);
    }

    public void fillPassword(String password) {
        passwordElement.sendKeys(password);
    }

    public void clickLoginButton() {
        buttonSignInElement.click();
    }

    public void loginActivity(String username, String password) {
        fillUsername(username);
        fillPassword(password);
        clickLoginButton();
    }
}