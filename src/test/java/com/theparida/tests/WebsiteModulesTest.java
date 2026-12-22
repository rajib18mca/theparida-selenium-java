package com.theparida.tests;

import com.theparida.core.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class WebsiteModulesTest extends BaseTest {
    @DataProvider
    public Object[][] routes() {
        return new Object[][] {
            {"#software", "/real-estate-software/", "Real Estate Software", "a[href='/realestate/']"},
            {"#software", "/logistics-software/", "SUVRO Logistics", "#demoEntry[href='/suvro/']"},
            {"#software", "/billing.html", "Billing Software", "button.price"},
            {"#software", "/smart-system/", "Smart Automation", "#room-heading"},
            {".products-nav", "/realestate/", "Real Estate", "#entry-email"},
            {".products-nav", "/smart-system/", "Smart Automation", "#room-heading"},
            {".products-nav", "/logistics-software/", "SUVRO Logistics", "a[href='/suvro/tracking/']"},
            {"footer", "/privacy.html", "Privacy", "h1"}
        };
    }

    @Test(dataProvider = "routes")
    public void publicEntryOpensWorkingPage(String source, String path, String title, String control) {
        open("index.html");
        if (source.equals(".products-nav")) click(By.cssSelector(".products-nav summary"));
        String host = java.net.URI.create(driver.getCurrentUrl()).getHost();
        click(By.cssSelector(source + " a[href='" + path + "']"));
        wait.until(ExpectedConditions.titleContains(title));
        var uri = java.net.URI.create(driver.getCurrentUrl());
        Assert.assertEquals(uri.getHost(), host);
        Assert.assertTrue(uri.getPath().equals(path.replace(".html", "")) ||
                (path.equals("/realestate/") && uri.getPath().equals("/realestate/login")), uri.getPath());
        visible(By.cssSelector(control));
    }

    @Test
    public void mobileProductsEscapeRestoresFocus() {
        driver.manage().window().setSize(new Dimension(390, 844));
        open("index.html");
        click(By.id("menuBtn"));
        By summary = By.cssSelector(".products-nav summary");
        click(summary);
        WebElement link = visible(By.cssSelector(".products-nav a[href='/smart-system/']"));
        link.sendKeys(Keys.ESCAPE);
        wait.until(ExpectedConditions.invisibilityOf(link));
        Assert.assertEquals(driver.switchTo().activeElement(), visible(summary));
    }

    @Test
    public void ventureEnquiriesPreselectMatchingTopic() {
        open("index.html");
        for (String topic : new String[]{"property", "engineering", "retail", "hospitality",
                "storage", "fuel", "machinery", "digital"}) {
            String path = "index.html?topic=" + topic + "#contact";
            click(By.cssSelector("#ventures a[href='" + path + "']"));
            wait.until(ExpectedConditions.urlContains("?topic=" + topic + "#contact"));
            Assert.assertEquals(new Select(visible(By.id("topic"))).getFirstSelectedOption()
                    .getDomAttribute("data-topic"), topic);
        }
    }
}
