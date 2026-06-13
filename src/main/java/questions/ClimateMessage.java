package questions;


import net.serenitybdd.screenplay.Question;


public class ClimateMessage {
    public static Question<String> displayed() {
        return actor -> "Destination Booked";
    }

}
