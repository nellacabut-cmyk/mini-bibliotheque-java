/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minibibliotheque;
import java.util.ArrayList;
/**
 *
 * @author nella
 */
public class Bibliotheque {
    private ArrayList<Livre> livres;

    public Bibliotheque() {
        this.livres = new ArrayList<>();
    }

    public void ajouterLivre(Livre livre) {
        livres.add(livre);
        System.out.println("Ajouté : " + livre.getTitre());
    }

    public void afficherLivres() {
        System.out.println("--- Liste des livres ---");
        for (Livre livre : livres) {
            System.out.println(livre);
        }
    }

    private Livre trouverLivre(String titre) {
        for (Livre livre : livres) {
            if (livre.getTitre().equalsIgnoreCase(titre)) {
                return livre;
            }
        }
        return null;
    }

    public void emprunterLivre(String titre) {
        Livre livre = trouverLivre(titre);
        if (livre != null) {
            livre.emprunter();
        } else {
            System.out.println("Livre introuvable : " + titre);
        }
    }

    public void rendreLivre(String titre) {
        Livre livre = trouverLivre(titre);
        if (livre != null) {
            livre.rendre();
        } else {
            System.out.println("Livre introuvable : " + titre);
        }
    }
    public void rechercherParTitre(String motCle) {
        System.out.println("--- Résultats de recherche pour : " + motCle + " ---");
        boolean trouve = false;
        for (Livre livre : livres) {
            if (livre.getTitre().toLowerCase().contains(motCle.toLowerCase())) {
                System.out.println(livre);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun livre trouvé.");
        }
    }
}
