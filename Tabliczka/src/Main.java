import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner wejscie = new Scanner(System.in)) {
            System.out.println("Proszę podać liczbę wierszy:");
            if (!wejscie.hasNextInt()) {
                System.out.println("Podaj liczby całkowite.");
                return;
            }
            int wiersze = wejscie.nextInt();
            System.out.println("Proszę podać liczbę kolumn:");
            if (!wejscie.hasNextInt()) {
                System.out.println("Podaj liczby całkowite.");
                return;
            }
            int kolumny = wejscie.nextInt();
            if (wiersze <= 0 || kolumny <= 0) {
                System.out.println("Wymiary muszą być dodatnie.");
                return;
            }
            for (int j = 1; j <= wiersze; j++) {
                for (int i = 1; i <= kolumny; i++) {
                    if (i > 1) System.out.print("\t");
                    System.out.print((long) i * j);
                }
                System.out.println();
            }
        }
    }
}
