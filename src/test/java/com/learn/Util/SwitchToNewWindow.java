package com.learn.Util;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public class SwitchToNewWindow {
    /**
     * 切换到最新打开的窗口
     * @param driver WebDriver驱动
     */
    public static void switchToNewWindow(WebDriver driver) {
        // 获取所有窗口句柄
        Set<String> allHandles = driver.getWindowHandles();
        // 循环切换到最后一个（最新）窗口
        for (String handle : allHandles) {
            driver.switchTo().window(handle);
        }
    }
}
