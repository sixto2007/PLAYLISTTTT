/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.main;

/**
 *
 * @author BRANDON
 */
public class Playlist {
    String nombre;
    Cancion[] canciones = new Cancion[20];
    int totalCanciones = 0;

    public Playlist(String nombre) {
        this.nombre = nombre;
    }

    public void agregarCancion(Cancion c) {
        if (totalCanciones < canciones.length) {
            canciones[totalCanciones] = c;
            totalCanciones++;
        } else {
            System.out.println("Playlist llena");
        }
    }

    public void agregarCancion(String titulo, String artista, int duracion) {
        Cancion nueva = new Cancion(titulo, artista, duracion);
        agregarCancion(nueva);
    }

    public void mostrarPlaylist() {
        System.out.println("Playlist: " + nombre);
        for (int i = 0; i < totalCanciones; i++) {
            System.out.println((i + 1) + " - " + canciones[i].titulo);
        }
    }

    public boolean buscarCancion(String titulo) {
        for (int i = 0; i < totalCanciones; i++) {
            if (canciones[i].titulo.equals(titulo)) {
                return true;
            }
        }
        return false;
    }

    public int duracionTotal() {
        int suma = 0;
        for (int i = 0; i < totalCanciones; i++) {
            suma += canciones[i].duracion;
        }
        return suma;
    }

    public Cancion cancionMasLarga() {
        if (totalCanciones == 0) return null;

        Cancion mayor = canciones[0];

        for (int i = 1; i < totalCanciones; i++) {
            if (canciones[i].duracion > mayor.duracion) {
                mayor = canciones[i];
            }
        }
        return mayor;
    }
}