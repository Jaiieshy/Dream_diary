package com.dreamportal.tests;

import com.dreamportal.base.BaseTest;
import com.dreamportal.models.DreamEntry;
import com.dreamportal.pages.DreamsDiaryPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import java.util.List;

@Epic("Dream Portal Automation")
@Feature("Dreams Diary Page")
public class DreamsDiaryTest extends BaseTest {
    
    @Test(priority = 1)
    @Story("Dream Entries Validation")
    @Description("Validate that there are exactly 10 dream entries with correct data")
    public void testDreamEntriesValidation() {
        DreamsDiaryPage diaryPage = new DreamsDiaryPage(driver);
        
        // Navigate to dreams diary page
        diaryPage.navigateToPage();
        
        // Validate dream entries
        List<DreamEntry> entries = diaryPage.validateDreamEntries();
        
        // Store entries in test context for other tests
        System.setProperty("dreamEntries.count", String.valueOf(entries.size()));
        
        takeScreenshot("dreams-diary-validation");
    }
    
    @Test(priority = 2, dependsOnMethods = "testDreamEntriesValidation")
    @Story("Recurring Dreams Identification")
    @Description("Identify recurring dreams from the dream entries")
    public void testRecurringDreamsIdentification() {
        DreamsDiaryPage diaryPage = new DreamsDiaryPage(driver);
        
        // Navigate to dreams diary page
        diaryPage.navigateToPage();
        
        // Get dream entries
        List<DreamEntry> entries = diaryPage.getDreamEntries();
        
        // Identify recurring dreams
        List<String> recurringDreams = diaryPage.getRecurringDreams(entries);
        
        // Store for other tests
        System.setProperty("recurringDreams.count", String.valueOf(recurringDreams.size()));
        
        takeScreenshot("recurring-dreams-identified");
    }
}