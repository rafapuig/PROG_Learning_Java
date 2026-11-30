// ============================================================
// EJERCICIO 5. Eliminar espacios al principio y al final
// y sustituir varios espacios consecutivos por uno
// ============================================================

void main() {

    String sentence = IO.readln("Introduce una frase: ");

    sentence = sentence.trim();
    sentence = sentence.replaceAll("\\s+", " ");

    IO.println(sentence);
}
