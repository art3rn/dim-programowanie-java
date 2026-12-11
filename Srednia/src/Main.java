import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner wejscie = new Scanner(System.in)) {
            System.out.println("Podaj liczbę 1:");
            double liczba1 = Double.parseDouble(wejscie.nextLine().replace(',', '.'));
            System.out.println("Podaj liczbę 2:");
            double liczba2 = Double.parseDouble(wejscie.nextLine().replace(',', '.'));
            wyliczSredniaProceduralnie(liczba1, liczba2);
            double wynik = wyliczSredniaFunkcyjnie(liczba1, liczba2);
            System.out.println("Średnia to: " + wynik);
        }
    }

    private static void wyliczSredniaProceduralnie(double liczba1, double liczba2) {
        double srednia = (liczba1 + liczba2) / 2;
        System.out.println("Średnia to: " + srednia);
    }

    private static double wyliczSredniaFunkcyjnie(double liczba1, double liczba2) {
        return (liczba1 + liczba2) / 2;
    }
}
