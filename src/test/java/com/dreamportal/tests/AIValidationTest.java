package com.dreamportal.tests;

import com.dreamportal.base.BaseTest;
import com.dreamportal.models.DreamEntry;
import com.dreamportal.pages.DreamsDiaryPage;
import com.dreamportal.utils.AIValidator;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Epic("Dream Portal Automation")
@Feature("AI-Based Validation")
public class AIValidationTest extends BaseTest {
    
    @Test(priority = 1)
    @Story("AI Dream Classification")
    @Description("Use AI to classify dream names and compare with table data")
    public void testAIDreamClassification() {
        DreamsDiaryPage diaryPage = new DreamsDiaryPage(driver);
        
        // Get OpenAI API key from system property or environment
        String apiKey = System.getProperty("openai.api.key", System.getenv("OPENAI_API_KEY"));
        AIValidator aiValidator = new AIValidator(apiKey);
        
        // Navigate to dreams diary page
        diaryPage.navigateToPage();
        
        // Get dream entries
        List<DreamEntry> entries = diaryPage.getDreamEntries();
        
        int correctClassifications = 0;
        int totalEntries = Math.min(entries.size(), 5); // Test first 5 for performance
        
        System.out.println("Starting AI classification validation...");
        
        for (int i = 0; i < totalEntries; i++) {
            DreamEntry entry = entries.get(i);
            boolean isCorrect = aiValidator.validateDreamClassification(entry.getName(), entry.getType());
            
            if (isCorrect) {
                correctClassifications++;
            }
        }
        
        double accuracy = (double) correctClassifications / totalEntries;
        System.out.printf("AI Classification Accuracy: %.1f%% (%d/%d correct)%n", 
                         accuracy * 100, correctClassifications, totalEntries);
        
        // Expect at least 60% accuracy (allowing for subjective interpretations)
        Assert.assertTrue(accuracy >= 0.6, 
                         String.format("AI accuracy should be at least 60%%, but was %.1f%%", accuracy * 100));
        
        takeScreenshot("ai-validation-completed");
    }
    
    @Test(priority = 2)
    @Story("Specific Dream Classification Tests")
    @Description("Test specific dream classifications mentioned in requirements")
    public void testSpecificDreamClassifications() {
        String apiKey = System.getProperty("openai.api.key", System.getenv("OPENAI_API_KEY"));
        AIValidator aiValidator = new AIValidator(apiKey);
        
        // Test specific examples from requirements
        String monsterChase = aiValidator.classifyDream("Monster chase");
        System.out.println("Monster chase classified as: " + monsterChase);
        
        // Verify it's classified as "Bad" (as expected)
        Assert.assertEquals(monsterChase, "Bad", "Monster chase should be classified as Bad");
        
        // Test a few more examples
        String flyingDream = aiValidator.classifyDream("Flying over mountains");
        System.out.println("Flying over mountains classified as: " + flyingDream);
        Assert.assertEquals(flyingDream, "Good", "Flying over mountains should be classified as Good");
        
        String lostMaze = aiValidator.classifyDream("Lost in maze");
        System.out.println("Lost in maze classified as: " + lostMaze);
        Assert.assertEquals(lostMaze, "Bad", "Lost in maze should be classified as Bad");
        
        takeScreenshot("specific-classifications");
    }
}