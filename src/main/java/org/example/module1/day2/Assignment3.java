package org.example.module1.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Assignment3 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        try {
            driver.manage().window().maximize();

            List<WebElement> linkElements = driver.findElements(By.tagName("a"));
            System.out.println("Total links are: " + linkElements.size());

            for (WebElement link : linkElements) {
                String text = link.getText().trim();
                String href = link.getAttribute("href");

                if (!text.isEmpty()) {
                    System.out.println("Text: " + text);
                    System.out.println("URL: " + href);
                }
            }

            WebElement linkElement = driver.findElement(By.linkText("Home"));
            System.out.println("Visible text of link is: " + linkElement.getText());

            WebElement partialLinkElement = driver.findElement(By.partialLinkText("Online"));
            System.out.println("href attribute value is: " + partialLinkElement.getAttribute("href"));
        } finally {
            driver.quit();
        }
    }
}
