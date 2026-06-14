package tasks;

import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isEnabled;

public class PayNow implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(TravelBookingPage.PAY_NOW_BUTTON, isEnabled())
                        .forNoMoreThan(5).seconds(),
                Click.on(TravelBookingPage.PAY_NOW_BUTTON)
        );
    }

    public static PayNow now() {
        return Tasks.instrumented(PayNow.class);
    }
}
