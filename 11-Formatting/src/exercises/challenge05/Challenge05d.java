import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Formatter;
import java.util.Locale;

final int DAY_COLUMN_LENGTH = 5;
final int separatorLength = DayOfWeek.values().length * DAY_COLUMN_LENGTH; // + 1;

final String separatorLineFormat = "=".repeat(separatorLength) + "%n";

final int DAY_LABEL_LENGTH = 3;
final int DAY_LEFT_PADDED_SPACE = (DAY_COLUMN_LENGTH + DAY_LABEL_LENGTH) / 2;

final String dayNameFormat = "%" + DAY_LEFT_PADDED_SPACE + "." + DAY_LABEL_LENGTH + "S" +
                             " ".repeat(DAY_COLUMN_LENGTH - DAY_LEFT_PADDED_SPACE);

final String dayFormat = "%" + DAY_LEFT_PADDED_SPACE + "d" +
                         " ".repeat(DAY_COLUMN_LENGTH - DAY_LEFT_PADDED_SPACE);


void main() {

    LocalDate date =  LocalDate.of(2027,12,18); //LocalDate.now();

    int month = date.getMonthValue();
    int year = date.getYear();

    int days = date.lengthOfMonth(); //YearMonth.of(date.getYear(), date.getMonth()).lengthOfMonth();

    int firstDay = date.withDayOfMonth(1).getDayOfWeek().getValue(); //YearMonth.of(year, month).atDay(1).getDayOfWeek().getValue();


    final String monthName =  date.getMonth().getDisplayName(TextStyle.FULL, Locale.of("es")); // Month.of(month).getDisplayName(TextStyle.FULL, Locale.of("es"));

    final String calendarioLabel = "%s - %d".formatted(monthName, year);
    final String calendarioLineFormat = "%" + ((separatorLength + calendarioLabel.length()) / 2) + "S%n";

    StringBuilder builder = new StringBuilder();
    Formatter formatter = new Formatter(builder);

    formatter.format(separatorLineFormat);
    formatter.format(calendarioLineFormat.formatted(calendarioLabel));
    formatter.format(separatorLineFormat);


    for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
        formatter.format(dayNameFormat.formatted(dayOfWeek.getDisplayName(TextStyle.FULL, Locale.of("es"))));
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
