
package com.bua.automation;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.NoSuchElementException;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class DropdownTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/dropdown");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("dropdown")));
    }

    @Test
    @DisplayName("TC01 - Select Option 1")
    public void testSelectOption1() {

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("dropdown")));

        Select select = new Select(dropdown);
        select.selectByVisibleText("Option 1");

        assertEquals("Option 1",
                select.getFirstSelectedOption().getText());
    }

    @Test
    @DisplayName("TC02 - Select Option 2")
    public void testSelectOption2() {

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("select#dropdown")));

        Select select = new Select(dropdown);
        select.selectByVisibleText("Option 2");

        assertEquals("Option 2",
                select.getFirstSelectedOption().getText());
    }

    @Test
    @DisplayName("TC03 - Select Invalid Option")
    public void testInvalidOption() {

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//select[@id='dropdown']")));

        Select select = new Select(dropdown);

        assertThrows(NoSuchElementException.class, () -> {
            select.selectByVisibleText("Option 3");
        });
    }

    @Test
    @DisplayName("TC04 - First Valid Option")
    public void testFirstOptionBoundary() {

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("dropdown")));

        Select select = new Select(dropdown);
        select.selectByIndex(1);

        assertEquals("Option 1",
                select.getFirstSelectedOption().getText());
    }

    @Test
    @DisplayName("TC05 - Last Valid Option")
    public void testLastOptionBoundary() {

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("#dropdown")));

        Select select = new Select(dropdown);
        select.selectByIndex(2);

        assertEquals("Option 2",
                select.getFirstSelectedOption().getText());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
