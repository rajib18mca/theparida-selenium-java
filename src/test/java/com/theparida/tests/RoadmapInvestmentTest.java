package com.theparida.tests;

import com.theparida.core.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class RoadmapInvestmentTest extends ContentTestBase {
    private By progressButton(String key) {
        return key.equals("foundation") ? By.cssSelector("[data-progress='foundation']")
            : By.xpath("//article[.//h3[contains(.,'Lathe Workshop')]]//button[contains(@class,'progress-details-btn')]");
    }
    @DataProvider(name = "progress")
    public Object[][] progress() { return new Object[][] {
        {"foundation", "Local business operations", "partnership"},
        {"lathe", "Lathe Workshop & Automobile Refurbishment and Resale", "partnership"}
    }; }
    @Test(dataProvider = "progress")
    public void progressDetailsAndOpportunityLink(String key, String title, String topic) {
        open("growth-roadmap.html"); click(progressButton(key));
        Assert.assertEquals(visible(By.id("progressModalTitle")).getText(), title);
        if (key.equals("foundation")) {
            Assert.assertTrue(driver.findElements(By.cssSelector("#progressModalList li")).size() >= 3);
        } else {
            Assert.assertTrue(visible(By.id("progressModalList")).getText().contains("Land acquired"));
        }
        click(By.id("modalOpportunity")); wait.until(ExpectedConditions.urlContains("topic=" + topic));
        String selected = new Select(visible(By.id("topic"))).getFirstSelectedOption().getAttribute("data-topic");
        Assert.assertEquals(selected, topic);
    }
    @Test
    public void progressPopupCanBeCancelled() {
        open("growth-roadmap.html"); click(progressButton("lathe")); click(By.id("progressCancel"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("progressBackdrop")));
        Assert.assertEquals(driver.findElement(By.id("progressBackdrop")).getAttribute("aria-hidden"), "true");
    }
    @Test
    public void investmentContentImagesAndSessionLink() {
        open("invest.html");
        Assert.assertEquals(driver.findElements(By.cssSelector(".pattern-card img")).size(), 6);
        for (WebElement image : driver.findElements(By.cssSelector(".pattern-card img"))) {
            js("arguments[0].scrollIntoView({block:'center',behavior:'instant'})", image);
            wait.until(d -> Boolean.TRUE.equals(js("return arguments[0].complete && arguments[0].naturalWidth>0", image)));
        }
        Assert.assertTrue(driver.findElement(By.id("disclaimer-title")).getText().contains("disclaimer"));
        click(By.cssSelector("a[href='index.html?topic=investment#contact']"));
        Assert.assertEquals(new Select(visible(By.id("topic"))).getFirstSelectedOption().getText(), "Investment session");
    }
}
