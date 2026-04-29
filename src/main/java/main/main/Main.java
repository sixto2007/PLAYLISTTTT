/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.main;

/**
 *
 * @author BRANDON
 */
public class Main {
    public static void main(String[] args) {

        Playlist p = new Playlist("Rock");

        p.agregarCancion("Numb", "Linkin Park", 200);
        p.agregarCancion("Bohemian Rhapsody", "Queen", 350);
        p.agregarCancion("Enter Sandman", "Metallica", 330);

        p.mostrarPlaylist();

        System.out.println("Duracion total: " + p.duracionTotal());

        System.out.println("Existe Numb: " + p.buscarCancion("Numb"));

        Cancion larga = p.cancionMasLarga();
        System.out.println("Cancion mas larga: " + larga.titulo);
    }
}