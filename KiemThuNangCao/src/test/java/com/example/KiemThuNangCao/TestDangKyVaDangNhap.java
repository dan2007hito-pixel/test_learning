package com.example.KiemThuNangCao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class TestDangKyVaDangNhap {
    WebDriver driver;
    @BeforeEach
    public  void  setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void TestDangNhap() throws InterruptedException{
        driver.get("https://vitimex.com.vn/account/login");
        Thread.sleep(2000);
        driver.findElement(By.id("customer_email")).sendKeys("Quixx04@gmail.com");
        Thread.sleep(1000);
        driver.findElement(By.id("customer_password")).sendKeys("12345");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector(".btn-vtm.btn-signin")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("https://vitimex.com.vn/account"));
        System.out.println("Dang nhap thanh cong");
    }

    @Test
    public void TestDangKy() throws InterruptedException{
        driver.get("https://vitimex.com.vn/account/register");
        Thread.sleep(2000);
        driver.findElement(By.id("last_name")).sendKeys("Nguyen ");
        Thread.sleep(1000);
        driver.findElement(By.id("first_name")).sendKeys("A");
        Thread.sleep(1000);
        driver.findElement(By.id("email")).sendKeys("Quixx05@gmail.com");
        Thread.sleep(1000);
        driver.findElement(By.id("password")).sendKeys("12345");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input.btn.btn-primary")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("https://vitimex.com.vn/account"));
        System.out.println("Dang ky thanh cong");
    }

    @AfterClass
    public void tearDown(){driver.quit();}
}
