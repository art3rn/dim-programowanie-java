public class Main {
    public static void main(String[] args) {
        int liczba = 1;
        float fLiczba = 7.1f;
        double dLiczba = 5.2;
        boolean bZmienna = true;
        String tekst = "Jakiś tekst";
        String tekstO = new String("Inny tekst");
        System.out.println("int: " + liczba);
        System.out.println("float: " + fLiczba);
        System.out.println("double: " + dLiczba);
        System.out.println("boolean: " + bZmienna);
        System.out.println("Tu mamy " + tekst + ", a tu jest " + tekstO);
        if (args.length == 2) {
            System.out.println(args[0]);
            System.out.println(args[1]);
        } else {
            System.out.println("Aby wypisać argumenty, podaj dokładnie 2 parametry.");
        }
    }
}
