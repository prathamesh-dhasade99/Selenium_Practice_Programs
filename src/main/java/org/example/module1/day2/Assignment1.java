package org.example.module1.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        try {
            driver.manage().window().maximize();

            WebElement nameElement = driver.findElement(By.id("name"));
            nameElement.sendKeys("Prathamesh");
            String actualName = nameElement.getAttribute("value");
            System.out.println("Actual name is: " + actualName);

            if (actualName.equals("Prathamesh")) {
                System.out.println("name validation passed");
            } else {
                System.out.println("name validation failed");
            }

            WebElement emailElement = driver.findElement(By.id("email"));
            emailElement.sendKeys("pratham@gmail.com");
            String actualEmail = emailElement.getAttribute("value");
            System.out.println("Actual email is: " + actualEmail);

            WebElement phoneElement = driver.findElement(By.id("phone"));
            phoneElement.sendKeys("9876543210");
            String actualPhone = phoneElement.getAttribute("value");
            System.out.println("Actual phone is: " + actualPhone);

            WebElement addressElement = driver.findElement(By.id("textarea"));
            addressElement.sendKeys("test, test road");
            String actualAddress = addressElement.getAttribute("value");
            System.out.println("Actual address is: " + actualAddress);
        } finally {
            driver.quit();
        }
    }
}
