package tasks;


import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.annotations.Subject;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Task: ApplyPromoCode
 *
 * Enters the promotional code and clicks the Apply button.
 */
@Subject("applies the promotional code '#promoCode'")
public class ApplyPromoCode implements Task {

    private final String promoCode;

    public ApplyPromoCode(String promoCode) {
        this.promoCode = promoCode;
    }

    public static ApplyPromoCode code(String promoCode) {
        return instrumented(ApplyPromoCode.class, promoCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TravelBookingPage.PROMO_CODE_INPUT),
                Enter.theValue(promoCode)
                     .into(TravelBookingPage.PROMO_CODE_INPUT),
                Click.on(TravelBookingPage.APPLY_PROMO_BUTTON)
        );
    }
}
