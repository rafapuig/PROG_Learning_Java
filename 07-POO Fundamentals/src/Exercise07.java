import java.time.LocalDate;

void main() {
    LocalDate today = LocalDate.now();

    IO.println("Dia: " + today.getDayOfMonth());
    IO.println("Mes: " + today.getMonthValue());
    IO.println("Year: " + today.getYear());
}