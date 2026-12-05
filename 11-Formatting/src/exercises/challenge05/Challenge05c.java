import java.time.YearMonth;
import java.util.Formatter;

final String[] dayNames = {"lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo"};

final int DAY_COLUMN_LENGTH = 5;
final int separatorLength = dayNames.length * DAY_COLUMN_LENGTH; // + 1;

final String separatorLineFormat = "=".repeat(separatorLength) + "%n";



final int DAY_LABEL_LENGTH = 3;
final int DAY_LEFT_PADDED_SPACE = (DAY_COLUMN_LENGTH + DAY_LABEL_LENGTH) / 2;

final String dayNameFormat = "%" + DAY_LEFT_PADDED_SPACE + "." + DAY_LABEL_LENGTH + "S" +
                             " ".repeat(DAY_COLUMN_LENGTH - DAY_LEFT_PADDED_SPACE);

final String dayFormat = "%" + DAY_LEFT_PADDED_SPACE + "d" +
                         " ".repeat(DAY_COLUMN_LENGTH - DAY_LEFT_PADDED_SPACE);

void main() {

    int year = 2026;
    int month = 11;

    int days = switch (month) {
        case 1, 3, 5, 7, 8, 10, 12 -> 31;
        case 4, 6, 9, 11 -> 30;
        case 2 -> (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) ? 29 : 28;
        default -> 0;
    };

    int firstDay = YearMonth.of(year, month).atDay(1).getDayOfWeek().getValue();

    String monthName = switch (month) {
        case 1 -> "enero";
        case 2 -> "febrero";
        case 3 -> "marzo";
        case 4 -> "abril";
        case 5 -> "mayo";
        case 6 -> "junio";
        case 7 -> "julio";
        case 8 -> "agosto";
        case 9 -> "septiembre";
        case 10 -> "octubre";
        case 11 -> "noviembre";
        case 12 -> "diciembre";
        default -> "";
    };

    //final String calendarioLabel = Month.of(month).getDisplayName(TextStyle.FULL, Locale.of("es"));

    final String calendarioLineFormat = "%" + ((separatorLength + monthName.length()) / 2) + "S%n";

    StringBuilder builder = new StringBuilder();
    Formatter formatter = new Formatter(builder);

    formatter.format(separatorLineFormat);
    formatter.format(calendarioLineFormat.formatted(monthName));
    formatter.format(separatorLineFormat);


    for (String dayName : dayNames) {
        formatter.format(dayNameFormat.formatted(dayName));
    }
    formatter.format("%n");


    int position = 0;

    for (int i = 1; i < firstDay; i++) {
        formatter.format("%%%ds".formatted(DAY_COLUMN_LENGTH), "");
        position++;
    }

    for (int day = 1; day <= days; day++) {
        formatter.format(dayFormat, day);
        position++;

        if (position == 7) {
            formatter.format("%n");
            position = 0;
        }
    }

    if (position != 0) {
        formatter.format("%n");
    }

    formatter.format(separatorLineFormat);

    IO.println(builder);

    formatter.close();
}
