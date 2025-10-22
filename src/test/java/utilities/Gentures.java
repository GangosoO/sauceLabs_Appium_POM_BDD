package utilities;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.List;

public class Gentures {
    private static final PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

    private static AndroidDriver getDriver() {
        return new DriverProvaider().get();
    }

    public static void tap(WebElement element) {
        final var puntoCentro = getCenterPoint(element);
        final var sequence = new Sequence(finger, 1);

        Logs.debug("Moviendo el dedo hacia el elemento");
        sequence.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(1000),
                        PointerInput.Origin.viewport(),
                        puntoCentro
                )
        );

        Logs.debug("Presionando el Elemento");
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        Logs.debug("espera 1 segundo");
        sequence.addAction(new Pause(finger, Duration.ofMillis(1000)));

        Logs.debug("Dejar de presionar el Elemento");
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Logs.debug("Ejecutando las acciones");
        getDriver().perform(List.of(sequence));
    }

    public static void longTap(WebElement element) {
        final var puntoCentro = getCenterPoint(element);
        final var sequence = new Sequence(finger, 1);

        Logs.debug("Moviendo el dedo hacia el elemento");
        sequence.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(1000),
                        PointerInput.Origin.viewport(),
                        puntoCentro
                )
        );

        Logs.debug("Presionando el Elemento");
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        Logs.debug("espera 3.5 segundo");
        sequence.addAction(new Pause(finger, Duration.ofMillis(3500)));

        Logs.debug("Dejar de presionar el Elemento");
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Logs.debug("Ejecutando las acciones");
        getDriver().perform(List.of(sequence));
    }

    public static void doubleTap(WebElement element) {
        final var puntoCentro = getCenterPoint(element);
        final var sequence = new Sequence(finger, 1);

        Logs.debug("Moviendo el dedo hacia el elemento");
        sequence.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(1000),
                        PointerInput.Origin.viewport(),
                        puntoCentro
                )
        );

        for (var i = 0; i < 2; i++) {//2 veces
            Logs.debug("Presionando el Elemento");
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

            Logs.debug("espera 1 segundo");
            sequence.addAction(new Pause(finger, Duration.ofMillis(1000)));

            Logs.debug("Dejar de presionar el Elemento");
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        }

        Logs.debug("Ejecutando las acciones");
        getDriver().perform(List.of(sequence));
    }

    public static void dragTo(WebElement elementoOrigen, WebElement elementoDestino) {
        final var centroOrigen = getCenterPoint(elementoOrigen);
        final var centroDestino = getCenterPoint(elementoDestino);
        final var sequence = new Sequence(finger, 1);

        Logs.debug("Moviendo el dedo hacia el elemnto origen");
        sequence.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(500),
                        PointerInput.Origin.viewport(),
                        centroOrigen
                )
        );

        Logs.debug("Tocamos la pantalla para arrastraral elemento origen");
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        Logs.debug("Agregamos una pequeña pausa");
        sequence.addAction(new Pause(finger, Duration.ofMillis(2000)));

        Logs.debug("Arrastramos hacia el elemento destino");
        sequence.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(500),
                        PointerInput.Origin.viewport(),
                        centroDestino
                )
        );

        Logs.debug("Agregamos una pequeña Pausa");
        sequence.addAction(new Pause(finger, Duration.ofMillis(1500)));

        Logs.debug("Dejamos de tocar la pantalla");
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Logs.debug("Ejecutando las accions");
        getDriver().perform(List.of(sequence));
    }

    public static void swipeGeneral(
            double porcentajeXInicial,
            double porcentajeYInicial,
            double porcentajeXFinal,
            double porcentajeYFinal,
            WebElement element
    ) {
        final var puntoInicial =
                getElementPointUsingPercentages(porcentajeXInicial, porcentajeYInicial, element);
        final var puntoFinal =
                getElementPointUsingPercentages(porcentajeXFinal, porcentajeYFinal, element);

        swipeGeneralPuntos(puntoInicial, puntoFinal);
    }

    public static void swipeHorizontal(
            double porcentajeY,
            double porcentajeXInicial,
            double porcentajeXFinal,
            WebElement element
    ) {
        swipeGeneral(porcentajeXInicial, porcentajeY, porcentajeXFinal, porcentajeY, element);
    }

    public static void swipeVertical(
            double porcentajeX,
            double porcentajeYInicial,
            double porcentajeYFinal,
            WebElement element
    ) {
        swipeGeneral(porcentajeX, porcentajeYInicial, porcentajeX, porcentajeYFinal, element);
    }

    private static void swipeGeneralPuntos(Point origen, Point destino) {
        Logs.debug("Haciendo swipe desde el punto %s hasta el punto %s", origen, destino);
        final var sequence = new Sequence(finger, 1);

        Logs.debug("Movemos el dedo hacia la posicion inicial");
        sequence.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        origen
                )
        );
        Logs.debug("Tocamos la pantalla en el punto de origen");
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        Logs.debug("Agregamos una breve pausa");
        sequence.addAction(new Pause(finger, Duration.ofMillis(1000)));

        Logs.debug("Movemos el dedo hacia la posicion final");
        sequence.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(1000),
                        PointerInput.Origin.viewport(),
                        destino
                )
        );

        Logs.debug("Dejamos de tocar la pantalla");
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Logs.debug("Ejecutamos las accions");
        getDriver().perform(List.of(sequence));
    }

    private static Point getCenterPoint(WebElement element) {

        final var ubicacionElemento = element.getLocation();
        final var tamanoElemento = element.getSize();

        final var centroX = ubicacionElemento.getX() + tamanoElemento.getWidth() / 2;
        final var centroY = ubicacionElemento.getY() + tamanoElemento.getHeight() / 2;

        return new Point(centroX, centroY);
    }

    private static Point getElementPointUsingPercentages(
            double percentageX,
            double percentageY,
            WebElement element
    ) {
        final var ubicacion = element.getLocation();
        final var tamano = element.getSize();

        final var xDealta = (percentageX / 100) * tamano.getWidth();
        final var yDealta = (percentageY / 100) * tamano.getHeight();

        final var x = (int) (ubicacion.getX() + xDealta);
        final var y = (int) (ubicacion.getY() + yDealta);

        return new Point(x, y);
    }
}
