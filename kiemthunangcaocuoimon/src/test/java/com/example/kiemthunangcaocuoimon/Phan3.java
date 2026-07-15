package com.example.kiemthunangcaocuoimon;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;

public class Phan3 {
        public static void main(String[] args) throws InterruptedException {

            WebDriver driver = new ChromeDriver();


            driver.get("https://vitimex.com.vn/");
            driver.manage().window().maximize();
            Thread.sleep(3000);


            WebElement sanPhamMenu = driver.findElement(By.xpath("//a[contains(text(),'Sản phẩm')]"));
            Actions actions = new Actions(driver);
            actions.moveToElement(sanPhamMenu).perform();
            Thread.sleep(2000);


            WebElement aoNamMenu = driver.findElement(By.xpath("//a[contains(text(),'Áo nam')]"));
            aoNamMenu.click();
            Thread.sleep(3000);


            WebElement sanPham = driver.findElement(By.xpath("(//div[@class='product-thumbnail'])[1]"));
            sanPham.click();
            Thread.sleep(3000);


            WebElement themVaoGio = driver.findElement(By.xpath("//button[contains(text(),'Thêm vào giỏ')]"));
            themVaoGio.click();
            Thread.sleep(3000);


            driver.quit();
        }




}
