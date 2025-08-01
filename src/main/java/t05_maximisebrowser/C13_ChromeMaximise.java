package t05_maximisebrowser;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class C13_ChromeMaximise {
    @Test
    public void maxBrowser() throws InterruptedException {
        WebDriver cd = new ChromeDriver();
        WebDriver.Options o = cd.manage();
        WebDriver.Window w = o.window();
        w.maximize();
        Thread.sleep(5000);
        cd.close();

    }
    @Test
    public void minBrowser() throws InterruptedException{
        WebDriver wd = new ChromeDriver();
        WebDriver.Options o = wd.manage();
        WebDriver.Window w = o.window();
        w.minimize();
        Thread.sleep(5000);
        wd.close();
    }
    @Test
    public void resizeBrowser() throws InterruptedException{
        WebDriver we = new ChromeDriver();
        WebDriver.Options o  = we.manage();
        WebDriver.Window w = o.window();
        Dimension d = new Dimension(500,500);
        w.setSize(d);
        Thread.sleep(5000);
        we.close();
    }
}
