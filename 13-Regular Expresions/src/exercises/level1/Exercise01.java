void main() {

    String regex1 = "\\d{5}";
    String regex2 = "[a-z]+";
    String regex3 = "[A-Z]{3,8}";
    String regex4 = "\\w{3}\\d{4}";

    //testRegex5();
    //testRegex6();
    //testRegex7();
    //testRegex8();
}

private static void testRegex5() {

    String regex5 = "([\\w\\d])*";

    IO.println("abc1a22de4".matches(regex5));
    IO.println("abc1a 22de4".matches(regex5));
}

void testRegex6() {

    String regex6 = "(\\d+,)*\\d+";

    IO.println("12,34,567,3,78,10".matches(regex6));
}

void testRegex7() {
    String regex7 = "[A-Z].*\\d";

    IO.println("Rfd2 23ew w4".matches(regex7));
    IO.println("Rfd2 23ew w".matches(regex7));
    IO.println("fd2 23ew w4".matches(regex7));
}

void testRegex8() {
    String regex8 = "[ABC]*";

    IO.println("ABABCCABCA".matches(regex8));
    IO.println("ABADCCABCA".matches(regex8));
    IO.println("ABA CCABCA".matches(regex8));
}