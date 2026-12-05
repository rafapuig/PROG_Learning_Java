import java.util.Formatter;

final int NAME_COLUMN_LENGTH = 20;
final int PRICE_COLUMN_LENGTH = 10;
final int QUANTITY_COLUMN_LENGTH = 10;
final int AMOUNT_COLUMN_LENGTH = 10;

final int NUM_COLUMNS = 4;
final int SEPARATOR_LENGTH =
        NAME_COLUMN_LENGTH +
        PRICE_COLUMN_LENGTH +
        QUANTITY_COLUMN_LENGTH +
        AMOUNT_COLUMN_LENGTH +
        NUM_COLUMNS - 1;

final String separatorLineThick =
        "%s%n".formatted("=".repeat(SEPARATOR_LENGTH));

final String separatorLineThin =
        "%s%n".formatted("-".repeat(SEPARATOR_LENGTH));

final String nameHeaderFormat = "%%-%dS".formatted(NAME_COLUMN_LENGTH);
final String priceHeaderFormat = "%%%dS".formatted(PRICE_COLUMN_LENGTH);
final String quantityHeaderFormat = "%%%dS".formatted(QUANTITY_COLUMN_LENGTH);
final String amountHeaderFormat = "%%%dS".formatted(AMOUNT_COLUMN_LENGTH);

final String headerFormat = "%s %s %s %s%n".formatted(
        nameHeaderFormat, priceHeaderFormat, quantityHeaderFormat, amountHeaderFormat);

final String nameFormat = "%%-%ds".formatted(NAME_COLUMN_LENGTH);
final String priceFormat = "%%,%d.2f".formatted(PRICE_COLUMN_LENGTH);
final String quantityFormat = "%%%dd".formatted(QUANTITY_COLUMN_LENGTH);
final String amountFormat = "%%,%d.2f".formatted(AMOUNT_COLUMN_LENGTH);

final String rowFormat = "%s %s %s %s%n".formatted(
        nameFormat, priceFormat, quantityFormat, amountFormat);

final String totalLabel = "Total: ";
final String euroSuffix = " €";
final int totalLength = SEPARATOR_LENGTH - (totalLabel.length() + euroSuffix.length());
final String totalFormatting = totalLabel + "%%,%d.2f" + euroSuffix + "%n";
final String totalFormat = totalFormatting.formatted(totalLength);


void main() {

    StringBuilder table = new StringBuilder();
    Formatter formatter = new Formatter(table);

    table.append(separatorLineThick);
    formatter.format(headerFormat, "producto", "precio", "cantidad", "importe");
    table.append(separatorLineThin);

    formatter.format(rowFormat, "Raton", 26.5f, 2, 26.5f * 2);
    formatter.format(rowFormat, "Monitor", 359.9f, 3, 359.9f * 3);
    formatter.format(rowFormat, "Teclado", 25.75f, 7, 25.75f * 7);

    table.append(separatorLineThin);
    formatter.format(totalFormat, 1_312.95f);
    table.append(separatorLineThick);

    formatter.close();

    IO.println(table.toString());
}