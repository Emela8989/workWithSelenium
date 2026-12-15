package org.example;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static service.ScreenshotService.takeScreenshot;

public class SeleniumTest {
    
    WebDriver driver;
    final String URL = "http://old.vyatsu.ru";
    private String mainDocker = "vyatsu.ru";


    @Before
    public void setup(){
        ChromeOptions options = new ChromeOptions();
        options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
        driver = new ChromeDriver(options);
    }
    
    @Test
    public void titleTest(){
        driver.get(URL);
        String title = driver.getTitle().trim();
        Assert.assertEquals(title, "Официальный сайт ВятГУ");
    }

    @Test
    public void menuTest(){
        driver.get(URL);
        String menu = "menu";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        
        WebElement firstLi = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"jsddm\"]/li[1]")));
        
        takeScreenshot(mainDocker +"/" + menu, menu, 0, driver);
        
        Actions action = new Actions(driver);
        action.moveToElement(firstLi).perform();
        
        
        WebElement targetMenuItem = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"jsddm\"]/li[1]/a")));//изменил в запросе на тег a
        takeScreenshot(mainDocker +"/" + menu, menu, 1, driver);
        
        targetMenuItem.click();
        
        wait.until(ExpectedConditions.titleContains("Сведения об ОО"));
        takeScreenshot(mainDocker +"/" +menu, menu, 2, driver);
        
        Assert.assertEquals(driver.getTitle(), "Сведения об ОО");
    }

    @Test
    public void searchTest(){
        driver.get(URL);
        String search = "search";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@name ='query']")));
        
        takeScreenshot(mainDocker +"/" +search, search, 0, driver);
        
        input.sendKeys("отпуск");
        input.sendKeys(Keys.ENTER);
        takeScreenshot(mainDocker +"/" +search, search, 1, driver);

        wait.until(ExpectedConditions.urlContains("/search/"));
        takeScreenshot(mainDocker +"/" +search, search, 2, driver);
        
    }

    @Test
    public void studentTest() throws InterruptedException {
        driver.get(URL);
        String student = "student";
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        //ссылка на плашку студенту
        WebElement student_link = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[contains(@class, 'vl 2')]/a")));
        takeScreenshot(mainDocker +"/" +student, student, 0, driver);

        student_link.click();

        //поле для ввода email
        //By.xpath("//*[@id=\"email-input\"]")));
        WebElement email_input = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("email-input")));
        takeScreenshot(mainDocker +"/" + student, student, 1, driver);
        
        email_input.sendKeys("56666@mail.ru");
        takeScreenshot(mainDocker +"/" + student, student, 2, driver);

        //кнопка подписаться
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".subscription .form-line .submit")
        ));
        button.click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        Thread.sleep(3000);
        
        String alertText = alert.getText();
        
        boolean rightAnswer = alertText.contains("успешно добавлен");
        boolean wrongAnswer = alertText.contains("уже находится");
        
        Assert.assertTrue(alertText, rightAnswer || wrongAnswer);
        
        alert.accept();
    }
    

    @After
    public void quit(){
        driver.close();
    }
    
    
}
