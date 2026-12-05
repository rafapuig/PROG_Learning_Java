void main() {
    String regex = "(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)\\S{8,16}";

    String password = "AsDf.123n";
    IO.println(password.matches(regex));
}