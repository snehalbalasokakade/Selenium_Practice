package com.login_test_overview;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;
    String baseURL;

    @BeforeClass
    public void beforeClass()
    {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        baseURL="https://petstore.octoperf.com/actions/Catalog.action";
        driver.get(baseURL);
    }

    @Test
    public void testLogin()
    {
        driver.findElement(By.xpath("//a[contains(., 'Sign In')]")).click();
        driver.findElement(By.name("username")).clear();
        driver.findElement(By.name("username")).sendKeys("Snehal123");
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys("Test@123");
        driver.findElement(By.name("signon")).click();

        WebElement parrotImage=null;
        try{
            parrotImage = driver.findElement(By.id("MainImageContent"));
        } catch (Exception e)
        {
            e.printStackTrace();
        }
        Assert.assertNotNull(parrotImage);
    }

    @Test
    public void testInvalidLogin()
    {
        driver.findElement(By.xpath("//a[contains(., 'Sign In')]")).click();
        driver.findElement(By.name("username")).clear();
        driver.findElement(By.name("username")).sendKeys("Snehal123");
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys("Test@123");
        driver.findElement(By.name("signon")).click();
        

        WebElement parrotImage=null;
        try{
            parrotImage = driver.findElement(By.id("MainImageContent"));
        } catch (Exception e)
        {
            e.printStackTrace();
        }
        Assert.assertNotNull(parrotImage);
    }
}



