import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class SaucedemoSuccessCheckout {

    @Test
    public void test_success_checkout() {

        // Set lokasi geckodriver (driver/geckodriver)
        System.setProperty("webdriver.gecko.driver", System.getProperty("user.dir") + "/driver/geckodriver");
        WebDriver driver = new FirefoxDriver();

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.manage().window().maximize();

            // 1. Buka web https://www.saucedemo.com/
            driver.get("https://www.saucedemo.com/");

            // 2. Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Verifikasi sudah di halaman product/inventory
            WebElement product = driver.findElement(By.xpath("//*[@id='inventory_container']/div/div[1]/div[2]"));
            Assert.assertTrue(product.isDisplayed(), "Element ga muncul, sepertinya gagal Login!");

            // 3. Pilih produk Sauce Labs Backpack -> klik Add to Cart
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

            // 4. Klik icon keranjang di kanan atas
            driver.findElement(By.id("shopping_cart_container")).click();

            // 5. Klik Checkout
            driver.findElement(By.id("checkout")).click();

            // 6. Isi form Your Information
            driver.findElement(By.id("first-name")).sendKeys("Adimas");
            driver.findElement(By.id("last-name")).sendKeys("Sutrisno");
            driver.findElement(By.id("postal-code")).sendKeys("12345");

            // 7. Klik Continue
            driver.findElement(By.id("continue")).click();

            // 8. Klik Finish
            driver.findElement(By.id("finish")).click();

            // 9. Verify (Assert) "Thank you for your order!" muncul
            WebElement successMessage = driver.findElement(By.xpath("//*[text()='Thank you for your order!']"));
            Assert.assertTrue(successMessage.isDisplayed(), "Pesan sukses tidak tampil/checkout gagal!");

        } finally {
            // Tutup browser
            driver.quit();
        }
    }
}
