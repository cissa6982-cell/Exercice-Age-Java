package org.example;

import java.util.Scanner;

public class CalculMoyenne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choix;

        do {
            System.out.print("Combien de notes voulez-vous saisir : ");
            int nombreDeNotes = sc.nextInt();

            double somme = 0;
            for (int i = 1; i <= nombreDeNotes; i++) {
                System.out.print("Saisissez la note n°" + i + " : ");
                double note = sc.nextDouble();
                somme += note;
            }

            double moyenne = somme / nombreDeNotes;
            System.out.println("\n--- Résultats ---");
            System.out.printf("Moyenne : %.2f / 20\n", moyenne);

            // Calcul de la mention
            if (moyenne >= 16) System.out.println("Mention : Très Bien");
            else if (moyenne >= 14) System.out.println("Mention : Bien");
            else if (moyenne >= 12) System.out.println("Mention : Assez Bien");
            else if (moyenne >= 10) System.out.println("Mention : Passable");
            else System.out.println("Mention : Insuffisant");

            System.out.print("\nVoulez-vous recommencer ? (oui/non) : ");
            choix = sc.next();

        } while (choix.equalsIgnoreCase("oui"));

        System.out.println("Au revoir !");
        sc.close();
    }
}