package calculatricejava;
import java.util.Scanner;
public class CalculatriceJava {
public static void main(String[] args) {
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
      // Etape 2
      // Soustraction
      double soustraction = nombre1 - nombre2;
        System.out.println("Soustraction : " + soustraction);
      // Etape 3 : Multiplication
      double multiplication = nombre1 * nombre2;
        System.out.println("Multiplication : " + multiplication);
      scanner.close();
}
}
