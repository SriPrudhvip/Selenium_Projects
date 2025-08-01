package t06_locateelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class C15_locate {
    @Test
    public void locateElement() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/Pandemic.html");
        By submit_button_id = By.id("VirusTest");
        By yes_button_xpath = By.xpath("//input[@id='aboveyes']");
        WebElement submit_element = driver.findElement(submit_button_id);
        WebElement yes_element = driver.findElement(yes_button_xpath);
        submit_element.click();
        yes_element.click();
    }
}
