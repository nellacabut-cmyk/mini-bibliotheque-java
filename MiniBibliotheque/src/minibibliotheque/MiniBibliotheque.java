/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minibibliotheque;
import java.util.Scanner;
/**
 *
 * @author nella
 */
public class MiniBibliotheque {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Bibliotheque biblio = new Bibliotheque();
        biblio.ajouterLivre(new Livre("Le Petit Prince", "Antoine de Saint-Exupery"));
        biblio.ajouterLivre(new Livre("1984", "George Orwell"));
        biblio.ajouterLivre(new Livre("L'Etranger", "Albert Camus"));

        Scanner scanner = new Scanner(System.in);
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=== MENU MINI-BIBLIOTHEQUE ===");
            System.out.println("1. Afficher tous les livres");
            System.out.println("2. Rechercher un livre");
            System.out.println("3. Emprunter un livre");
            System.out.println("4. Rendre un livre");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    biblio.afficherLivres();
                    break;
                case 2:
                    System.out.print("Mot-cle du titre : ");
                    biblio.rechercherParTitre(scanner.nextLine());
                    break;
                case 3:
                    System.out.print("Titre a emprunter : ");
                    biblio.emprunterLivre(scanner.nextLine());
                    break;
                case 4:
                    System.out.print("Titre a rendre : ");
                    biblio.rendreLivre(scanner.nextLine());
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }
        scanner.close();
    }
}
