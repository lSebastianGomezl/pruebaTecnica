package tasks;


import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;


import java.time.LocalDate;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class EnterSearchCriteria implements Task {

    private final String departureDate;
    private final String returnDate;
    private final int    adults;
    private final int    children;


    public EnterSearchCriteria(String departureDate, String returnDate,
                                int adults, int children) {
        this.departureDate = departureDate;
        this.returnDate    = returnDate;
        this.adults        = adults;
        this.children      = children;
    }

    public static EnterSearchCriteria with(String departureDate, String returnDate,
                                            int adults, int children) {
        return instrumented(EnterSearchCriteria.class,
                departureDate, returnDate, adults, children);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(TravelBookingPage.DEPARTURE_DATE_INPUT),
                SelectDate.from(departureDate));

        actor.attemptsTo(
                Click.on(TravelBookingPage.RETURN_DATE_INPUT),
                WaitUntil.the(TravelBookingPage.MONTH_YEAR, isVisible())
                        .forNoMoreThan(10).seconds(),
                SelectDate.from(returnDate)
        );

        actor.attemptsTo(
                WaitUntil.the(TravelBookingPage.ADULTS_LABEL, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(TravelBookingPage.ADULTS_LABEL),
                Click.on(
                        TravelBookingPage.DROPDOWN_OPTION.of(
                                String.valueOf(adults)
                        )
                ),

                Click.on(TravelBookingPage.CHILDREN_DROPDOWN),
                Click.on(
                        TravelBookingPage.CHILD_OPTION.of(
                                String.valueOf(children)
                        )
                )
        );


    }
}
