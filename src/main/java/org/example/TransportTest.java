package org.example;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.Objects;

import static service.ScreenshotService.takeScreenshot;

public class TransportTest {
    WebDriver driver;
    final String URL = "https://m.cdsvyatka.com/";
    private final String mainDocker = "vyatka.com";

    @Before
    public void setup(){
        ChromeOptions options = new ChromeOptions();
        options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
        driver = new ChromeDriver(options);
    }

    @Test
    public void searchBus() throws InterruptedException {
        driver.get(URL);
        String search = "Route";
        WebElement citySelect = driver.findElement(By.id("id_CitySelect"));
        
        //Select, чтобы выбрать нужный город
        Select select = new Select(citySelect);
        
        select.selectByVisibleText("Омутнинск");
        takeScreenshot(mainDocker +"/" +search, search, 1, driver);
        
        Thread.sleep(3000);

        //точно так же выбираем маршрут
        WebElement routeSelect = driver.findElement(By.id("id_MarshSelect"));
        
        Select selectRoute = new Select(routeSelect);

        selectRoute.selectByVisibleText("Авт 1Р: Лесозаводская-Политехнический техникум");

        takeScreenshot(mainDocker +"/" +search, search, 2, driver);
        Thread.sleep(3000);

        //нажимаем на кнопку перехода на карту
        WebElement btnOpenMap = driver.findElement(By.id("id_buttonMap"));
        btnOpenMap.click();

        //проверяем, правильная ли страница открылась
        String textTitle = Objects.requireNonNull(driver.getTitle()).trim();
        Assert.assertEquals("Маршруты: А1", textTitle);

        takeScreenshot(mainDocker +"/" +search, search, 3, driver);

        //ищем автобус на карте
        WebElement bus = driver.findElement(By.cssSelector(".leaflet-canvas-icon"));
        bus.click();
        takeScreenshot(mainDocker +"/" +search, search, 4, driver);

        Thread.sleep(9000);

        //поиск информационного окна об автобусе
        WebElement info = driver.findElement(By.cssSelector(".leaflet-popup-content"));
        String informationOfBus = info.getText();

        //выписываем характеристики автобуса
        System.out.println(informationOfBus);
        
        
    }

    @Test
    public void searchForecast() throws InterruptedException {
        driver.get(URL);
        String search = "Route";
        
        WebElement citySelect = driver.findElement(By.id("id_CitySelect"));

        //Select, чтобы выбрать нужный город
        Select select = new Select(citySelect);

        select.selectByVisibleText("Омутнинск");
        takeScreenshot(mainDocker +"/" +search, search, 1, driver);

        Thread.sleep(3000);

        //точно так же выбираем маршрут
        WebElement routeSelect = driver.findElement(By.id("id_MarshSelect"));

        Select selectRoute = new Select(routeSelect);

        selectRoute.selectByVisibleText("Авт 1Р: Лесозаводская-Политехнический техникум");

        takeScreenshot(mainDocker +"/" +search, search, 2, driver);
        Thread.sleep(3000);

        WebElement stop = driver.findElement(By.id("id_StopSelect"));

        Select selectStop = new Select(stop);

        selectStop.selectByValue("1443");

        takeScreenshot(mainDocker +"/" +search, search, 3, driver);
        Thread.sleep(3000);


        WebElement btnForeCast = driver.findElement(By.id("id_buttonPrediction"));
        btnForeCast.click();
        takeScreenshot(mainDocker +"/" +search, search, 3, driver);
        Thread.sleep(4000);

        String textTitle = driver.getTitle();
        Assert.assertTrue("Переход на страницу успешно завершен.", textTitle.contains("Прогноз по остановке"));
        
    }
    
    @After
    public void quit(){
        driver.close();
    }
}
