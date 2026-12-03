record Student(String name, int age, double average) {
}

void main() {
    Student student = new Student("Perico Palotes", 18, 9.75);

    IO.println("Nombre: " + student.name);
    IO.println("Edad:   " + student.age);
    IO.println("Media:  " + student.average);

    IO.println("Nombre: %s".formatted(student.name));
    IO.println("Edad:   %d".formatted(student.age));
    IO.println("Media:  %.2f".formatted(student.average));

    IO.println(String.format("Nombre: %s",student.name));
    IO.println(String.format("Edad:   %d",student.age));
    IO.println(String.format("Media:  %.2f",student.average));
}