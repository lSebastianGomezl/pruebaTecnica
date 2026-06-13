package interactions;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;


public class TravelBookingPage extends PageObject {

// ── Home / Search Section ─────────────────────────────────

    // Busca el input anclado a la etiqueta "Departure date"
    public static final Target DEPARTURE_DATE_INPUT = Target
            .the("Departure date")
            .locatedBy("//label[normalize-space()='Departing']/preceding-sibling::input");

    // Busca el input anclado a la etiqueta "Return date"
    public static final Target RETURN_DATE_INPUT = Target
            .the("return date input")
            .located(By.xpath("//label[normalize-space()='Returning']/preceding-sibling::input"));

    public static final Target ADULTS_LABEL =
            Target.the("Adults label")
                    .locatedBy("//input[@role='input' and @readonly and contains(@value,'Adults')]");

    public static final Target CHILDREN_DROPDOWN =
            Target.the("Children dropdown")
                    .locatedBy("//input[@value='Children (0-7)']");

    public static final Target DROPDOWN_OPTION =
            Target.the("Dropdown option {0}")
                    .locatedBy("//li[normalize-space()='{0}']");

    public static final Target CHILD_OPTION =
            Target.the("Child option {0}")
                    .locatedBy("(//ul[contains(@class,'theme__values')]//li[normalize-space()='{0}'])[last()]");

    // Selecciona el botón por su texto exacto, ignorando mayúsculas/minúsculas o espacios
    public static final Target SELECT_DESTINATION_BUTTON = Target
            .the("SELECT DESTINATION button")
            .located(By.xpath("//button[normalize-space()='Select Destination']"));

    public static final Target PREVIOUS_MONTH =
            Target.the("Previous month")
                    .locatedBy("//button[@id='left']");

    public static final Target NEXT_MONTH =
            Target.the("Next month")
                    .locatedBy("//button[@id='right']");

    public static final Target MONTH_YEAR =
            Target.the("Current month and year")
                    .locatedBy("//div[@data-react-toolbox='month']//span[contains(@class,'theme__title')]");
    public static final Target YEAR_OPTION =
            Target.the("Year {0}")
                    .locatedBy("//li[@id='{0}']");

    public static final Target DAY_OPTION =
            Target.the("Day {0}")
                    .locatedBy("//div[@data-react-toolbox='day' and not(contains(@class,'theme__disabled'))]//span[.='{0}']");

    public static final Target DAY =
            Target.the("Day {0}")
                    .locatedBy("//div[@data-react-toolbox='day' and not(contains(@class,'theme__disabled'))]//span[text()='{0}']");

    public static final Target CALENDAR_YEAR =
            Target.the("Calendar year")
                    .locatedBy("//span[@id='years']");
    public static final Target YEAR_SELECTOR =
            Target.the("Year selector")
                    .locatedBy("//span[@id='years']");

    public static final Target OK_BUTTON =
            Target.the("OK button")
                    .locatedBy("//button[@data-react-toolbox='button' and contains(.,'Ok')]");
    // ── Destinations List Section ─────────────────────────────

    // En Testim Demo, el botón para ver más destinos abajo dice "Next" en su estructura real
    public static final Target LOAD_MORE_BUTTON =
            Target.the("Load more button")
                    .locatedBy("//button[normalize-space()='Load more']");

    // Apunta al control deslizante tipo range dentro del componente de precio
    public static final Target PRICE_SLIDER =
            Target.the("Price slider")
                    .locatedBy("//div[contains(@class,'PurpleSlider__container')]");

    public static final Target PRICE_SLIDER_KNOB =
            Target.the("Price slider knob")
                    .locatedBy("//div[contains(@class,'PurpleSlider__knob')]");

    // Campo de precio máximo (en Testim se controla con el mismo slider o interactuando con las tarjetas)
    public static final Target PRICE_FILTER_MAX_INPUT = Target
            .the("price filter max input")
            .located(By.cssSelector(".theme__slider___3ol9C input[type='range']"));

    // Selecciona los botones de las tarjetas de destino buscando el contenedor padre de la tarjeta
    public static final Target DESTINATION_CARD = Target
            .the("destination card")
            .locatedBy("//h3[contains(text(),'Maldives') or contains(text(),'Maldivas')]/ancestor::div[contains(@class,'theme__card___')]//button");

    // ── Booking Form Section ──────────────────────────────────

    // Busca el input del formulario cuya etiqueta de texto sea exactamente "Name"
    public static Target NAME_INPUT =
            Target.the("name input")
                    .located(By.xpath(
                            "//div[contains(@class,'CustomerInfo__input')]" +
                                    "[.//span[contains(text(),'Name')]]//input"
                    ));

    // Busca el input del formulario cuya etiqueta de texto sea exactamente "Email"
    public static final Target EMAIL_INPUT = Target
            .the("email address input")
            .located(By.xpath("//input[@type='email' and @role='input']"));

    // Busca el input del formulario cuya etiqueta de texto sea exactamente "Social Security Number"
    public static Target SSN_INPUT =
            Target.the("social security number input")
                    .located(By.xpath(
                            "//div[contains(@class,'CustomerInfo__input')]" +
                                    "[.//span[contains(text(),'Social Security Number')]]//input"
                    ));

    // Busca el input del formulario cuya etiqueta de texto sea exactamente "Phone"
    public static Target PHONE_INPUT =
            Target.the("phone number input")
                    .located(By.xpath(
                            "//div[contains(@class,'CustomerInfo__input')]" +
                                    "[.//span[contains(text(),'Phone Number')]]//input"
                    ));

    // Localizador nativo para interactuar con la subida de archivos (el tag input real tipo file)
    public static Target FILE_INPUT =
            Target.the("hidden file upload input")
                    .located(By.cssSelector("input[type='file']"));

    // Busca el input del formulario cuya etiqueta de texto sea exactamente "Promo code"
    public static Target PROMO_CODE_INPUT =
            Target.the("promo code input")
                    .located(By.xpath(
                            "//div[contains(@class,'OrderSummary__input')]" +
                                    "[.//span[contains(text(),'promo code')]]//input"
                    ));

    // El botón de aplicar código promocional al lado del input
    public static final Target APPLY_PROMO_BUTTON = Target
            .the("apply promo code button")
            .located(By.xpath("//button[contains(.,'Apply')]"));

    // Localiza el contenedor del checkbox de términos (ya que el input nativo está oculto por diseño)
    public static final Target TERMS_CHECKBOX = Target
            .the("terms and conditions checkbox")
            .located(By.xpath("//div[@data-react-toolbox='check']"));

    // El botón definitivo de Checkout buscando el span interno
    public static final Target PAY_NOW_BUTTON = Target
            .the("PAY NOW button")
            .located(By.xpath("//button[contains(.,'Pay now')]"));

    // ── Confirmation Section ──────────────────────────────────

    // Valida que aparezca el encabezado que contiene el éxito de la reserva
    public static final Target BOOKING_CONFIRMATION_MESSAGE = Target
            .the("booking confirmation message")
            .located(By.xpath("//h2[contains(.,'Awesome') or contains(.,'Booked')]"));

    public static Target CARD_BY_NAME(String name) {
        return Target.the("destination card for " + name)
                .located(By.xpath("//div[@data-react-toolbox='card' and .//h5[contains(normalize-space(.),'" + name + "')]]"));
    }

    public static Target BOOK_BUTTON(String name) {
        return Target.the("book button inside destination " + name)
                .located(By.xpath("//div[@data-react-toolbox='card' and .//h5[contains(normalize-space(.),'" + name + "')]]//button[contains(.,'Book')]"));
    }


    // ── Validation Messages ───────────────────────────────────

    public static final Target VALIDATION_ERROR_MESSAGE = Target
            .the("validation error message")
            .locatedBy(".error-message, .validation-error, [data-testid='error-msg']");

    public static final Target PROMO_ERROR_MESSAGE = Target
            .the("promo code error message")
            .locatedBy(".promo-error, [data-testid='promo-error']");
    public static final Target CLIMATE_HEADLINE =
            Target.the("climate headline")
                    .located(By.cssSelector("h2.Climate__headline-2___3K6hI"));
}
