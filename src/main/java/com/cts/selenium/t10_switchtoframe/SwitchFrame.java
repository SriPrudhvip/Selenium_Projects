package com.cts.selenium.t10_switchtoframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class SwitchFrame {
    WebDriver driver = null;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/PurchaseApp/");
    }
    @Test
    public void switchFrame(){
        //WebElement frame = driver.findElement(By.id("iframe_heading")); 1st method
        //driver.switchTo().frame("iframe_heading"); 2nd method
        //driver.switchTo().frame(0); 3rd method and below 3 lines 4th method.
        WebDriverWait wdw = new WebDriverWait(driver, Duration.ofSeconds(120));
        wdw.pollingEvery(Duration.ofSeconds(2));

        //wdw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("iframe_heading"));4th method

        // 5th method below is by locator
        //wdw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("")));

        //6th method is using by Int(index)
        wdw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));
        System.out.println("found");

        driver.close();




        WebElement name = driver.findElement(By.xpath("//h2"));
        String a  = name.getText();
        System.out.println(a);

    }

}
