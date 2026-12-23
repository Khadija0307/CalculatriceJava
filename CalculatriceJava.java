[200~package calculatricejava;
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
    // Etape 4 : Division
    if (nombre2 != 0) {
        double division = nombre1 / nombre2;
        System.out.println("Division : " + division);
    } else {
        System.out.println("Division impossible : division par zéro !");
    }
    // Etape 5 : La Racine Carrée
    if (nombre1 >= 0) {
        double racine = Math.sqrt(nombre1);
        System.out.println("Racine carrée du premier nombre : " + racine);
    } else {
        System.out.println("Impossible de calculer la racine carrée d'un nombre négatif !");
    }
  scanner.close();
  }
}
