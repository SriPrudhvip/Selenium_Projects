package com.cts.selenium.t02_openurl;

import org.openqa.selenium.chrome.ChromeDriver;

public class C04_open_Url {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd = new ChromeDriver();
        cd.get("https://onecognizant.cognizant.com/Welcome");
        Thread.sleep(5000);
        cd.close();
    }
}
