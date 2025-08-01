package com.cts.selenium.t02_openurl;

import org.openqa.selenium.chrome.ChromeDriver;

public class C05_open_Url2 {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd = new ChromeDriver();
        cd.get("https://cognizant.tekstac.com/theme/tekstac_theme/course_overview.php?id=793");
        Thread.sleep(5000);

        cd.get("https://onecognizant.cognizant.com/Welcome");
        Thread.sleep(5000);
        cd.close();
    }
}
