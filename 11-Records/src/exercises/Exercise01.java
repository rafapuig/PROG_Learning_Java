record Student(String name, int age, double average) {
}

void main() {
    Student student = new Student("Perico Palotes", 18, 9.75);

    IO.println("Nombre: %s".formatted(student.name));
    IO.println("Edad:   %d".formatted(student.age));
    IO.println("Media:  %.2f".formatted(student.average));
}