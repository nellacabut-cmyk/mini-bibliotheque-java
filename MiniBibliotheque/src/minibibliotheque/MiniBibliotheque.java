/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minibibliotheque;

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

        biblio.ajouterLivre(new Livre("Le Petit Prince", "Antoine de Saint-Exupéry"));
        biblio.ajouterLivre(new Livre("1984", "George Orwell"));
        biblio.ajouterLivre(new Livre("L'etranger", "Albert Camus"));

        biblio.afficherLivres();

        biblio.emprunterLivre("1984");
        biblio.afficherLivres();

        biblio.rendreLivre("1984");
        biblio.afficherLivres();
    }
}
