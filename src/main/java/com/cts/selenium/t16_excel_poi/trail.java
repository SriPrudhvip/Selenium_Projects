package com.cts.selenium.t16_excel_poi;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class trail {
    WebDriver driver= null;


    @BeforeMethod
    public void init() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();
        Thread.sleep(7000);
    }
    @Test
    public void testcase1() throws InterruptedException {

        WebElement popclose = driver.findElement(By.className("commonModal__close"));
        popclose.click();
        Thread.sleep(5000);

        WebElement selcab = driver.findElement(By.xpath("//span[@class='chNavIcon appendBottom2 chSprite chCabs inactive']"));
        selcab.click();
        Thread.sleep(7000);

        WebElement from = driver.findElement(By.xpath("//input[@data-cy='fromCity']"));
        from.click();

        WebElement searchDelhi= driver.findElement(By.xpath("//input[contains(@placeholder, 'From')]"));
        searchDelhi.click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='Delhi';",searchDelhi);
        Thread.sleep(5000);

    }

    @AfterMethod
    public void last() throws InterruptedException {
        Thread.sleep(7000);
        driver.close();
    }
}