import java.util.Scanner;

public class Esercizio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserire una riga di testo");
        String parola1 = scanner.nextLine();
        System.out.println("Inserire una riga di testo");
        String parola2 = scanner.nextLine();
        System.out.println("Inserire una riga di testo");
        String parola3 = scanner.nextLine();
        System.out.println(parola1+ " " + parola2+ " " +parola3);
    }
}
