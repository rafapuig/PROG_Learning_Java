import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

void main() {
    /** Formateo de fechas */
    LocalDateTime now = LocalDateTime.now();
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    IO.println(now.format(dtf));
    IO.println(dtf.format(now));

    // Formato fijo ISO
    IO.print("Hoy es %tD %n".formatted(now));
    IO.print("Hoy es %tF %n".formatted(now));

    // Formato fijo ISO
    IO.print(String.format(Locale.of("es", "es"), "Hoy es %tD %n", now));

    // Cada especificador consume un argumento, por eso hay que pasar now tres veces
    IO.print(String.format("Hoy es %td/%tm/%tY %n", now, now, now));
    IO.print(String.format("Hoy es %tA, %te de %tB de %tY %n", now, now, now, now));
}