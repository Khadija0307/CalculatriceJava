package calculatricejava;
import java.util.Scanner;
public class CalculatriceJava {
[200~public static void main(String[] args) {
        // Etape 1
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le premier nombre : ");
        double nombre1 = Double.parseDouble(scanner.nextLine());
        System.out.print("Entrez le deuxième nombre : ");
        double nombre2 = Double.parseDouble(scanner.nextLine());

        System.out.println("\n--- Résultats ---");

        // Addition
        double addition = nombre1 + nombre2;
        System.out.println("Addition : " + addition);

        scanner.close();
    }
}
