public class Main {
    public static void main(String[] args) {
        StringBuilder wynik = new StringBuilder();
        for (int i = 0; i < args.length; i++) {
            if (i > 0) wynik.append(", ");
            wynik.append(args[i]);
        }
        System.out.println(wynik);

        wynik = new StringBuilder();
        for (String liczba : args) {
            if (wynik.length() > 0) wynik.append(", ");
            wynik.append(liczba);
        }
        System.out.println(wynik);
    }
}
