package com.cts.selenium.t11_alerts;

import com.cts.selenium.util.common_util;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class alert {
    WebDriver driver = null;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
    }
    @Test
    public void alerts(){
        driver.switchTo().frame("iframeResult");
        driver.findElement(By.xpath("//body/button")).click();
        Alert a = driver.switchTo().alert();
        String txt = a.getText();
        a.accept();
    }
    @AfterMethod
    public void endit() throws InterruptedException {
        Thread.sleep(5000);
        driver.quit();
    }
}
