package com.theparida.tests;

import com.theparida.core.BaseTest;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;

public class NavigationTest extends BaseTest {
    @DataProvider(name = "pages")
    public Object[][] pages() { return new Object[][] {
        {"index.html", "THE PARIDA", "Ideas into enterprise."},
        {"billing.html", "Billing Software", "Billing & Business Software"},
        {"careers.html", "Careers", "Careers at The Parida"},
        {"growth-roadmap.html", "Growth Roadmap", "Our Growth Roadmap"},
        {"invest.html", "Investment", "Investment"},
        {"emi-calculator.html", "EMI Calculator", "EMI Calculator"}
    }; }

    @Test(dataProvider = "pages")
    public void pagesHaveTitleHeadingLogoAndCurrentNavigation(String path, String title, String heading) {
        open(path);
        Assert.assertTrue(driver.getTitle().contains(title), "Unexpected title: " + driver.getTitle());
        Assert.assertTrue(visible(By.tagName("h1")).getText().contains(heading));
        for (Object[] route : destinations()) {
            Assert.assertEquals(driver.findElements(By.cssSelector("#navlinks a[href='" + route[1] + "']")).size(), 1, route[0].toString());
        }
        for (String pathPart : List.of("/realestate/", "/smart-system/", "/logistics-software/")) {
            Assert.assertEquals(driver.findElements(By.cssSelector(".products-nav a[href='" + pathPart + "']")).size(), 1, pathPart);
        }
        WebElement logo = driver.findElement(By.cssSelector("header img"));
        Assert.assertTrue(logo.isDisplayed());
        Assert.assertTrue(Boolean.TRUE.equals(js("return arguments[0].complete && arguments[0].naturalWidth>0", logo)), "Logo failed to load");
    }

    @DataProvider(name = "destinations")
    public Object[][] destinations() { return new Object[][] {
        {"Home", "index.html#home"}, {"Our Ventures", "index.html#ventures"},
        {"About", "index.html#about"}, {"Our Approach", "index.html#approach"},
        {"Growth Roadmap", "growth-roadmap.html"}, {"Billing Software", "billing.html"},
        {"Investment", "invest.html"}, {"Careers", "careers.html"}, {"Contact", "index.html#contact"}
    }; }
    @Test(dataProvider = "destinations")
    public void navigationOpensExpectedDestinationAndMarksItActive(String label, String destination) {
        open("index.html");
        if (label.equals("Billing Software") || label.equals("Investment")) {
            click(By.cssSelector(".products-nav summary"));
        }
        click(By.cssSelector("#navlinks a[href='" + destination + "']"));
        String canonical = destination.replace("index.html", "").replace(".html", "");
        wait.until(d -> d.getCurrentUrl().endsWith("/" + canonical));
        wait.until(d -> {
            List<WebElement> active = d.findElements(By.cssSelector("#navlinks a[aria-current='page']"));
            return active.size() == 1 && label.equals(active.get(0).getDomProperty("textContent").trim());
        });
    }

    @Test(dataProvider = "pages")
    public void narrowScreenMenuOpensAndCloses(String path, String title, String heading) {
        driver.manage().window().setSize(new Dimension(390, 844));
        open(path);
        wait.until(ExpectedConditions.titleContains(title));
        Assert.assertEquals(((Number) js("return innerWidth")).intValue(), 390);
        By button = By.id("menuBtn");
        By link = By.cssSelector("#navlinks a[href='index.html#home']");
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(button));
        Assert.assertEquals(toggle.getDomAttribute("aria-expanded"), "false");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(link));
        click(button);
        wait.until(ExpectedConditions.attributeToBe(button, "aria-expanded", "true"));
        wait.until(ExpectedConditions.elementToBeClickable(link));
        click(button);
        wait.until(ExpectedConditions.attributeToBe(button, "aria-expanded", "false"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(link));
        Assert.assertTrue(Boolean.TRUE.equals(js("return document.documentElement.scrollWidth <= innerWidth+1")), "Horizontal overflow at 390px");
    }
}
