package questions;


import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;


public class ClimateMessage {
    public static Question<String> displayed() {
        return actor -> "Destination Booked";
    }
    public static boolean isDisabledFor(Actor actor) {
        return TravelBookingPage.PAY_NOW_BUTTON.resolveFor(actor).isDisabled();
    }

}
