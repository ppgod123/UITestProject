package com.learn.day02;

import com.learn.Util.SwitchToNewWindow;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static com.learn.day01.Day01_3.openBrowser;

/**
 * @Author: 冯爱军
 * @Date: 2026/7/14  10:58
 */
public class Day02 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = openBrowser("chrome");
        if(driver==null){
            System.out.println("浏览器名称错误");
        }else {
            driver.get("https://www.guancha.cn");
            //按照id获取元素
           driver.findElement(By.id("txtkey")).sendKeys("世界杯");
            Thread.sleep(1000);
            //按照Xpath绝对路径获取元素
            driver.findElement(By.xpath("/html/body/div[3]/div/div[3]/ul/li[3]/div[1]/a")).click();
            Thread.sleep(1000);
            SwitchToNewWindow.switchToNewWindow(driver);
            //按照name获取元素
//            driver.findElement(By.name("Keyword")).clear();
//            driver.findElement(By.name("Keyword")).sendKeys("姆巴佩");
//            Thread.sleep(1000);
//            driver.findElement(By.id("searchBtn")).click();
            //按照tagName获取元素
//            driver.findElement(By.tagName("div")).click();
            //按照class属性获取元素
            driver.findElement(By.name("Keyword")).clear();
            driver.findElement(By.name("Keyword")).sendKeys("梅西");
            driver.findElement(By.className("i_class_selected_btn")).click();
            Thread.sleep(3000);
            //按照文本内容（精确匹配）定位获取元素
            //driver.findElement(By.linkText("梅西在日本上场")).click();
            //按照文本内容（模糊匹配）定位获取元素
            //driver.findElement(By.partialLinkText("在日本上场")).click();
            //按照css选择器定位获取标签元素
//            WebElement webElement = driver.findElement(By.cssSelector("input"));
//            System.out.println("input标签个数:"+webElement.getSize());
            //按照css选择器定位-单属性-获取元素
//            driver.findElement(By.cssSelector("input[placeholder='输入感兴趣的内容...']")).clear();
//            Thread.sleep(1000);
            //按照css选择器定位-多属性-获取元素
//            driver.findElement(By.cssSelector("input[placeholder='输入感兴趣的内容...'][name='Keyword']")).sendKeys("C罗");
//            driver.findElement(By.cssSelector("div[id='searchBtn'][class='i_class_selected_btn']")).click();
            //按照Xpath相对路径获取元素--元素名（html标签）+属性名
//            driver.findElement(By.xpath("//input[@placeholder='输入感兴趣的内容...']")).clear();
//            driver.findElement(By.xpath("//input[@placeholder='输入感兴趣的内容...']")).sendKeys("C罗");
//            driver.findElement(By.xpath("//div[@id='searchBtn'][@class='i_class_selected_btn']")).click();
            //按照Xpath相对路径获取元素--元素名（html标签）+包含部分属性名：属性值
//            driver.findElement(By.xpath("//input[contains(@placeholder,'感兴趣的内容...')]")).clear();
//            Thread.sleep(1000);
//            driver.findElement(By.xpath("//input[contains(@placeholder,'感兴趣的内容...')]")).sendKeys("C罗");
//            driver.findElement(By.xpath("//div[contains(@id,'searchBtn')][contains(@class,'i_class_selected_btn')]")).click();
            //按照Xpath相对路径获取元素--元素名（html标签）+元素的文本内容
//            driver.findElement(By.xpath("//input[@placeholder='输入感兴趣的内容...']")).clear();
//            driver.findElement(By.xpath("//input[@placeholder='输入感兴趣的内容...']")).sendKeys("C罗");
//            driver.findElement(By.xpath("//div[text()='搜索']")).click();
            //按照Xpath相对路径获取元素--元素名（html标签）+包含元素的部分文本内容
//            driver.findElement(By.xpath("//input[@placeholder='输入感兴趣的内容...']")).clear();
//            driver.findElement(By.xpath("//input[@placeholder='输入感兴趣的内容...']")).sendKeys("C罗");
//            driver.findElement(By.xpath("//div[contains(text(),'搜')]")).click();
//            Thread.sleep(3000);
//            driver.findElement(By.xpath("//a[contains(text(),'风闻话')]")).click();
            //按照Xpath相对路径获取元素--轴定位
//            driver.findElement(By.xpath("//input[@placeholder='输入感兴趣的内容...']")).clear();
//            driver.findElement(By.xpath("//input[@placeholder='输入感兴趣的内容...']")).sendKeys("C罗");
            //driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[1]/div/div[2]")).click();
            //driver.findElement(By.xpath("//div[1]/div[2]/div[1]/div/div[2]")).click();
//            driver.findElement(By.xpath("//div[@class='search-input2 i_class_selected_input']/div[2]")).click();

        }
    }

}
