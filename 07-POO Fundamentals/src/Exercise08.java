import java.time.LocalDate;

void main() {

    LocalDate date = LocalDate.of(2000, 5, 15);

    IO.println("Dia: " + date.getDayOfMonth());
    IO.println("Mes: " + date.getMonthValue());
    IO.println("Year: " + date.getYear());

    LocalDate date2 = LocalDate.parse("1492-10-12");
    IO.println("Dia: " + date2.getDayOfMonth());
    IO.println("Mes: " + date2.getMonthValue());
    IO.println("Year: " + date2.getYear());
}