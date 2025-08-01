package t07_selectingmultiple_elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class C17_selectMultiple_Elements {
    WebDriver wd = null;
    @BeforeMethod
    public void multipleElements(){
        wd = new ChromeDriver();
        wd.manage().window().maximize();
        wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        wd.get("https://webapps.tekstac.com/RentaCar/");
    }
    @Test
    public void openElement(){
        List<WebElement>allelements = wd.findElements(By.xpath("//tr"));
        System.out.println(allelements.size());

        for(int i=1;i<=allelements.size();i++){
            WebElement eachrowElement = wd.findElement(By.xpath("//tr["+i+"]/td[1]"));
            String fieldName=eachrowElement.getText();
            System.out.println(fieldName);

        }
    }
    @AfterMethod
    public void end() throws InterruptedException{
        Thread.sleep(5000);
        wd.close();
    }
    @Test
    public void dropD(){
        int i=3;
        WebElement options = wd.findElement(By.xpath("//select/option["+i+"]"));
        options.click();
    }


}
