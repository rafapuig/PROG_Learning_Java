import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Formatter;
import java.util.Locale;

final int DAY_COLUMN_LENGTH = 3; // Mínimo 3
final int MIN_SHORT_LENGTH = 6;
final int MIN_FULL_LENGTH = 9;

final int numWeekDays = DayOfWeek.values().length;
final int separatorLength = numWeekDays * DAY_COLUMN_LENGTH;

final String separatorLineFormat = "=".repeat(separatorLength) + "%n";

final int DAY_LENGTH = 2;
final int DAY_LEFT_PADDED_SPACE = (DAY_COLUMN_LENGTH + DAY_LENGTH) / 2;

final String dayFormat = "%" + DAY_LEFT_PADDED_SPACE + "d" +
                         " ".repeat(DAY_COLUMN_LENGTH - DAY_LEFT_PADDED_SPACE);

final String emptySlotFormat = "%%%ds".formatted(DAY_COLUMN_LENGTH);

final Locale locale = Locale.getDefault();


void main() {

    LocalDate date = LocalDate.of(2027, 12, 18); //LocalDate.now();

    int year = date.getYear();
    int days = date.lengthOfMonth();
    int firstDay = date.withDayOfMonth(1).getDayOfWeek().getValue();

    final String monthName = date.getMonth().getDisplayName(TextStyle.FULL, locale);

    StringBuilder builder = new StringBuilder();
    Formatter formatter = new Formatter(builder);

    formatter.format(separatorLineFormat);

    final String calendarioLabel = "%s - %d".formatted(monthName, year);
    final String calendarioLineFormat = "%" + ((separatorLength + calendarioLabel.length()) / 2) + "S%n";
    formatter.format(calendarioLineFormat.formatted(calendarioLabel));

    formatter.format(separatorLineFormat);

    final TextStyle textStyle;
    if (DAY_COLUMN_LENGTH < MIN_SHORT_LENGTH) {
        textStyle = TextStyle.NARROW;
    } else if (DAY_COLUMN_LENGTH < MIN_FULL_LENGTH) {
        textStyle = TextStyle.SHORT;
    } else {
        textStyle = TextStyle.FULL;
    }

    // formatear la fila de los nombres de los días de la semana
    for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
        // Nombre del dia de la semana
        final String dayName = dayOfWeek.getDisplayName(textStyle, locale);

        // Espacio para el día de semana con un padding de espacios a su izquierda para que quede centrado
        final int leftPaddedSpace = DAY_COLUMN_LENGTH < MIN_FULL_LENGTH ?
                Math.ceilDiv(DAY_COLUMN_LENGTH + dayName.length(), 2) :
                Math.floorDiv(DAY_COLUMN_LENGTH + dayName.length(), 2);

        // Cadena de formato para formatear el nombre del dia de la semana
        final String dayNameFormat = "%" + leftPaddedSpace + "S" +
                                     " ".repeat(DAY_COLUMN_LENGTH - leftPaddedSpace);

        // formateo del nombre del día de la semana mediante la cadena de formato obtenida
        formatter.format(dayNameFormat.formatted(dayName));
    }
    formatter.format("%n");


    int position = 0;

    // Rellenar los huecos de los días de la semana hasta que empiece el día de ese mes
    for (int i = 1; i < firstDay; i++) {
        formatter.format(emptySlotFormat, "");
        position++;
    }

    // formatear todos los días que componen el mes
    for (int day = 1; day <= days; day++) {
        formatter.format(dayFormat, day);
        position++;

        // Si hemos alcanzado el ultimo dia de la semana, comenzar de nuevo
        if (position == numWeekDays) {
            formatter.format("%n");
            position = 0;
        }
    }

    if (position != 0) {
        formatter.format("%n");
    }

    formatter.format(separatorLineFormat);

    formatter.close();

    IO.println(builder);
}