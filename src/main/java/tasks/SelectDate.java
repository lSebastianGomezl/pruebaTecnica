package tasks;

import interactions.TravelBookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.LocalDate;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class SelectDate implements Task {
    private final String date;

    public SelectDate(String date) {
        this.date = date;
    }

    public static SelectDate from(String date) {
        return Tasks.instrumented(SelectDate.class, date);
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        LocalDate targetDate = LocalDate.parse(date);

        int year = targetDate.getYear();
        int month = targetDate.getMonthValue();
        int day = targetDate.getDayOfMonth();

        actor.attemptsTo(

                Click.on(TravelBookingPage.YEAR_SELECTOR),

                Click.on(
                        TravelBookingPage.YEAR_OPTION.of(String.valueOf(year))
                )
        );

        moveToMonth(actor, month);

        actor.attemptsTo(Click.on(TravelBookingPage.DAY_OPTION.of(String.valueOf(day))));

        actor.attemptsTo(
                WaitUntil.the(
                        TravelBookingPage.OK_BUTTON,
                        isVisible()
                ).forNoMoreThan(10).seconds()
        );

        actor.attemptsTo(Click.on(TravelBookingPage.OK_BUTTON));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private <T extends Actor> void moveToMonth(T actor, int targetMonth) {

        String[] months = {
                "January","February","March","April",
                "May","June","July","August",
                "September","October","November","December"
        };

        while (true) {

            String title =
                    Text.of(TravelBookingPage.MONTH_YEAR)
                            .answeredBy(actor);

            for (int i = 0; i < months.length; i++) {

                if (title.contains(months[i])) {

                    int currentMonth = i + 1;

                    if (currentMonth == targetMonth) {
                        return;
                    }

                    if (currentMonth < targetMonth) {
                        actor.attemptsTo(
                                Click.on(TravelBookingPage.NEXT_MONTH)
                        );
                    } else {
                        actor.attemptsTo(
                                Click.on(TravelBookingPage.PREVIOUS_MONTH)
                        );
                    }

                    break;
                }
            }
        }
    }
}
