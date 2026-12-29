package org.example.module1.day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        System.out.println("Browser launched successfully");
        try {
            driver.manage().window().maximize();

            driver.get("https://testautomationpractice.blogspot.com/");
            System.out.println("Page Title: " + driver.getTitle());
            System.out.println("Current URL: " + driver.getCurrentUrl());
            driver.navigate().refresh();
            System.out.println("Page refreshed successfully");
            driver.navigate().back();
            driver.navigate().forward();
        } finally {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }
}
