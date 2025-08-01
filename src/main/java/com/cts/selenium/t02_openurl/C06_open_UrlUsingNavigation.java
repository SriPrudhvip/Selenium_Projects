package com.cts.selenium.t02_openurl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C06_open_UrlUsingNavigation {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd = new ChromeDriver();
        WebDriver.Navigation n = cd.navigate();
        n.to("https://onecognizant.cognizant.com/Welcome");
        Thread.sleep(5000);
        cd.close();
    }
}
