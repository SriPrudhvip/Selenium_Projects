package com.cts.selenium.t13_dragdrop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DragDrop {
    WebDriver driver = null;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/OnlineShopping/");
    }
    @Test
    public void dragdrop(){
        WebElement from = driver.findElement(By.id("beetroot"));
        WebElement to = driver.findElement(By.xpath("//p[@class='basket']"));
        Actions a = new Actions(driver);
        a.dragAndDrop(from,to).perform();
    }
    @Test
    public void dragdrop1(){
        WebElement from = driver.findElement(By.id("carrot"));
        WebElement to = driver.findElement(By.xpath("//p[@class='basket']"));
        Actions a = new Actions(driver);
        a.dragAndDrop(from,to).perform();
    }
}
