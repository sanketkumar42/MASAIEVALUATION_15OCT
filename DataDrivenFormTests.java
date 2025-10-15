package com.demoqa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataDrivenFormTests {
	
WebDriver driver;
	
	@BeforeClass
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		driver =  new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void tearDown() {
		if(driver != null) {
			driver.quit();
		}
	}
	
	//@Test(priority = 1 , groups = {"Regression"})
	
	@DataProvider(name = "studentData")
    public Object[][] getStudentData() {
        return new Object[][]{
                {"Sank", "kumar", "sank42@example.com"},
                {"sanky", "kumari", "sanky64@example.com"}
        };
    }

	
	@Test(priority = 2, groups = {"Regression"}, dataProvider = "studentData")
    public void testDataDrivenFormSubmission(String firstName, String lastName, String email) {
        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);

        WebElement submitBtn = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitBtn);
        submitBtn.click();

        WebElement modalContent = driver.findElement(By.className("modal-content"));
        String modalText = modalContent.getText();

        Assert.assertTrue(modalText.contains(firstName), "First name not found in modal!");
        Assert.assertTrue(modalText.contains(lastName), "Last name not found in modal!");
        Assert.assertTrue(modalText.contains(email), "Email not found in modal!");

        driver.findElement(By.id("closeLargeModal")).click();
	}
}
