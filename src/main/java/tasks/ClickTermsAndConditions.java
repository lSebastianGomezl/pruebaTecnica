package tasks;

import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class ClickTermsAndConditions implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TravelBookingPage.TERMS_CHECKBOX)
        );

    }
    public static ClickTermsAndConditions on() {
        return Tasks.instrumented(ClickTermsAndConditions.class);
    }
}
