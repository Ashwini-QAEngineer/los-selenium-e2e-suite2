package com.ashwini.los2.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class TransferPage {
    private final WebDriver driver;
    @FindBy(id="amount")        private WebElement amount;
    @FindBy(id="fromAccountId") private WebElement fromAccount;
    @FindBy(id="toAccountId")   private WebElement toAccount;
    @FindBy(css="input[type='submit']") private WebElement transferBtn;
    @FindBy(css="#showResult h2") private WebElement resultMsg;

    public TransferPage(WebDriver d) { this.driver=d; PageFactory.initElements(d,this); }

    public void navigate() { driver.get("https://parabank.parasoft.com/parabank/transfer.htm"); }

    public void transferFunds(String amt) {
        amount.sendKeys(amt);
        transferBtn.click();
        new WebDriverWait(driver,Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOf(resultMsg));
    }

    public String getResult() { return resultMsg.getText(); }
}
