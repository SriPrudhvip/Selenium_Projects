package com.cts.selenium.t08_enterdetailss;


import com.cts.selenium.util.common_util;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C20_filldata_sendKeys {
    WebDriver driver = null;

    @BeforeMethod
    public void PageLoadWait() {
        driver = new ChromeDriver();
        driver.get("https://webapps.tekstac.com/RentaCar/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
    }
    @Test
    public void filldata(){
        WebElement nameElement = driver.findElement(By.id("name"));
        nameElement.sendKeys("Sri Prudhvi");

        WebElement contactElement=driver.findElement(By.id("number"));
        contactElement.sendKeys("03062025");
    }
    @AfterMethod
    public void closure(){
        common_util.sureWait(5);
        driver.close();
    }

}