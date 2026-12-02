import java.util.Formatter;

final int NAME_COLUMN_LENGTH = 20;
final int PRICE_COLUMN_LENGTH = 10;
final int QUANTITY_COLUMN_LENGTH = 10;
final int IMPORT_COLUMN_LENGTH = 10;

final int SEPARATOR_LENGTH =
        NAME_COLUMN_LENGTH +
        PRICE_COLUMN_LENGTH +
        QUANTITY_COLUMN_LENGTH +
        IMPORT_COLUMN_LENGTH + 3;

final String separatorLine =
        "%s%n".formatted("=".repeat(SEPARATOR_LENGTH));

final String separatorLine2 =
        "%s%n".formatted("-".repeat(SEPARATOR_LENGTH));

final String nameHeaderFormat = "%%-%dS".formatted(NAME_COLUMN_LENGTH);
final String priceHeaderFormat = "%%%dS".formatted(PRICE_COLUMN_LENGTH);
final String quantityHeaderFormat = "%%%dS".formatted(QUANTITY_COLUMN_LENGTH);
final String importHeaderFormat = "%%%dS".formatted(IMPORT_COLUMN_LENGTH);

final String headerFormat = "%s %s %s %s%n".formatted(
        nameHeaderFormat, priceHeaderFormat, quantityHeaderFormat, importHeaderFormat);

final String nameFormat = "%%-%ds".formatted(NAME_COLUMN_LENGTH);
final String priceFormat = "%%%d.2f".formatted(PRICE_COLUMN_LENGTH);
final String quantityFormat = "%%%dd".formatted(QUANTITY_COLUMN_LENGTH);
final String importFormat = "%%%d.2f".formatted(IMPORT_COLUMN_LENGTH);

final String rowFormat = "%s %s %s %s%n".formatted(
        nameFormat, priceFormat, quantityFormat, importFormat);

record InvoiceLine(String name, float price, float quantity, float importe) {
}

void main() {
    StringBuilder builder = new StringBuilder();
    Formatter formatter = new Formatter(builder);
    formatter.format(separatorLine);
    formatter.format(headerFormat, "producto", "precio", "cantidad", "importe");
    formatter.format(separatorLine2);
    formatter.format(rowFormat, "Raton", 15.5f, 2, 15.5f * 2);
    formatter.format(rowFormat, "Raton", 15.5f, 2, 15.5f * 2);
    formatter.format(rowFormat, "Raton", 15.5f, 2, 15.5f * 2);
    formatter.format(rowFormat, "Raton", 15.5f, 2, 15.5f * 2);
    formatter.format(separatorLine2);
    formatter.format("Total: %%%d.2f €%%n".formatted(SEPARATOR_LENGTH - 7), 450.25f);
    formatter.format(separatorLine);
    formatter.close();

    IO.println(builder.toString());
}