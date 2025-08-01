package com.cts.selenium.t09_assignment;

import com.cts.selenium.util.common_util;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class C23_validate {
    WebDriver driver = null;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/PurchaseApp/");
    }
    @Test
    public void Window(){
        WebElement Cprice = driver.findElement(By.xpath("//tr[2]/td[3]"));
        String a = Cprice.getText();

        WebElement Clink = driver.findElement(By.linkText("Computer"));
        Clink.click();

        Set<String>allwindows = driver.getWindowHandles();
        System.out.println(allwindows.size());
        List<String>windowList = new ArrayList<>(allwindows);
        driver.switchTo().window(windowList.get(1));

        WebElement price2 = driver.findElement(By.xpath("//h2"));
        String amount = price2.getText();
        String b = amount.split(" ")[1].replaceAll(",","");

        Assert.assertEquals(b,a,"not equal");

        driver.close();
        driver.switchTo().window(windowList.get(0));
        System.out.println(driver.getTitle());
    }
}
