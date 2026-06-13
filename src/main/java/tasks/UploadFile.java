package tasks;

import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.annotations.Subject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;
import java.nio.file.Paths;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Interaction: UploadFile
 *
 * Sends the absolute path of a file to an <input type="file"> element.
 * The file is resolved from the test classpath (src/test/resources/files/).
 */
@Subject("uploads file '#fileName'")
public class UploadFile implements Interaction {

    private final String filePath;

    public UploadFile(String filePath) {
        this.filePath = filePath;
    }

    public static UploadFile withPath(String filePath) {
        return Tasks.instrumented(UploadFile.class, filePath);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String absolutePath = resolveFilePath(filePath);

        WebElement input =
                TravelBookingPage.FILE_INPUT.resolveFor(actor);

        input.sendKeys(absolutePath);
    }

    private String resolveFilePath(String fileName) {

        URL resource = getClass()
                .getClassLoader()
                .getResource("files/" + fileName);

        if (resource != null) {
            try {
                return Paths.get(resource.toURI())
                        .toFile()
                        .getAbsolutePath();
            } catch (Exception e) {
                throw new RuntimeException("Error resolving file path", e);
            }
        }

        File direct = new File(fileName);

        if (direct.exists()) {
            return direct.getAbsolutePath();
        }

        throw new RuntimeException("File not found: " + fileName);
    }
}
