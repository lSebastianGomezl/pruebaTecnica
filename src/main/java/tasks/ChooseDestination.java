package tasks;


import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;


public class ChooseDestination implements Task {

    private final String destinationName;

    public ChooseDestination(String destinationName) {
        this.destinationName = destinationName;
    }

    public static ChooseDestination named(String destinationName) {
        return instrumented(ChooseDestination.class, destinationName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TravelBookingPage.BOOK_BUTTON(destinationName))
        );
    }
}
