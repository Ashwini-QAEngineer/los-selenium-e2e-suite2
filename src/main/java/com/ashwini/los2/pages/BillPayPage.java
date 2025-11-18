package com.ashwini.los2.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class BillPayPage {
    private final WebDriver driver;
    @FindBy(name="payee.name")    private WebElement payeeName;
    @FindBy(name="payee.address.street") private WebElement street;
    @FindBy(name="payee.address.city")   private WebElement city;
    @FindBy(name="payee.address.state")  private WebElement state;
    @FindBy(name="payee.address.zipCode")private WebElement zip;
    @FindBy(name="payee.phoneNumber")    private WebElement phone;
    @FindBy(name="payee.accountNumber")  private WebElement acctNum;
    @FindBy(name="verifyAccount")        private WebElement verifyAcct;
    @FindBy(name="amount")               private WebElement amount;
    @FindBy(css="input[type='submit']")  private WebElement sendBtn;

    public BillPayPage(WebDriver d) { this.driver=d; PageFactory.initElements(d,this); }

    public void navigate() { driver.get("https://parabank.parasoft.com/parabank/billpay.htm"); }

    public void payBill(String name, String amt, String acct) {
        payeeName.sendKeys(name);
        street.sendKeys("123 Test St");
        city.sendKeys("Berlin");
        state.sendKeys("BE");
        zip.sendKeys("10115");
        phone.sendKeys("030-12345678");
        acctNum.sendKeys(acct);
        verifyAcct.sendKeys(acct);
        amount.sendKeys(amt);
        sendBtn.click();
    }
}
