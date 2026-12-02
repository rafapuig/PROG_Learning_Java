package exercises;

public class Prueba {
    static void main() {
        IO.println("Codificación de entrada: " + System.getProperty("stdin.encoding"));
            String text = IO.readln("Introduce canción: ");

            IO.println("Texto: " + text);
            IO.println("Códigos de los caracteres:");

            for (int i = 0; i < text.length(); i++) {
                IO.println((int) text.charAt(i));
            }

        }

}
