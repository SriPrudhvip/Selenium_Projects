package com.cts.selenium.t01_openbrowser;

import org.openqa.selenium.edge.EdgeDriver;

public class C03_Open_EdgeBrowser {
    public static void main(String[] args) throws InterruptedException {
        EdgeDriver ed = new EdgeDriver();
        Thread.sleep(5000);
        ed.close();
    }
}
