package com.theparida.tests;

import com.theparida.core.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;

public class EmiCalculatorTest extends BaseTest {
    private void calculate(String amount, String rate, String years) {
        open("emi-calculator.html");
        type("loan-amount", amount);
        type("annual-rate", rate);
        type("loan-tenure", years);
        click(By.cssSelector("#emi-form button[type=submit]"));
    }

    private double rupees(String id) {
        String value = visible(By.id(id)).getText();
        Assert.assertTrue(value.contains("₹"), value);
        return Double.parseDouble(value.replaceAll("[^0-9.-]", ""));
    }

    @Test
    public void interestFreeLoanAndReset() {
        calculate("120000", "0", "1");
        Assert.assertEquals(rupees("monthly-emi"), 10000.0);
        Assert.assertEquals(rupees("emi-interest"), 0.0);
        Assert.assertEquals(rupees("emi-total"), 120000.0);
        click(By.cssSelector("#emi-form button[type=reset]"));
        Assert.assertFalse(driver.findElement(By.id("emi-breakdown")).isDisplayed());
        Assert.assertEquals(visible(By.id("loan-amount")).getDomProperty("value"), "");
    }

    @Test
    public void reducingBalanceAndUnitConversion() {
        calculate("100000", "12", "1");
        double payment = 1000 / (1 - Math.pow(1.01, -12));
        Assert.assertEquals(rupees("monthly-emi"), payment, 0.01);
        Assert.assertEquals(rupees("emi-principal"), 100000.0);
        Assert.assertEquals(rupees("emi-interest"), 12 * payment - 100000, 0.01);
        Assert.assertEquals(rupees("emi-total"), 12 * payment, 0.01);
        new Select(visible(By.id("tenure-unit"))).selectByVisibleText("Months");
        Assert.assertEquals(visible(By.id("loan-tenure")).getDomProperty("value"), "12");
        click(By.cssSelector("#emi-form button[type=submit]"));
        Assert.assertEquals(rupees("monthly-emi"), payment, 0.01);
    }

    @DataProvider
    public Object[][] invalidLoans() {
        return new Object[][] {
            {"0", "10", "1", "loan-amount"}, {"10000", "101", "1", "annual-rate"},
            {"10000", "10", "61", "loan-tenure"}, {"10000", "10", "0.1", "loan-tenure"}
        };
    }

    @Test(dataProvider = "invalidLoans")
    public void invalidInputsHaveNoEstimate(String amount, String rate, String years, String field) {
        calculate(amount, rate, years);
        Assert.assertFalse(valid(field), field);
        Assert.assertFalse(driver.findElement(By.id("emi-breakdown")).isDisplayed());
    }
}
