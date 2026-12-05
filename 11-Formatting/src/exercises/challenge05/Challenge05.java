import java.util.Formatter;

void main() {

    int days = Integer.parseInt(
            IO.readln("Número de días del mes: ")
    );

    int firstDay = Integer.parseInt(
            IO.readln("Día de comienzo (0 lunes, 6 domingo): ")
    );

    StringBuilder builder = new StringBuilder();
    Formatter formatter = new Formatter(builder);

    formatter.format("====================================%n");
    formatter.format("             CALENDARIO%n");
    formatter.format("====================================%n");

    formatter.format(
            "%4s %4s %4s %4s %4s %4s %4s%n",
            "LUN", "MAR", "MIÉ", "JUE", "VIE", "SÁB", "DOM"
    );

    int position = 0;

    for (int i = 0; i < firstDay; i++) {
        formatter.format("%5s", "");
        position++;
    }

    for (int day = 1; day <= days; day++) {
        formatter.format("%5d", day);
        position++;

        if (position == 7) {
            formatter.format("%n");
            position = 0;
        }
    }

    if (position != 0) {
        formatter.format("%n");
    }

    formatter.format("====================================%n");

    IO.println(builder);

    formatter.close();
}
