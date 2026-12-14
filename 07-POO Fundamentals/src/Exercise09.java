import java.time.LocalDate;

void main() {
    LocalDate today = LocalDate.now();
    LocalDate futureDate = today.plusDays(30);
    LocalDate pastDate = today.minusDays(30);

    IO.println("Date: " + today);
    IO.println("Date: " + futureDate);
    IO.println("Date: " + pastDate);
}