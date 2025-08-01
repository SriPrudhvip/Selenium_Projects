package t04_FileReading_seperateClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class C10_BrowserFactory {
    public static WebDriver getBrowser(String br) {
        WebDriver wd = null;
        switch (br.toLowerCase()) {
            case "chrome":
                wd = new ChromeDriver();
                break;
            case "edge":
                wd = new EdgeDriver();
                break;
            default:
                ChromeOptions co = new ChromeOptions();
                co.addArguments("--headless = new");
                wd = new ChromeDriver();
        }
        return wd;
    }
}
