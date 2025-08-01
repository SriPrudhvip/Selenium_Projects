package com.cts.selenium.t10_switchtoframe;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

public class timepass {
    WebDriver driver = null;
    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();

    }
}
