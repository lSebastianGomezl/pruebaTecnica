package interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.annotations.Subject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class SetPriceFilter implements Interaction {

    private final int maxPrice;

    public SetPriceFilter(int maxPrice) {
        this.maxPrice = maxPrice;
    }

    public static SetPriceFilter toMaximum(int maxPrice) {
        return new SetPriceFilter(maxPrice);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        WebElement slider =
                TravelBookingPage.PRICE_SLIDER.resolveFor(actor);

        WebElement knob =
                TravelBookingPage.PRICE_SLIDER_KNOB.resolveFor(actor);

        int min = 100;
        int max = 1800;

        int width = slider.getSize().getWidth();

        new Actions(driver)
                .clickAndHold(knob)
                .moveByOffset(-(width), 0)
                .release()
                .perform();

        double percentage =
                (double)(maxPrice - min) / (max - min);

        int targetOffset =
                (int)(width * percentage);

        new Actions(driver)
                .clickAndHold(knob)
                .moveByOffset(targetOffset, 0)
                .release()
                .perform();

        String value = driver.findElement(
                By.xpath("//div[contains(@class,'PurpleSlider__innerknob')]")
        ).getAttribute("data-value");

        System.out.println("VALOR FINAL = " + value);
    }

}
