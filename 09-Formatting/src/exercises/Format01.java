void main() {

    String name = IO.readln("Introduce un nombre: ");
    int age = Integer.parseInt(IO.readln("Introduce la edad: "));
    float average = Float.parseFloat(IO.readln("Introduce la nota media: "));

    String separatorLine = "=".repeat(26) + "%n";

    String format =
            separatorLine +
            " ".repeat(5) + "FICHA DEL ALUMNO%n" +
            separatorLine +
            "Nombre:  %s%n" +
            "Edad:    %d%n" +
            "Media:   %.2f%n" +
            separatorLine;

    String result = String.format(format, name, age, average);

    IO.println(result);
}

