package t03_filereading;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class C09_Reading_with_upcasting {
    public static void main(String[] args) throws InterruptedException{
        WebDriver w = null;
        try{
            FileInputStream fip = new FileInputStream("testdata/config.properties");
            Properties p = new Properties();
            p.load(fip);
            String br = p.getProperty("browsername");
            String url = p.getProperty("url");
            if(br.equalsIgnoreCase("chrome")){
                w = new ChromeDriver();
                w.get(url);
                Thread.sleep(5000);
                w.close();
            }else if(br.equalsIgnoreCase("Edge")){
                w = new EdgeDriver();
                w.get(url);
                Thread.sleep(5000);
                w.close();
            }
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
}
