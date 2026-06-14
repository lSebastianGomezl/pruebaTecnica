import net.serenitybdd.annotations.Managed;
import org.openqa.selenium.WebDriver;

public class Hooks {
    @Managed(driver = "chrome")
    WebDriver hooksDriver;
}
