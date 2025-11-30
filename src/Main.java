/**
 * @author virgi
 */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.

/**
 * Esta clase contiene métodos para jugar un juego de preguntas y respuestas.
 */
public class Main {
    /**
     * Método principal que inicia el juego.
     */
    public static void main(String[] args) {


        int numeroDePreguntas;
        int [] preguntasSeleccionada;
        int aciertos = 0;
        String mensajeFinal;
        String name;
        List<String> preguntas = crearPreguntasListFichero();
        List<String> respuestasCorrectas = crearRespuestasListFichero();


        mensajeBienvenida();
        name= registroUsuario();
        numeroDePreguntas =elegirNumeroDePreguntas();
        preguntasSeleccionada =preguntasRandom(preguntas,numeroDePreguntas);
        aciertos = Preguntar(preguntasSeleccionada,preguntas,respuestasCorrectas);
        mensajeFinal =mostrarMensajeFinal(aciertos, numeroDePreguntas);
        crearFicheroResultaods(name, aciertos, numeroDePreguntas);
        System.out.println(mensajeFinal);
    }

    /**
     * Muestra un mensaje de bienvenida.
     */
    private static void mensajeBienvenida() {
        System.out.println("Welcome, let's play Quiz");
    }

    /**
     * Lee las preguntas desde un archivo y las carga en una lista.
     *
     * @return Una lista de preguntas.
     */
    private static List<String> crearPreguntasListFichero() {

        Path path = Paths.get("src/resources/questions.txt");
        List<String> preguntas = null;

        try {
            preguntas = Files.readAllLines(path);
        } catch (IOException e) {
            System.out.println("Ha habido un error durante la lectura del fichero de preguntas.");
        }

        return preguntas;
    }

    /**
     * Lee las respuestas correctas desde un archivo y las carga en una lista.
     *
     * @return Una lista de respuestas correctas.
     */
    private static List<String> crearRespuestasListFichero() {

        Path path = Paths.get("src/resources/answers.txt");
        List<String> respuestasCorrectas = null;

        try {
            respuestasCorrectas = Files.readAllLines(path);
        } catch (IOException e) {
            System.out.println("Ha habido un error durante la lectura del fichero de respuestas.");
        }

        return respuestasCorrectas;
    }

    /**
     * Solicita al usuario que ingrese su nombre.
     *
     * @return El nombre ingresado por el usuario.
     */
    private static String registroUsuario(){
        System.out.println("Ingresa tu nombre:");
        String name = Teclat.llegirString();
        return name;
    }

    /**
     * Permite al usuario elegir el número de preguntas que desea responder.
     *
     * @return El número de preguntas elegido por el usuario.
     */
    private static int elegirNumeroDePreguntas(){
        int answer;
        boolean exit;
        do{
            System.out.println("How many questions do you want to answer? (from 5 to 20)");
            answer = Teclat.llegirInt();
            if ( answer >= 21 || answer <= 4) {
                System.out.println("Try again");
                exit = false;
            }else {
                exit = true;
            }
        }while (exit == false);

        return answer;
    };

    /**
     * Selecciona un conjunto aleatorio de preguntas.
     *
     * @param preguntas         Lista de todas las preguntas disponibles.
     * @param numeroDePreguntas Número de preguntas a seleccionar.
     * @return                  Un arreglo con los índices de las preguntas seleccionadas.
     */

    protected static int [] preguntasRandom (List<String> preguntas, int numeroDePreguntas){
        int [] preguntasUsadas = new int [preguntas.size()];
        Arrays.fill(preguntasUsadas,0);
        int [] preguntasSeleccionada = new int[numeroDePreguntas];
        Arrays.fill(preguntasSeleccionada,-1);
        boolean agregarNnumero = false;
        int i = 0;
         do{ // revisar por que se repiten los numeros del aux
             int posicionPregunta = (int) (Math.random() * 20);
             //  comprobar si el numero se encuentra en el array auxiliar
             // verificar si la posición está vacía o si el numero ya existe
            if (preguntasUsadas[posicionPregunta] == 0){
                preguntasSeleccionada [i] = posicionPregunta;
                agregarNnumero = true;
                preguntasUsadas[posicionPregunta] = 1;
                i ++;
            }

         }while (i < preguntasSeleccionada.length);

        for (int j = 0; j < preguntasSeleccionada.length; j++) {

        }
        return preguntasSeleccionada;
    };

    /**
     * Realiza preguntas al usuario y cuenta el número de respuestas correctas.
     *
     * @param preguntasSeleccionada  Arreglo con los índices de las preguntas seleccionadas.
     * @param preguntas              Lista de todas las preguntas disponibles.
     * @param respuestasCorrectas   Lista de respuestas correctas.
     * @return                       El número de respuestas correctas.
     */
    protected static int Preguntar (int[] preguntasSeleccionada,List<String> preguntas, List<String> respuestasCorrectas){
        int acierto = 0;
        String respuestaUsuario;
        String respuestaMinuscula;
        String [] respuestas = new String [preguntasSeleccionada.length];
        int i = 0;
        do {
            int aux = preguntasSeleccionada [i];
            System.out.println(preguntas.get(aux));
            respuestaUsuario = Teclat.llegirString();
            respuestaMinuscula = respuestaUsuario.toLowerCase();

            if (!respuestaMinuscula.equals("yes") && !respuestaMinuscula.equals("no")  ) {
                System.out.println("Your answer is not valid, try again with yes or no");
            }else if (Objects.equals(respuestaMinuscula, String.valueOf(respuestasCorrectas.get(aux)))){

                System.out.println("Your answer si correct !! :)");
                acierto++;
                i++;
            }else {
                    System.out.println("Your answer is not correct !! :( ");
                    i++;
            }



        }while (i < preguntasSeleccionada.length);

        return acierto;
    };

    /**
     * Genera un mensaje final basado en la puntuación del jugador.
     *
     * @param acierto           Número de respuestas correctas.
     * @param numeroPreguntas   Número total de preguntas.
     * @return                  El mensaje final para mostrar al jugador.
     */
    protected static String mostrarMensajeFinal(int acierto, int numeroPreguntas){
        String mensaje = " ";
        int aciertosTotal= numeroPreguntas ;
        int porcentajeRespuesta;
        porcentajeRespuesta = (acierto * 100)/ aciertosTotal;
        System.out.println(porcentajeRespuesta);

        if(porcentajeRespuesta >= 0 && porcentajeRespuesta <= 33){
            mensaje ="It seems like you're not a big fan of Friends.";
        } else if (porcentajeRespuesta > 34 && porcentajeRespuesta <= 66) {
            mensaje ="Mmm not bad, but you can do better!.";
        } else if (porcentajeRespuesta > 67 && porcentajeRespuesta <= 99) {
            mensaje ="Wow you were very close to win !.";
        }else
            mensaje = "You won, expert level!";

        return mensaje;
    };

    /**
     * Crea un archivo con los resultados del juego.
     *
     * @param name          Nombre del jugador.
     * @param aciertos      Número de respuestas correctas.
     * @param numPreguntas  Número total de preguntas.
     */

    public static void crearFicheroResultaods(String name, int aciertos, int numPreguntas){
        int incorrectAnswers = numPreguntas - aciertos;
        Date date = new Date();

        String info = "Name: " + name + ", Date & time: " + date + ", Correct answers: " + aciertos + ", Incorrect answers: " + incorrectAnswers;

        Path path = Paths.get("src/resources/writing.txt");

        try {

            Files.writeString(path, info, StandardOpenOption.APPEND);
            Files.writeString(path, System.lineSeparator(), StandardOpenOption.APPEND);

        } catch (IOException e) {
            System.out.println("Error en la escritura del fichero: " + e.getMessage());

        }
    }
}

