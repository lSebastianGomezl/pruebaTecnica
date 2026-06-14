package tasks;

import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class ClickButtonLead implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TravelBookingPage.LOAD_MORE_BUTTON)
        );

    }
    public static ClickButtonLead on() {
        return Tasks.instrumented(ClickButtonLead.class);
    }
}
