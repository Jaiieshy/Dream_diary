package com.dreamportal.tests;

import com.dreamportal.base.BaseTest;
import com.dreamportal.pages.HomePage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

@Epic("Dream Portal Automation")
@Feature("Home Page Functionality")
public class HomePageTest extends BaseTest {
    
    @Test(priority = 1)
    @Story("Loading Animation and Main Content")
    @Description("Verify that loading animation appears and disappears, and main content becomes visible")
    public void testLoadingAnimationAndMainContent() {
        HomePage homePage = new HomePage(driver);
        
        // Navigate to home page
        navigateToPage("");
        
        // Verify loading animation
        homePage.verifyLoadingAnimation();
        
        // Verify main content is visible
        homePage.verifyMainContentVisible();
    }
    
    @Test(priority = 2, dependsOnMethods = "testLoadingAnimationAndMainContent")
    @Story("My Dreams Button Navigation")
    @Description("Verify clicking My Dreams button opens dreams-diary.html and dreams-total.html")
    public void testMyDreamsButtonNavigation() {
        HomePage homePage = new HomePage(driver);
        
        // Navigate to home page
        navigateToPage("");
        
        // Click My Dreams button
        homePage.clickMyDreamsButton();
        
        // Verify new tabs opened
        homePage.verifyNewTabsOpened();
    }
}
