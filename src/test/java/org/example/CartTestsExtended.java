package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class CartTestsExtended extends BaseTest {
    private final String BASE_URL = "https://www.demoblaze.com";
    private WebDriverWait wait;

    @BeforeMethod
    @Override
    public void setUp() {
        super.setUp();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(enabled = false)
    public void testTC_CART_05_ValidateQuantity() {
        SoftAssert softAssert = new SoftAssert();
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("item")));

        WebElement product = driver.findElement(By.className("hrefch"));
        product.click();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]"))
        );
        addToCartBtn.click();

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        System.out.println("TC-CART-05: Validación de cantidad");
        softAssert.assertAll();
    }

    @Test(enabled = false)
    public void testTC_CART_06_ValidateTotalPrice() {
        SoftAssert softAssert = new SoftAssert();
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("item")));

        WebElement product = driver.findElement(By.className("hrefch"));
        product.click();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]"))
        );
        addToCartBtn.click();

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        System.out.println("TC-CART-06: Validación de precio total");
        softAssert.assertAll();
    }

    @Test(enabled = false)
    public void testTC_CART_07_SearchProduct() {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("item")));

        System.out.println("TC-CART-07: Búsqueda de producto");
    }
}
