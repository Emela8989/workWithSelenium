package org.example;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

import static service.ScreenshotService.takeScreenshot;

public class OtzovikTest {
    WebDriver driver;
    final String URL = "https://otzovik.com";
    private final String mainDocker = "otzovik.com";

    @Before
    public void setup(){
        ChromeOptions options = new ChromeOptions();
        options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
        driver = new ChromeDriver(options);
    }

    @Test
    public void searchYandex(){
        driver.get(URL);
        String search = "yandex";

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        //оставляем запрос на яндекс
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("header-search-input")));
        
        input.sendKeys("яндекс");
        takeScreenshot(mainDocker +"/" +search, search, 0, driver);

        //ищем в меню нужное поле

        WebElement menu =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".prod-popup")));

        List<WebElement> fields = menu.findElements(By.cssSelector(".popup-obj"));

        takeScreenshot(mainDocker +"/" +search, search, 1, driver);
        
        if (!fields.isEmpty()){
            for (WebElement field: fields){
                
                String text = field.getText().trim();
                if (text.equals("Yandex Metro - программа для Android")){
                    field.click();
                    break;
                }
                
            }
        } else{
            Assert.fail("Список поиска пуст!");
        }
        
        
        String titleText = driver.getTitle().trim();
        Assert.assertEquals("Отзывы о Yandex Metro - программа для Android", titleText);
        takeScreenshot(mainDocker +"/" +search, search, 2, driver);
        
        WebElement countElem = driver.findElement(By.cssSelector(".reviews.tab.active .counter"));
        int count = Integer.parseInt(countElem.getText());
        Assert.assertTrue(count > 0);
       
    }

    @Test
    public void writeReview() throws InterruptedException {
        driver.get(URL);
        String search = "garden";

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".header-postreview-btn")));

        button.click();
        takeScreenshot(mainDocker +"/" +search, search, 0, driver);

        //ищем в меню нужное поле

        WebElement input =  driver.findElement(By.id("tproduct"));

        input.sendKeys("Ботанический сад ВятГу (Россия, Киров)");
        
        Thread.sleep(3000);
        
        WebElement btnThen = driver.findElement(By.id("noproduct"));
        
        btnThen.click();
        
        String titleText = Objects.requireNonNull(driver.getTitle()).trim();
        Assert.assertEquals("Отзовик - Написать отзыв", titleText);
        takeScreenshot(mainDocker +"/" +search, search, 2, driver);

        Thread.sleep(3000);
        
        WebElement inputField = driver.findElement(By.id("content_title"));
        inputField.sendKeys("Заголовок для тестирования отзовика.");
        takeScreenshot(mainDocker +"/" +search, search, 3, driver);

        Thread.sleep(3000);
        
        WebElement buttonLook = driver.findElement(By.id("previewbtn"));
        buttonLook.click();

        Thread.sleep(3000);
        
        List<WebElement> wrong = driver.findElements(By.cssSelector(".diError"));
        
        if (wrong.isEmpty()){
            Assert.fail("Окно ошибки не появилось!");
        }
    }


    @After
    public void quit(){
        driver.close();
    }
}
