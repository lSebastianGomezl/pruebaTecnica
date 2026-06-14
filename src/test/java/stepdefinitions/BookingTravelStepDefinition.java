package stepdefinitions;

import interactions.TravelBookingPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import model.BookingData;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;
import questions.ClimateMessage;
import tasks.*;
import java.util.Map;
import java.util.logging.Logger;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.*;


public class BookingTravelStepDefinition {
    private static final Logger LOGGER = Logger.getLogger(BookingTravelStepDefinition.class.getName());


    private final BookingData.BookingDataBuilder dataBuilder = BookingData.builder();

    @Managed
    public WebDriver hooksDriver;
    private String uploadFileName = "test_document.pdf";


    @Before
    public void setUpActor() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Traveller").can(BrowseTheWeb.with(hooksDriver));
    }

    @After
    public void tearDownActor() {
        OnStage.drawTheCurtain();
    }


    @Dado("que el sitio web de reservas de viajes está abierto")
    public void queElSitioWebDeReservasDeViajesEstáAbierto() {
        theActorInTheSpotlight().attemptsTo(OpenTheTravelSite.home());
    }

    @Dado("que el usuario ingresa la fecha de salida {string} y la fecha de regreso {string}")
    public void queElUsuarioIngresaLaFechaDeSalidaYLaFechaDeRegreso(String departure, String returnDate) {
        dataBuilder.departureDate(departure).returnDate(returnDate);
    }

    @Dado("establece {string} adultos y {string} niños")
    public void estableceAdultosYNiños(String adults, String children) {
        dataBuilder.adults(Integer.parseInt(adults))
                .children(Integer.parseInt(children));
    }

    @Cuando("hace clic en el botón SELECCIONAR DESTINO")
    public void haceClicEnElBotónSELECCIONARDESTINO() {
        BookingData partial = dataBuilder.build();
        theActorInTheSpotlight().attemptsTo(
                EnterSearchCriteria.with(
                        partial.getDepartureDate(),
                        partial.getReturnDate(),
                        partial.getAdults(),
                        partial.getChildren()
                ),
                SelectDestinationButton.on()
        );
    }

    @Cuando("hace clic en CARGAR MÁS para mostrar todos los destinos")
    public void haceClicEnCARGARMÁSParaMostrarTodosLosDestinos() {
        theActorInTheSpotlight().attemptsTo(ClickButtonLead.on());
    }

    @Cuando("filtra los destinos por un precio máximo de {string}")
    public void filtralosDestinosPorUnPrecioMáximoDe(String maxPrice) {
        int price = Integer.parseInt(maxPrice);
        dataBuilder.maxPrice(price);
        theActorInTheSpotlight().attemptsTo(FilterByPrice.toMaximum(price));
    }

    @Cuando("selecciona el destino {string}")
    public void seleccionaElDestino(String destination) {
        dataBuilder.destination(destination);
        theActorInTheSpotlight().attemptsTo(ChooseDestination.named(destination));
    }

    @Cuando("completa la información personal:")
    public void completaLaInformaciónPersonal(Map<String, String> data) {
        dataBuilder
                .name(data.get("nombre"))
                .email(data.get("correoElectronico"))
                .socialSecurityNumber(data.get("numeroSeguroSocial"))
                .phoneNumber(data.get("numeroTelefono"))
                .uploadFilePath(uploadFileName);

        theActorInTheSpotlight().attemptsTo(FillBookingForm.with(dataBuilder.build()));
    }

    @Cuando("carga el archivo {string}")
    public void cargaElArchivo(String fileName) {
        this.uploadFileName = fileName;
        dataBuilder.uploadFilePath(fileName);
    }

    @Cuando("aplica el código promocional {string}")
    public void aplicaElCódigoPromocional(String promoCode) {
        dataBuilder.promoCode(promoCode);
        theActorInTheSpotlight().attemptsTo(ApplyPromoCode.code(promoCode));
    }

    @Cuando("acepta los términos y condiciones")
    public void aceptaLosTérminosYCondiciones() {
        theActorInTheSpotlight().attemptsTo(
                ClickTermsAndConditions.on()
        );
    }

    @Cuando("hace clic en PAGAR AHORA")
    public void haceClicEnPAGARAHORA() {
       theActorInTheSpotlight().attemptsTo(
              PayNow.now()
        );
    }

    @Entonces("el sistema debe mostrar el mensaje {string}")
    public void elSistemaDebeMostrarElMensaje(String expectedMessage) {
//        theActorInTheSpotlight().should(
//                seeThat("el botón Pagar Ahora está deshabilitado",
//                        actor -> ClimateMessage.isDisabledFor(actor),
//                        equalTo(true))
//        );
        theActorInTheSpotlight().should(
                seeThat(
                        ClimateMessage.displayed(),
                        equalTo("Destination Booked")
                )
        );
    }





}
