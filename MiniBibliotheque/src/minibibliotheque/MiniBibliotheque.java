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
        Livre livre1 = new Livre("Le Petit Prince", "Antoine de Saint-Exupery");
        Livre livre2 = new Livre("1984", "George Orwell");

        System.out.println(livre1);
        System.out.println(livre2);

        livre1.emprunter();
        System.out.println(livre1);
        livre1.rendre();
        System.out.println(livre1);
    
    }
    
}
