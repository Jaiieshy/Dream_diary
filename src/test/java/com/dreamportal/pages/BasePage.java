package com.dreamportal.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }
    
    protected void waitForPageLoad() {
        try {
            Thread.sleep(1000); // Basic wait for page load
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}