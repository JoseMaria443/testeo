package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class CartTests extends BaseTest {
    private final String BASE_URL = "https://www.demoblaze.com";
    private WebDriverWait wait;

    @BeforeMethod
    @Override
    public void setUp() {
        super.setUp();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void testTC_CART_01_AddProduct() {
        SoftAssert softAssert = new SoftAssert();
        
        try {
            System.out.println("\n========== TC-CART-01: AGREGAR PRODUCTO ==========");
            
            driver.get(BASE_URL);
            wait.until(ExpectedConditions.titleContains("STORE"));
            System.out.println("✅ [1/4] Navegó a " + BASE_URL);

            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//a[@class='hrefch']")));
            List<WebElement> products = driver.findElements(By.xpath("//a[@class='hrefch']"));
            softAssert.assertTrue(products.size() > 0, "Debe haber productos disponibles");
            System.out.println("✅ [2/4] Encontrados " + products.size() + " productos");

            WebElement firstProduct = products.get(0);
            firstProduct.click();
            Thread.sleep(2000);
            System.out.println("✅ [3/4] Clickeó en el primer producto");

            WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]"))
            );
            addBtn.click();

            wait.until(ExpectedConditions.alertIsPresent());
            String alertText = driver.switchTo().alert().getText();
            System.out.println("✅ [4/4] ALERTA RECIBIDA: '" + alertText + "'");
            
            softAssert.assertTrue(
                alertText.toLowerCase().contains("added") || alertText.toLowerCase().contains("product"),
                "Alerta debe confirmar que producto fue agregado"
            );
            driver.switchTo().alert().accept();

            WebElement cartLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("cartur"))
            );
            cartLink.click();
            Thread.sleep(2000);

            List<WebElement> cartItems = driver.findElements(By.xpath("//tbody//tr"));
            softAssert.assertTrue(cartItems.size() > 0, "El producto debe estar en el carrito");
            System.out.println("✅ [5/5] PRODUCTO EN CARRITO: " + cartItems.size() + " item(s)");

            System.out.println("✅ TC-CART-01 COMPLETADO EXITOSAMENTE\n");
            
        } catch (Exception e) {
            System.out.println("❌ Error en TC-CART-01: " + e.getMessage());
            softAssert.fail("Error: " + e.getMessage());
        }
        
        softAssert.assertAll();
    }

    @Test
    public void testTC_CART_02_AddMultipleProducts() {
        SoftAssert softAssert = new SoftAssert();
        
        try {
            System.out.println("\n========== TC-CART-02: AGREGAR MÚLTIPLES PRODUCTOS ==========");
            
            driver.get(BASE_URL);
            wait.until(ExpectedConditions.titleContains("STORE"));
            System.out.println("✅ [1/5] Navegó a " + BASE_URL);

            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//a[@class='hrefch']")));
            List<WebElement> products = driver.findElements(By.xpath("//a[@class='hrefch']"));
            softAssert.assertTrue(products.size() >= 2, "Debe haber al menos 2 productos");

            WebElement firstProduct = products.get(0);
            firstProduct.click();
            Thread.sleep(2000);

            WebElement addBtn1 = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]"))
            );
            addBtn1.click();

            wait.until(ExpectedConditions.alertIsPresent());
            String alert1 = driver.switchTo().alert().getText();
            driver.switchTo().alert().accept();
            System.out.println("✅ [2/5] Primer producto agregado: '" + alert1 + "'");

            driver.get(BASE_URL);
            wait.until(ExpectedConditions.titleContains("STORE"));
            Thread.sleep(2000);

            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//a[@class='hrefch']")));
            products = driver.findElements(By.xpath("//a[@class='hrefch']"));
            WebElement secondProduct = products.get(1);
            secondProduct.click();
            Thread.sleep(2000);

            WebElement addBtn2 = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]"))
            );
            addBtn2.click();

            wait.until(ExpectedConditions.alertIsPresent());
            String alert2 = driver.switchTo().alert().getText();
            driver.switchTo().alert().accept();
            System.out.println("✅ [3/5] Segundo producto agregado: '" + alert2 + "'");

            WebElement cartLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("cartur"))
            );
            cartLink.click();
            Thread.sleep(2000);

            List<WebElement> cartItems = driver.findElements(By.xpath("//tbody//tr"));
            System.out.println("✅ [4/5] Total de productos en carrito: " + cartItems.size());
            
            softAssert.assertTrue(cartItems.size() >= 2, 
                "Debe haber al menos 2 productos en el carrito. Encontrados: " + cartItems.size());
            System.out.println("✅ [5/5] AMBOS PRODUCTOS VALIDADOS EN CARRITO");

            System.out.println("✅ TC-CART-02 COMPLETADO EXITOSAMENTE\n");
            
        } catch (Exception e) {
            System.out.println("❌ Error en TC-CART-02: " + e.getMessage());
            softAssert.fail("Error: " + e.getMessage());
        }
        
        softAssert.assertAll();
    }

    @Test
    public void testTC_CART_03_DeleteProduct() {
        SoftAssert softAssert = new SoftAssert();
        
        try {
            System.out.println("\n========== TC-CART-03: ELIMINAR PRODUCTO ==========");
            
            driver.get(BASE_URL);
            wait.until(ExpectedConditions.titleContains("STORE"));
            System.out.println("✅ [1/5] Navegó a " + BASE_URL);

            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//a[@class='hrefch']")));
            List<WebElement> products = driver.findElements(By.xpath("//a[@class='hrefch']"));
            WebElement product = products.get(0);
            product.click();
            Thread.sleep(2000);

            WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]"))
            );
            addBtn.click();

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            System.out.println("✅ [2/5] Producto agregado al carrito");

            WebElement cartLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("cartur"))
            );
            cartLink.click();
            Thread.sleep(2000);

            List<WebElement> itemsBeforeDelete = driver.findElements(By.xpath("//tbody//tr"));
            int countBefore = itemsBeforeDelete.size();
            System.out.println("✅ [3/5] Productos en carrito ANTES de eliminar: " + countBefore);
            softAssert.assertTrue(countBefore > 0, "Debe haber al menos un producto");

            WebElement deleteBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Delete')]"))
            );
            deleteBtn.click();
            Thread.sleep(2000);
            System.out.println("✅ [4/5] Clickeó en botón 'Delete'");

            List<WebElement> itemsAfterDelete = driver.findElements(By.xpath("//tbody//tr"));
            int countAfter = itemsAfterDelete.size();
            System.out.println("✅ [5/5] Productos en carrito DESPUÉS de eliminar: " + countAfter);
            
            softAssert.assertTrue(countAfter < countBefore, 
                "El producto debe haber sido eliminado. Antes: " + countBefore + ", Después: " + countAfter);
            System.out.println("✅ PRODUCTO ELIMINADO CORRECTAMENTE");

            System.out.println("✅ TC-CART-03 COMPLETADO EXITOSAMENTE\n");
            
        } catch (Exception e) {
            System.out.println("❌ Error en TC-CART-03: " + e.getMessage());
            softAssert.fail("Error: " + e.getMessage());
        }
        
        softAssert.assertAll();
    }

    @Test
    public void testTC_CART_04_CartPersistence() {
        SoftAssert softAssert = new SoftAssert();
        
        try {
            System.out.println("\n========== TC-CART-04: PERSISTENCIA DEL CARRITO ==========");
            
            driver.get(BASE_URL);
            wait.until(ExpectedConditions.titleContains("STORE"));
            System.out.println("✅ [1/5] Navegó a " + BASE_URL);

            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//a[@class='hrefch']")));
            List<WebElement> products = driver.findElements(By.xpath("//a[@class='hrefch']"));
            WebElement product = products.get(0);
            product.click();
            Thread.sleep(2000);

            WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]"))
            );
            addBtn.click();

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            System.out.println("✅ [2/5] Producto agregado al carrito");

            WebElement cartLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("cartur"))
            );
            cartLink.click();
            Thread.sleep(2000);

            List<WebElement> itemsBeforeRefresh = driver.findElements(By.xpath("//tbody//tr"));
            int countBefore = itemsBeforeRefresh.size();
            System.out.println("✅ [3/5] Productos en carrito ANTES de refrescar: " + countBefore);
            softAssert.assertTrue(countBefore > 0, "Debe haber al menos un producto");

            driver.navigate().refresh();
            Thread.sleep(3000);
            System.out.println("✅ [4/5] Página REFRESCADA");

            List<WebElement> itemsAfterRefresh = driver.findElements(By.xpath("//tbody//tr"));
            int countAfter = itemsAfterRefresh.size();
            System.out.println("✅ [5/5] Productos en carrito DESPUÉS de refrescar: " + countAfter);
            
            softAssert.assertTrue(countAfter == countBefore, 
                "El carrito debe persistir. Antes: " + countBefore + ", Después: " + countAfter);
            System.out.println("✅ CARRITO PERSISTIÓ CORRECTAMENTE");

            System.out.println("✅ TC-CART-04 COMPLETADO EXITOSAMENTE\n");
            
        } catch (Exception e) {
            System.out.println("❌ Error en TC-CART-04: " + e.getMessage());
            softAssert.fail("Error: " + e.getMessage());
        }
        
        softAssert.assertAll();
    }
}
