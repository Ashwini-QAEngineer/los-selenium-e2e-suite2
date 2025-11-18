package com.ashwini.los2.utils;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class DriverFactory {
    private static final ThreadLocal<WebDriver> tl = new ThreadLocal<>();
    public static WebDriver getDriver() { return tl.get(); }
    public static void init() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions o = new ChromeOptions();
        o.addArguments("--headless=new","--no-sandbox");
        WebDriver d = new ChromeDriver(o);
        d.manage().window().maximize(); tl.set(d);
    }
    public static void quit() { if(tl.get()!=null){tl.get().quit();tl.remove();} }
}
