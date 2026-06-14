package tasks;

import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class SelectDestinationButton implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TravelBookingPage.SELECT_DESTINATION_BUTTON)
        );

    }
    public static SelectDestinationButton on() {
        return Tasks.instrumented(SelectDestinationButton.class);
    }
}
