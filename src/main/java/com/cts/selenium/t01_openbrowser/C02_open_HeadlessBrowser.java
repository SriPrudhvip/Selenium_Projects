package com.cts.selenium.t01_openbrowser;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class C02_open_HeadlessBrowser {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("I am Opening Browser in Headless");
        ChromeOptions co = new ChromeOptions();
        co.addArguments("--headless");
        System.out.println("Browser Opened");
        ChromeDriver cd = new ChromeDriver(co);
        Thread.sleep(5000);
        cd.close();
        System.out.println("Closed Browser");
    }
}
