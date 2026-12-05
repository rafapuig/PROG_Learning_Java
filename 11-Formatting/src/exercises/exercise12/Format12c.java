import java.util.Formatter;

final int NAME_COLUMN_LENGTH = 15;
final int PRICE_COLUMN_LENGTH = 7;
final int QUANTITY_COLUMN_LENGTH = 8;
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
        String.format("%s%n", "-".repeat(SEPARATOR_LENGTH));

final String nameHeaderFormat = "%-" + NAME_COLUMN_LENGTH + "S";
final String priceHeaderFormat = "%" + PRICE_COLUMN_LENGTH + "S";
final String quantityHeaderFormat = "%" + QUANTITY_COLUMN_LENGTH + "S";
final String amountHeaderFormat = "%" + AMOUNT_COLUMN_LENGTH + "S";

final String headerFormat = String.join(" ",
        nameHeaderFormat, priceHeaderFormat, quantityHeaderFormat, amountHeaderFormat) + "\n";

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

record InvoiceLine(String name, float price, int quantity) {
    float amount() {
        return price * quantity;
    }
}

void main() {
    InvoiceLine mouse = new InvoiceLine("Raton", 26.5f, 2);
    InvoiceLine monitor = new InvoiceLine("Monitor", 359.9f, 3);
    InvoiceLine keyboard = new InvoiceLine("Teclado", 25.75f, 7);

    InvoiceLine[] invoiceLines = {mouse, monitor, keyboard};

    float total = 0;
    for (InvoiceLine line : invoiceLines) {
        total = total + line.amount();
    }

    StringBuilder table = new StringBuilder();
    Formatter formatter = new Formatter(table);

    formatter.format(separatorLineThick);
    formatter.format(headerFormat, "producto", "precio", "cantidad", "importe");
    formatter.format(separatorLineThin);

    for (int i = 0; i < invoiceLines.length; i++) {
        formatter.format(rowFormat,
                invoiceLines[i].name,
                invoiceLines[i].price,
                invoiceLines[i].quantity,
                invoiceLines[i].amount());
    }

    formatter.format(separatorLineThin);
    formatter.format(totalFormat, total);
    formatter.format(separatorLineThick);

    formatter.close();

    IO.println(table.toString());
}