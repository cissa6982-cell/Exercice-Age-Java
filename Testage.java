package org.example;
import java.util.Scanner;

public class Testage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int compteur = 0;
        String rep = "O";

        while (rep.equalsIgnoreCase("O")) {
            System.out.print("Entrez votre Nom et Prénom : ");
            String nomComplet = sc.nextLine();

            int age = -1;
            while (age < 0) {
                System.out.print("Entrez votre âge : ");
                if (sc.hasNextInt()) {
                    age = sc.nextInt();
                    sc.nextLine(); // Nettoie le buffer après le nombre
                } else {
                    System.out.println("Erreur : Ce n'est pas un nombre valide !");
                    sc.nextLine(); // Nettoie la mauvaise saisie
                }
            }

            if (age < 12) System.out.println(nomComplet + ", vous êtes mineur.");
            else if (age <= 17) System.out.println(nomComplet + ", vous êtes adolescent.");
            else System.out.println(nomComplet + ", vous êtes majeur.");

            compteur++;

            System.out.print("\nVoulez-vous recommencer ? (O/N) : ");
            rep = sc.nextLine().trim(); // .trim() enlève les espaces inutiles
            System.out.println("---------------------------");
        }

        System.out.println("Vous avez analysé " + compteur + " personnes. Merci !");

        sc.close(); // Ferme le scanner
        System.exit(0); // Tue le processus Java immédiatement
    }
}