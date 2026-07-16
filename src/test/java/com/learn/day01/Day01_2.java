package com.learn.day01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day01_2 {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.gecko.driver","src/test/resources/geckodriver.exe");
        WebDriver webDriver = new FirefoxDriver();
        webDriver.get("https://www.baidu.com");

// 创建显式等待对象，超时10秒
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));

// 1. 等待元素可见后输入
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("kw")));
        input.sendKeys("Java自动化");

// 2. 等待按钮可点击再点击
        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("su")));
        searchBtn.click();

// 3. 等待元素存在DOM中（不一定可见）
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("result")));
        //等待3秒
        Thread.sleep(15000);
        webDriver.close();
        Thread.sleep(3000);
        webDriver.quit();
    }
}
