package com.cts.selenium.t16_excel_poi;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class MiniPro1 {

    WebDriver driver = null;
    WebDriverWait wait = null;

    // A shorter, dedicated wait for pop-ups, as they often appear briefly
    WebDriverWait popUpWait = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(11)); // General wait for elements
        popUpWait = new WebDriverWait(driver, Duration.ofSeconds(3)); // Shorter wait for pop-ups
        driver.manage().window().maximize();
        driver.get("https://www.royalcaribbean.com/alaska-cruises");

        // Attempt to close pop-up right after navigating
        handlePossiblePopUp();
    }

    @Test
    public void projectC() throws InterruptedException {
        // click on the search icon button on the main page
        WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"global-nav-search-button\"]/a/img")));
        searchIcon.click();

        // Attempt to close pop-up after clicking search icon
        handlePossiblePopUp();

        //Enter the input in the search area
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[1]/input[@class='siteSearchBox__input']")));
        searchInput.sendKeys("Rhapsody of the Seas");

        Actions a = new Actions(driver);
        // Correct way to perform an action chain: build() then perform()
        a.sendKeys(Keys.ENTER).build().perform();


        //Click the 1st link visible
        WebElement firstResult = wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Rhapsody of the Seas")));
        firstResult.click();

        // You might want to handle pop-up again after clicking the result, if applicable
        handlePossiblePopUp();

        WebElement bookNow = wait.until(ExpectedConditions.elementToBeClickable(By.id("promoHeroCTAButton")));
        bookNow.click();

        Thread.sleep(3000);

        handlePossiblePopUp();

        WebElement Cdate = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"filters-content\"]/button[1]")));
        Cdate.click();

        WebElement june = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"dates-filter-wrap\"]/section/div[2]/div[2]/div/div/div[1]/div[2]/div[6]/button")));
        june.click();

        WebElement july = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"dates-filter-wrap\"]/section/div[2]/div[2]/div/div/div[1]/div[2]/div[7]/button")));
        july.click();

        WebElement august = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"dates-filter-wrap\"]/section/div[2]/div[2]/div/div/div[1]/div[2]/div[8]/button")));
        august.click();

        WebElement september = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"dates-filter-wrap\"]/section/div[2]/div[2]/div/div/div[1]/div[2]/div[9]/button")));
        september.click();

    }

    @AfterMethod
    public void end(){
        driver.quit();
    }

    /**
     * Centralized method to check for and close the common pop-up.
     * Uses a shorter timeout as pop-ups are often transient.
     */
    private void handlePossiblePopUp() {
        try {
            // Wait for the close button to be clickable for a shorter duration
            WebElement closeButton = popUpWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div[3]/div/div[2]/div[1]")));
            closeButton.click();
            System.out.println("Pop-up detected and closed successfully.");
        } catch (Exception e) {
            // If the element is not found within the timeout, it means the pop-up didn't appear.
            // This is a normal scenario, so we just print a message or do nothing.
            System.out.println("Pop-up did not appear or close button not found within the timeout.");
        }
    }
}


// //html/body/div[1]/div[1]/div[1]/div[2]/div/div[2]/div/div/div[1]/form/div[1]/div[6]/div/div[1]/input - mini project full xpath
//html/body/div[1]/div[1]/div[1]/div[2]/div/div[2]/div/div/div[1]/form/div[1]/div[8]/div/div[1]/input - mini project full xpath