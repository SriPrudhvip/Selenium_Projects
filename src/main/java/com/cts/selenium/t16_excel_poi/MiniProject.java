package com.cts.selenium.t16_excel_poi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MiniProject {
    WebDriver driver = null;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }
    @Test
    public void enterDetails() throws InterruptedException {
        //click on create new account
        driver.findElement(By.linkText("Create new account")).click();
        Thread.sleep(5000);

        // typing 1st name
        driver.findElement(By.name("firstname")).sendKeys("king");

        // typing surname
        driver.findElement(By.name("lastname")).sendKeys("bear");

        //typing mobile number
        driver.findElement(By.name("reg_email__")).sendKeys("987654321");

        //Using selectByVisibleText to select day
        Select day = new Select(driver.findElement(By.id("day")));
        day.selectByVisibleText("29");

        //Using selectByIndexMethod to select Month
        Select month = new Select(driver.findElement(By.id("month")));
        month.selectByIndex(9);

        //Using selectByValue to select year
        Select year = new Select(driver.findElement(By.id("year")));
        year.selectByValue("2003");

        //Selecting gender
        driver.findElement(By.xpath("//input[@name = 'sex' and @value='2']")).click();


        //Click on "Sign up" button
        driver.findElement(By.name("websubmit")).click();


        // Verifying and Displaying Error Messages
        Thread.sleep(2000);
        WebElement we = driver.findElement(By.xpath("//input[@name='reg_email__']"));
        we.click();
        System.out.println("Clicked");
        WebElement message= driver.findElement(By.xpath("//*[contains(text(),'valid mobile number')]"));
        String text=message.getText();
        System.out.println(text);

        WebElement wee = driver.findElement(By.xpath("//input[@type='password']"));
        wee.click();
        System.out.println("Clicked");
        Thread.sleep(2000);
        WebElement password = driver.findElement(By.xpath("//*[contains(text(),'Enter a combination of at least six numbers')]"));
        String text1 = password.getText();
        System.out.println(text1);

    }
    @AfterMethod
    public void end(){
        driver.quit();
    }
}
