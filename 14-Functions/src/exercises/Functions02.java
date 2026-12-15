private static double celsiusToFahrenheit(double celsius) {
    return celsius * 9 / 5 + 32;
}

void main() {

    double celsius = Double.parseDouble(IO.readln("Grados Celsius: "));

    double fahrenheit = celsiusToFahrenheit(celsius);

    IO.println("Celsius : " + celsius);
    IO.println("Fahrenheit : " + fahrenheit);
}

