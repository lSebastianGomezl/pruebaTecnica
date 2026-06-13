package tasks;


import interactions.SetPriceFilter;
import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.MoveMouse;
import net.serenitybdd.screenplay.annotations.Subject;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Task: FilterByPrice
 *
 * Sets the price range filter so only destinations
 * within the specified maximum price are displayed.
 */
@Subject("filters destinations by maximum price #maxPrice")
public class FilterByPrice implements Task {

    private final int maxPrice;

    public FilterByPrice(int maxPrice) {
        this.maxPrice = maxPrice;
    }

    public static FilterByPrice toMaximum(int maxPrice) {
        return instrumented(FilterByPrice.class, maxPrice);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                SetPriceFilter.toMaximum(maxPrice)
        );
    }
}
