package com.learn.day01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day01_3 {
    public static void main(String[] args) throws InterruptedException {
      //openChrome("https://www.baidu.com");
      //openFirefox("https://www.baidu.com");
      //openEdge("https://www.baidu.com");
//        WebDriver driver = openBrowser("chrome");
//        driver.get("https://www.baidu.com");
//        Thread.sleep(3000);
//        driver.quit();
//        WebDriver driver1= openBrowser("firefox");
//        driver1.get("https://www.baidu.com");
//        Thread.sleep(3000);
//        driver1.quit();
//        WebDriver driver2= openBrowser("edge");
//        driver2.get("https://www.baidu.com");
//        Thread.sleep(3000);
//        driver2.quit();
        WebDriver driver3 = openBrowser("chrome1");
        if(driver3==null){
            System.out.println("浏览器名称错误");
        }else {
            driver3.get("https://www.baidu.com");
        }

    }
    public static void openChrome(String url) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");
    ChromeDriver driver = new ChromeDriver();
    System.out.println("路径:"+url);
     driver.get(url);
     Thread.sleep(5000);
     driver.quit();
    }
    public static void openFirefox(String url) throws InterruptedException {
       System.setProperty("webdriver.gecko.driver", "src/test/resources/geckodriver.exe");
       FirefoxDriver driver = new FirefoxDriver();
       driver.get(url);
       Thread.sleep(5000);
       driver.quit();
    }
    public static void openEdge(String url) throws InterruptedException {
        System.setProperty("webdriver.edge.driver", "src/test/resources/msedgedriver.exe");
        EdgeDriver driver = new EdgeDriver();
        driver.get(url);
        Thread.sleep(5000);
        driver.quit();
    }
    public static WebDriver openBrowser(String browserName) {
        if (browserName.equalsIgnoreCase("chrome")) {
            System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");
            return new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            System.setProperty("webdriver.gecko.driver", "src/test/resources/geckodriver.exe");
            return new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            System.setProperty("webdriver.edge.driver", "src/test/resources/msedgedriver.exe");
            return new EdgeDriver();
        } else {
            System.out.println("浏览器名称错误");
            return null;
        }
    }
}
