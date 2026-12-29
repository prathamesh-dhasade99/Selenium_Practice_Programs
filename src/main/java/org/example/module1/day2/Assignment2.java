package org.example.module1.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Assignment2 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        try {
            driver.manage().window().maximize();

            List<WebElement> inputElements = driver.findElements(By.tagName("input"));
            System.out.println("Total input elements are: " + inputElements.size());
            for (WebElement element : inputElements) {
                System.out.println("Tag Name is: " + element.getTagName());
                System.out.println("Id is: " + element.getAttribute("id"));
                System.out.println("Class name is: " + element.getAttribute("class"));
            }

            List<WebElement> elements = driver.findElements(By.className("form-control"));
            for (WebElement element : elements) {
                System.out.println("Tag Name is: " + element.getTagName());
                System.out.println("Id is: " + element.getAttribute("id"));
            }

            System.out.println("\n");

            List<WebElement> buttonElements = driver.findElements(By.tagName("button"));
            for (WebElement buttonElement : buttonElements) {
                System.out.println("Button visible text is: " + buttonElement.getText());
            }

        } finally {
            driver.quit();
        }
    }
}
