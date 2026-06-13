package tasks;


import interactions.NavigateTo;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;


import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenTheTravelSite implements Task {

    public static OpenTheTravelSite home() {
        return instrumented(OpenTheTravelSite.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                NavigateTo.theTravelBookingSite()
        );
    }
}
