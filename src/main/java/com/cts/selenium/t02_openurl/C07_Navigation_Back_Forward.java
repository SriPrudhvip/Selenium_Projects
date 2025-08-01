package com.cts.selenium.t02_openurl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C07_Navigation_Back_Forward {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd = new ChromeDriver();
        WebDriver.Navigation n = cd.navigate();
        n.to("https://onecognizant.cognizant.com/Welcome");
        Thread.sleep(5000);

        n.to("https://cognizant.tekstac.com/theme/tekstac_theme/course_overview.php?id=793");
        Thread.sleep(5000);

        n.back();
        Thread.sleep(5000);
        n.forward();
        Thread.sleep(5000);
        cd.close();
    }
}
