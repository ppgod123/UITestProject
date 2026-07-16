package com.learn.day01;

import org.openqa.selenium.chrome.ChromeDriver;

public class Day01_1 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","src/test/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.guancha.cn/");
        //driver.get("https://www.baidu.com");

    }
}
