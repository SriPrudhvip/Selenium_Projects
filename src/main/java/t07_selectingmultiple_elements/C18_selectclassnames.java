package t07_selectingmultiple_elements;

import org.openqa.selenium.By;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class C18_selectclassnames {
    WebDriver wd = null;
    @BeforeMethod
    public void multipleElements(){
        wd = new ChromeDriver();
        wd.manage().window().maximize();
        wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        wd.get("https://webapps.tekstac.com/RentaCar/");
    }
    @Test
    public void byValue(){
        WebElement b1 = wd.findElement(By.id("cartype"));
        Select selects = new Select(b1);
        selects.selectByIndex(1);
    }
    @Test
    public void byText(){
        WebElement b1 = wd.findElement(By.id("cartype"));
        Select selects = new Select(b1);
        selects.selectByVisibleText("Compact");
    }
    @Test
    public void byIndex(){
        WebElement b1 = wd.findElement(By.id("cartype"));
        Select selects = new Select(b1);
        selects.selectByValue("Compact");
    }

    @Test
    public void iterativeSelect(){
        WebElement dd = wd.findElement(By.id("cartype"));
        Select carSelect = new Select(dd);
        List<WebElement>alldropdownValues = carSelect.getOptions();
        dropdownSelect: for(int i=0;i<alldropdownValues.size();i++){
            WebElement endOption = alldropdownValues.get(i);
            if(endOption.getText().equals("SUV")){
                endOption.click();
                break dropdownSelect;
            }
        }
    }
    @Test
    public void newWay(){
        List<WebElement>alldropdownValues = wd.findElements(By.xpath("//select[@id='cartype']/option"));
        alldropdownValues.stream().filter(eachElement->eachElement.getText().equals("SUV")).findFirst().get().click();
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