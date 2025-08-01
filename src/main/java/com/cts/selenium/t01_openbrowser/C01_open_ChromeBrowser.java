package com.cts.selenium.t01_openbrowser;

import org.openqa.selenium.chrome.ChromeDriver;

public class C01_open_ChromeBrowser {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd = new ChromeDriver();
        Thread.sleep(5000);
        cd.close();
    }
}
