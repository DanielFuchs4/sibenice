import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String slovo = "OPICE";
        String zkryteSlovo = "-----";
        char pismeno;
        int vysledek = 0;

        System.out.println("Hra Šibenice");
        System.out.println();
        System.out.println(zkryteSlovo);
        char[] znaky = zkryteSlovo.toCharArray();

        while (vysledek < slovo.length()) {

            System.out.println();

            System.out.print("Tvoje písmeno:");
            pismeno = sc.nextLine().toUpperCase().charAt(0);
            if (slovo.contains(pismeno + "")) {
                System.out.println("Správně!!!");
                znaky[slovo.indexOf(pismeno)] = pismeno;

                System.out.println();

                System.out.println(znaky);

            }
            vysledek++;
        }
    }

}