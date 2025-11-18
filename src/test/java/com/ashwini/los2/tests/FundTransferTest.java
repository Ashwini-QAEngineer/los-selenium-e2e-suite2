package com.ashwini.los2.tests;
import com.ashwini.los2.pages.TransferPage;
import com.ashwini.los2.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.*;
import org.testng.annotations.*;

public class FundTransferTest {
    @BeforeMethod public void setUp() { DriverFactory.init(); }

    @Test(description="Transfer funds between accounts")
    public void testFundTransfer() {
        // Login first
        WebDriver d = DriverFactory.getDriver();
        d.get("https://parabank.parasoft.com/parabank/index.htm");
        d.findElement(org.openqa.selenium.By.name("username")).sendKeys("john");
        d.findElement(org.openqa.selenium.By.name("password")).sendKeys("demo");
        d.findElement(org.openqa.selenium.By.cssSelector("input[type='submit']")).click();

        TransferPage tp = new TransferPage(d);
        tp.navigate();
        tp.transferFunds("100");
        Assert.assertTrue(tp.getResult().contains("Transfer Complete"));
    }

    @AfterMethod public void tearDown() { DriverFactory.quit(); }
}
