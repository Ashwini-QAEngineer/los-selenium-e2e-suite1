package com.ashwini.los.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoanPage {
    private final WebDriver driver;
    @FindBy(id="amount")      private WebElement amountInput;
    @FindBy(id="downPayment") private WebElement downPaymentInput;
    @FindBy(css="input[type='submit']") private WebElement applyBtn;
    @FindBy(id="loanStatus")  private WebElement loanStatus;

    public LoanPage(WebDriver d) { this.driver=d; PageFactory.initElements(d,this); }

    public void navigate() { driver.get("https://parabank.parasoft.com/parabank/requestloan.htm"); }

    public void applyForLoan(String amount, String down) {
        amountInput.sendKeys(amount);
        downPaymentInput.sendKeys(down);
        applyBtn.click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOf(loanStatus));
    }

    public String getLoanStatus() { return loanStatus.getText(); }
}
