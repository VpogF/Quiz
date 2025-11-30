
import org.junit.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class MainTest {



    @Test
    public void testPreguntasRandom() {
        // Verificar que se seleccionen la cantidad correcta de preguntas
        List<String> preguntas = Arrays.asList("Pregunta 1", "Pregunta 2", "Pregunta 3", "Pregunta 4", "Pregunta 5");
        int[] preguntasSeleccionada = Main.preguntasRandom(preguntas, 5);
        assertEquals(5, preguntasSeleccionada.length);

        // Verificar que todas las preguntas seleccionadas son únicas
        for (int i = 0; i < preguntasSeleccionada.length; i++) {
            for (int j = i + 1; j < preguntasSeleccionada.length; j++) {
                assertNotEquals(preguntasSeleccionada[i], preguntasSeleccionada[j]);
            }
        }
    }

    @Test
    public void testPreguntar() {
        // Prueba para verificar que el número de aciertos es correcto
        String input = "yes\nyes\nyes\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        List<String> preguntas = Arrays.asList("Pregunta 1", "Pregunta 2", "Pregunta 3");
        List<String> respuestasCorrectas = Arrays.asList("yes", "yes", "yes");
        int[] preguntasSeleccionada = {0, 1, 2};

        int aciertos = Main.Preguntar(preguntasSeleccionada, preguntas, respuestasCorrectas);
        assertEquals(3, aciertos);
    }

    @Test
    public void testMostrarMensajeFinal() {
        // Prueba para verificar el mensaje final basado en la puntuación
        assertNotEquals("You won, expert level!", Main.mostrarMensajeFinal(10, 10));
        assertEquals("Wow you were very close to win !.", Main.mostrarMensajeFinal(8, 10));
        assertEquals("Mmm not bad, but you can do better!.", Main.mostrarMensajeFinal(5, 10));
        assertEquals("It seems like you're not a big fan of Friends.", Main.mostrarMensajeFinal(2, 10));
    }
}

