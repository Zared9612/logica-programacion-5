import java.util.*;

public class DiccionarioEspanolIngles {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        HashMap<String, String> diccionario = new HashMap<>();

        // Diccionario Español - Inglés
        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("libro", "book");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("escuela", "school");
        diccionario.put("agua", "water");
        diccionario.put("comida", "food");
        diccionario.put("coche", "car");
        diccionario.put("ventana", "window");
        diccionario.put("puerta", "door");
        diccionario.put("amigo", "friend");
        diccionario.put("familia", "family");
        diccionario.put("ciudad", "city");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("árbol", "tree");
        diccionario.put("camino", "road");
        diccionario.put("trabajo", "work");

        ArrayList<String> palabras = new ArrayList<>(diccionario.keySet());

        Collections.shuffle(palabras);

        int correctas = 0;
        int incorrectas = 0;

        System.out.println("===== DICCIONARIO ESPAÑOL - INGLÉS =====");

        for (int i = 0; i < 5; i++) {

            String palabraEspanol = palabras.get(i);

            System.out.println("\nTraduce la palabra: " + palabraEspanol);

            String respuestaUsuario = scanner.nextLine();

            String respuestaCorrecta = diccionario.get(palabraEspanol);

            if (respuestaUsuario.equalsIgnoreCase(respuestaCorrecta)) {

                System.out.println("Correcto");
                correctas++;

            } else {

                System.out.println("Incorrecto");
                System.out.println("La respuesta correcta era: " + respuestaCorrecta);
                incorrectas++;
            }
        }

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);

        scanner.close();
    }
}