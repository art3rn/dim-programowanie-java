public class Main {
    public static void main(String[] args) {
        String imie = "Jan";
        String nazwisko = "Kowalski";
        if (args.length != 2) {
            System.out.println("Proszę podać dokładnie 2 parametry: imię i nazwisko.");
        } else if (args[0].equals(imie) && args[1].equals(nazwisko)) {
            System.out.println("Tu siedzi właściciel");
        } else {
            System.out.println("Przy tym komputerze siedzi " + args[0] + " " + args[1]);
        }
    }
}
