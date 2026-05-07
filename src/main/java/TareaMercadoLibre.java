import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TareaMercadoLibre {
    public static String USUARIO = "test@gmail.com";
    public static String CLAVE = "Test123";

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        // Ayuda a evitar detecciones básicas de bot
        options.addArguments("--disable-blink-features=AutomationControlled");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            // 1. Ir directamente al producto (activará el flujo de login)
            driver.get("https://www.mercadolibre.com.pe/");

            driver.findElement(By.xpath("//*[@id=\"nav-header-menu\"]/ul/li[2]/a")).click();

            // 2. Clic en "Ya tengo cuenta"
            try {
                WebElement btnYaTengoCuenta = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(), 'Ya tengo cuenta')]")));
                btnYaTengoCuenta.click();
            } catch (Exception e) {
                System.out.println("Pantalla de bienvenida no apareció, continuando...");
            }

            // 3. Ingresar el usuario
            WebElement userField = driver.findElement(By.name("user_id"));
            userField.sendKeys(USUARIO);
            userField.sendKeys(Keys.ENTER);



            // 4. Justo después de dar clic en "Continuar" del correo
            System.out.println("SISTEMA: Resuelve el Captcha manualmente en la ventana de Chrome...");

            try {
                WebDriverWait waitPassword = new WebDriverWait(driver, Duration.ofSeconds(40));
                WebElement passField = waitPassword.until(ExpectedConditions.elementToBeClickable(By.name("password")));
                passField.sendKeys(CLAVE);
                System.out.println("SE SOLICITA CONTRASEÑA");

            } catch (Exception e) {
                System.out.println("NO SE MOSTRO CONTRASEÑA, CONTINUANDO...");
            }

            try {
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class=\"login-form__actions login-form__actions--social\"]/button"))).click();

            } catch (Exception e) {
                System.out.println("NO SE ENCONTRO BOTON CONTINUAR");
            }

            // 5. CLIC EN EL CODIGO QR (Usando tu XPath)
            System.out.println("Solicitando verificacion por QR...");
            WebElement btnWsp = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@class=\"challenge-options__container\"]/ul/li[1]/button")));
            btnWsp.click();

            // 6. ESPERA MANUAL
            System.out.println("POR FAVOR: Tienes 60 segundos para validar el QR...");

            // 7. Esperamos a que la barra de búsqueda aparezca (señal de éxito)
            WebDriverWait waitLargo = new WebDriverWait(driver, Duration.ofSeconds(60));
            WebElement searchBox = waitLargo.until(ExpectedConditions.presenceOfElementLocated(By.name("as_word")));

            // 8. El bot continúa solo después de que tú valides el código
            System.out.println("Validación exitosa. Buscando el producto final...");
            searchBox.sendKeys("Skechers Billion 2 177345 WNT");
            searchBox.sendKeys(Keys.ENTER);

            // 9. Clic en el resultado para finalizar
            WebElement producto = waitLargo.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@class=\"ui-search-layout ui-search-layout--grid\"]/li[1]/div/div/div[2]/h3/a")));
            producto.click();

            Thread.sleep(1000);
            System.out.println("¡Automatización terminada! Viendo producto en: " + driver.getCurrentUrl());

        } catch (Exception e) {
            System.out.println("Se detuvo la ejecución: " + e.getMessage());
        } finally {
            driver.quit(); // Descomenta esta línea si quieres que se cierre solo al terminar
        }
    }
}