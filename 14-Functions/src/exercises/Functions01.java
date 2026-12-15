double sum(int a, int b) {
    return a + b;
}

double divide(double a, double b) {
    return a / b;
}

int multiply(int a, int b) {
    return a * b;
}

int subtract(int a, int b) {
    return a - b;
}


void main() {
    double op1 = Double.parseDouble(IO.readln("Operando 1: "));
    double op2 = Double.parseDouble(IO.readln("Operando 2: "));

    double sumResult = sum((int) op1, (int) op2);
    IO.println(sumResult);

    if(op2 != 0.0) {
        double divideResult = divide(op1, op2);
        IO.println(divideResult);
    }
}