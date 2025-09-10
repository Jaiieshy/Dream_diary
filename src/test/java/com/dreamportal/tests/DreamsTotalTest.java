package com.dreamportal.tests;

import com.dreamportal.base.BaseTest;
import com.dreamportal.models.DreamEntry;
import com.dreamportal.models.DreamStats;
import com.dreamportal.pages.DreamsDiaryPage;
import com.dreamportal.pages.DreamsTotalPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import java.util.List;

@Epic("Dream Portal Automation")
@Feature("Dreams Total/Summary Page")
public class DreamsTotalTest extends BaseTest {
    
    @Test(priority = 1)
    @Story("Dream Statistics Validation")
    @Description("Verify the correct statistics: Good Dreams: 6, Bad Dreams: 4, Total Dreams: 10, Recurring Dreams: 2")
    public void testDreamStatisticsValidation() {
        DreamsTotalPage totalPage = new DreamsTotalPage(driver);
        
        // Navigate to dreams total page
        totalPage.navigateToPage();
        
        // Expected stats based on requirements
        DreamStats expectedStats = new DreamStats(6, 4, 10, 2);
        
        // Validate statistics
        totalPage.validateStats(expectedStats);
        
        takeScreenshot("dreams-total-stats");
    }
    
    @Test(priority = 2)
    @Story("Recurring Dreams Validation")
    @Description("Assert that 'Flying over mountains' and 'Lost in maze' are counted as recurring")
    public void testRecurringDreamsValidation() {
        DreamsDiaryPage diaryPage = new DreamsDiaryPage(driver);
        DreamsTotalPage totalPage = new DreamsTotalPage(driver);
        
        // Get dream entries from diary page
        diaryPage.navigateToPage();
        List<DreamEntry> entries = diaryPage.getDreamEntries();
        List<String> recurringDreams = diaryPage.getRecurringDreams(entries);
        
        // Navigate to total page and validate
        totalPage.navigateToPage();
        totalPage.validateRecurringDreams(recurringDreams);
        
        takeScreenshot("recurring-dreams-validation");
    }
}