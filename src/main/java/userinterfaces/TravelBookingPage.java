package userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * TravelBookingPage – Page Object (Locators)
 *
 * Contains all element locators for the demo.testim.io travel booking site.
 * Targets are used by Interactions and Tasks in the ScreenPlay pattern.
 *
 * Naming convention: SECTION_ELEMENT_TYPE
 */
public class TravelBookingPage extends PageObject {

    // ── Home / Search Section ─────────────────────────────────

    public static final Target DEPARTURE_DATE_INPUT = Target
            .the("departure date input")
            .located(By.cssSelector("input[placeholder='Departure date'], input[name='departureDate'], [data-testid='departure-date']"));

    public static final Target RETURN_DATE_INPUT = Target
            .the("return date input")
            .located(By.cssSelector("input[placeholder='Return date'], input[name='returnDate'], [data-testid='return-date']"));

    public static final Target ADULTS_INPUT = Target
            .the("adults quantity input")
            .located(By.cssSelector("input[name='adults'], [data-testid='adults-input'], input[placeholder='Adults']"));

    public static final Target CHILDREN_INPUT = Target
            .the("children quantity input")
            .located(By.cssSelector("input[name='children'], [data-testid='children-input'], input[placeholder='Children']"));

    public static final Target SELECT_DESTINATION_BUTTON = Target
            .the("SELECT DESTINATION button")
            .located(By.xpath("//button[normalize-space(text())='SELECT DESTINATION' or contains(@class,'select-destination')]"));

    // ── Destinations List Section ─────────────────────────────

    public static final Target LOAD_MORE_BUTTON = Target
            .the("LOAD MORE button")
            .located(By.xpath("//button[normalize-space(text())='LOAD MORE' or contains(@class,'load-more')]"));

    public static final Target PRICE_FILTER_SLIDER = Target
            .the("price filter slider")
            .located(By.cssSelector("input[type='range'], .price-slider, [data-testid='price-filter']"));

    public static final Target PRICE_FILTER_MAX_INPUT = Target
            .the("price filter max input")
            .located(By.cssSelector(".price-range input:last-child, input[name='maxPrice'], [data-testid='max-price']"));

    public static final Target DESTINATION_CARD = Target
            .the("destination card")
            .locatedBy(".destination-card, .card, [data-testid='destination-card']");

    // ── Booking Form Section ──────────────────────────────────

    public static final Target NAME_INPUT = Target
            .the("name input")
            .located(By.cssSelector("input[name='name'], input[placeholder='Name'], [data-testid='name-input']"));

    public static final Target EMAIL_INPUT = Target
            .the("email address input")
            .located(By.cssSelector("input[name='email'], input[type='email'], [data-testid='email-input']"));

    public static final Target SSN_INPUT = Target
            .the("social security number input")
            .located(By.cssSelector("input[name='ssn'], input[name='socialSecurityNumber'], [data-testid='ssn-input']"));

    public static final Target PHONE_INPUT = Target
            .the("phone number input")
            .located(By.cssSelector("input[name='phone'], input[type='tel'], [data-testid='phone-input']"));

    public static final Target FILE_UPLOAD_INPUT = Target
            .the("file upload input")
            .located(By.cssSelector("input[type='file'], [data-testid='file-upload']"));

    public static final Target PROMO_CODE_INPUT = Target
            .the("promo code input")
            .located(By.cssSelector("input[name='promoCode'], input[placeholder*='promo'], [data-testid='promo-input']"));

    public static final Target APPLY_PROMO_BUTTON = Target
            .the("apply promo code button")
            .located(By.xpath("//button[contains(text(),'Apply') or contains(text(),'APPLY') or @data-testid='apply-promo']"));

    public static final Target TERMS_CHECKBOX = Target
            .the("terms and conditions checkbox")
            .located(By.cssSelector("input[type='checkbox'], [data-testid='terms-checkbox']"));

    public static final Target PAY_NOW_BUTTON = Target
            .the("PAY NOW button")
            .located(By.xpath("//button[normalize-space(text())='PAY NOW' or contains(@class,'pay-now') or @data-testid='pay-now']"));

    // ── Confirmation Section ──────────────────────────────────

    public static final Target BOOKING_CONFIRMATION_MESSAGE = Target
            .the("booking confirmation message")
            .located(By.xpath(
                "//*[contains(text(),'Destination Booked') or @data-testid='booking-confirmation']"));

    // ── Validation Messages ───────────────────────────────────

    public static final Target VALIDATION_ERROR_MESSAGE = Target
            .the("validation error message")
            .locatedBy(".error-message, .validation-error, [data-testid='error-msg']");

    public static final Target PROMO_ERROR_MESSAGE = Target
            .the("promo code error message")
            .locatedBy(".promo-error, [data-testid='promo-error']");
}
