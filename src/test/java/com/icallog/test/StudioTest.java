package com.icallog.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class StudioTest extends BaseTest {

    @Test(priority = 1)
    public void testHomePageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        System.out.println("Page Title: " + driver.getTitle());
        Assert.assertTrue(driver.getCurrentUrl().contains("icallog-studio.netlify.app"));
    }

    @Test(priority = 2)
    public void testEmptyPromptValidation() {
        WebElement promptBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector("textarea, input[type='text']"))
        );
        promptBox.clear();
        WebElement generateBtn = driver.findElement(
            By.xpath("//button[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'generate')]")
        );
        generateBtn.click();

        boolean hasError = driver.getPageSource().toLowerCase().contains("please enter");
        Assert.assertTrue(hasError, "Expected validation warning on empty prompt!");
    }

    @Test(priority = 3)
    public void testCanvasInteraction() {
        List<WebElement> canvases = driver.findElements(By.tagName("canvas"));
        if (!canvases.isEmpty()) {
            WebElement canvas = canvases.get(0);
            Assert.assertTrue(canvas.getSize().getWidth() > 0, "Canvas width must be > 0");
            new Actions(driver).clickAndHold(canvas).moveByOffset(80, 30).release().perform();
        }
    }
}
