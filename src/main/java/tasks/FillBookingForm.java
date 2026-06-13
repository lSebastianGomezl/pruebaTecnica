package tasks;


import interactions.TravelBookingPage;
import model.BookingData;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.annotations.Subject;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class FillBookingForm implements Task {

    private final BookingData bookingData;

    public FillBookingForm(BookingData bookingData) {
        this.bookingData = bookingData;
    }

    public static FillBookingForm with(BookingData bookingData) {
        return instrumented(FillBookingForm.class, bookingData);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(

                WaitUntil.the(TravelBookingPage.NAME_INPUT, isVisible())
                        .forNoMoreThan(10).seconds(),

                Click.on(TravelBookingPage.NAME_INPUT),
                Enter.theValue(bookingData.getName())
                        .into(TravelBookingPage.NAME_INPUT),

                Click.on(TravelBookingPage.EMAIL_INPUT),
                Enter.theValue(bookingData.getEmail())
                        .into(TravelBookingPage.EMAIL_INPUT),

                Click.on(TravelBookingPage.SSN_INPUT),
                Enter.theValue(bookingData.getSocialSecurityNumber())
                        .into(TravelBookingPage.SSN_INPUT),

                Click.on(TravelBookingPage.PHONE_INPUT),
                Enter.theValue(bookingData.getPhoneNumber())
                        .into(TravelBookingPage.PHONE_INPUT),

                UploadFile.withPath(bookingData.getUploadFilePath())
        );
    }
}
