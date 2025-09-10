package com.dreamportal.tests;

import com.dreamportal.base.BaseTest;
import com.dreamportal.models.DreamEntry;
import com.dreamportal.models.DreamStats;
import com.dreamportal.pages.DreamsDiaryPage;
import com.dreamportal.pages.DreamsTotalPage;
import com.dreamportal.pages.HomePage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Epic("Dream Portal Automation")
@Feature("End-to-End Integration Tests")
public class IntegrationTest extends BaseTest {
    
    @Test(priority = 1)
    @Story("Complete User Journey")
    @Description("Test complete user journey from home page through all functionalities")
    public void testCompleteUserJourney() {
        HomePage homePage = new HomePage(driver);
        DreamsDiaryPage diaryPage = new DreamsDiaryPage(driver);
        DreamsTotalPage totalPage = new DreamsTotalPage(driver);
        
        // Step 1: Start from home page
        navigateToPage("");
        homePage.verifyLoadingAnimation();
        homePage.verifyMainContentVisible();
        takeScreenshot("home-page-loaded");
        
        // Step 2: Navigate to dreams diary
        diaryPage.navigateToPage();
        List<DreamEntry> entries = diaryPage.validateDreamEntries();
        List<String> recurringDreams = diaryPage.getRecurringDreams(entries);
        takeScreenshot("diary-page-validated");
        
        // Step 3: Navigate to dreams total
        totalPage.navigateToPage();
        DreamStats expectedStats = new DreamStats(6, 4, 10, 2);
        totalPage.validateStats(expectedStats);
        totalPage.validateRecurringDreams(recurringDreams);
        takeScreenshot("total-page-validated");
        
        // Step 4: Verify data consistency
        Assert.assertEquals(entries.size(), 10, "Diary should have 10 entries");
        Assert.assertEquals(recurringDreams.size(), 2, "Should have 2 recurring dreams");
        
        System.out.println("✓ Complete user journey test passed successfully");
    }
    
    @Test(priority = 2)
    @Story("Data Consistency Validation")
    @Description("Verify data consistency between diary and total pages")
    public void testDataConsistency() {
        DreamsDiaryPage diaryPage = new DreamsDiaryPage(driver);
        DreamsTotalPage totalPage = new DreamsTotalPage(driver);
        
        // Get data from diary page
        diaryPage.navigateToPage();
        List<DreamEntry> entries = diaryPage.getDreamEntries();
        
        // Calculate actual stats from diary data
        long goodCount = entries.stream().filter(e -> "Good".equals(e.getType())).count();
        long badCount = entries.stream().filter(e -> "Bad".equals(e.getType())).count();
        List<String> recurringDreams = diaryPage.getRecurringDreams(entries);
        
        // Verify with total page
        totalPage.navigateToPage();
        DreamStats actualStats = totalPage.extractStats();
        
        // Data consistency checks
        Assert.assertEquals(actualStats.getGoodDreams(), (int)goodCount, 
                           "Good dreams count should match between pages");
        Assert.assertEquals(actualStats.getBadDreams(), (int)badCount, 
                           "Bad dreams count should match between pages");
        Assert.assertEquals(actualStats.getTotalDreams(), entries.size(), 
                           "Total dreams count should match between pages");
        Assert.assertEquals(actualStats.getRecurringDreams(), recurringDreams.size(), 
                           "Recurring dreams count should match between pages");
        
        System.out.println("✓ Data consistency validation passed");
        takeScreenshot("data-consistency-validated");
    }
}