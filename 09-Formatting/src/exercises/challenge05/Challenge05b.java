import java.util.Formatter;

final String[] dayNames = {"lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo"};

final int DAY_COLUMN_LENGTH = 5;
final int separatorLength = dayNames.length * DAY_COLUMN_LENGTH; // + 1;

final String separatorLineFormat = "=".repeat(separatorLength) + "%n";

final String calendarioLabel = "calendario";
final String calendarioLineFormat = "%" + ((separatorLength + calendarioLabel.length()) / 2) + "S%n";

final int DAY_LABEL_LENGTH = 3;
final int DAY_LEFT_PADDED_SPACE = (DAY_COLUMN_LENGTH + DAY_LABEL_LENGTH) / 2;

final String dayNameFormat = "%" + DAY_LEFT_PADDED_SPACE + "." + DAY_LABEL_LENGTH + "S" +
                             " ".repeat(DAY_COLUMN_LENGTH - DAY_LEFT_PADDED_SPACE);

final String dayFormat = "%" + DAY_LEFT_PADDED_SPACE + "d" +
                         " ".repeat(DAY_COLUMN_LENGTH - DAY_LEFT_PADDED_SPACE);

void main() {

    int days = Integer.parseInt(
            IO.readln("Número de días del mes: ")
    );

    int firstDay = Integer.parseInt(
            IO.readln("Día de comienzo (1 lunes, 7 domingo): ")
    );

    StringBuilder builder = new StringBuilder();
    Formatter formatter = new Formatter(builder);

    formatter.format(separatorLineFormat);
    formatter.format(calendarioLineFormat.formatted(calendarioLabel));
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
