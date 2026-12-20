package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class LoginTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    // TC_LOGIN_01: valid username + valid password (Valid class)
    @Test
    void validLoginTest() {

        driver.findElement(By.id("username"))
                .sendKeys("tomsmith");

        driver.findElement(By.name("password"))
                .sendKeys("SuperSecretPassword!");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        WebElement message =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("flash")
                        )
                );

        assertTrue(
                message.getText()
                        .contains("You logged into a secure area!")
        );
    }

    // TC_LOGIN_02: valid username + invalid password (Invalid password class)
    @Test
    void invalidPasswordTest() {

        driver.findElement(By.id("username"))
                .sendKeys("tomsmith");

        driver.findElement(By.name("password"))
                .sendKeys("WrongPassword");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        WebElement message =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("flash")
                        )
                );

        assertTrue(
                message.getText()
                        .contains("Your password is invalid!")
        );
    }

    // TC_LOGIN_03: invalid username + valid password (Invalid username class)
    @Test
    void invalidUsernameTest() {

        driver.findElement(By.id("username"))
                .sendKeys("wronguser");

        driver.findElement(By.name("password"))
                .sendKeys("SuperSecretPassword!");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        WebElement message =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("flash")
                        )
                );

        assertTrue(
                message.getText()
                        .contains("Your username is invalid!")
        );
    }

    // TC_LOGIN_04: empty username + empty password (Empty class)
    @Test
    void emptyFieldsTest() {

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        WebElement message =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("flash")
                        )
                );

        assertTrue(
                message.getText()
                        .contains("Your username is invalid!")
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
