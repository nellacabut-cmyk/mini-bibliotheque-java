/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minibibliotheque;

/**
 *
 * @author nella
 */
public class Livre {
    private String titre;
    private String auteur;
    private boolean disponible;

    public Livre(String titre, String auteur) {
        this.titre = titre;
        this.auteur = auteur;
        this.disponible = true;
    }

    public String getTitre() {
        return titre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void emprunter() {
        if (disponible) {
            disponible = false;
            System.out.println("Livre emprunté : " + titre);
        } else {
            System.out.println("Déjà emprunté : " + titre);
        }
    }

    public void rendre() {
        disponible = true;
        System.out.println("Livre rendu : " + titre);
    }

    @Override
    public String toString() {
        String etat = disponible ? "Disponible" : "Emprunté";
        return titre + " - " + auteur + " [" + etat + "]";
    }
}
