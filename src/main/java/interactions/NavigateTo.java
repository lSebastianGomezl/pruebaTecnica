package interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;



public class NavigateTo implements Interaction {

    private static final String BASE_URL = "https://demo.testim.io/";


    public NavigateTo() {}

    public static NavigateTo theTravelBookingSite() {

        return instrumented(NavigateTo.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(BASE_URL));
    }
}
