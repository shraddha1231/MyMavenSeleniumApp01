package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

   
        driver.get("https://automationexercise.com/products");
        driver.manage().window().maximize();

        Thread.sleep(3000);

        driver.findElement(By.xpath("(//a[contains(text(),'View Product')])[1]")).click();

        Thread.sleep(5000);

        driver.quit();
    }
}
