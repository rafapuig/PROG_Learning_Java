void B() {
    IO.println("Llamando a B()...");
    IO.println("Fin de B");
}

void A() {
    int n = 10;
    IO.println("Llamando a A()...");
    B();
    IO.println("Fin de A");
    n++;
}

void showMessage(String message) {
    IO.println(message);
}

void showMessage() {
    String message = "Mensaje fijo";
    IO.println(message);
}


void main() {
    showMessage("Hola");
    showMessage("Como estas?");
    showMessage("Adios");
}
