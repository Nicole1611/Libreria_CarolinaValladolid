/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libreria_carolinavalladolid;

import java.util.ArrayList;

/**
 *Autor autor1 = new Autor("Jorge", "Ecuatoriano");
    Autor autor2 = new Autor("Felipe", "Boliviano");
    Autor autor3 = new Autor("Clara", "Venezolana");
    Autor autor4 = new Autor("Vicente", "Colombiano");
    Autor autor5 = new Autor("Ana", "Española");
 * @author SO_LAB1_PC07
 */
public class Biblioteca {
    
    
    ArrayList<Libro> libros =new ArrayList<>();
    public Autor autores[]=new Autor[4];
    for(){
    
    }
    int totalL; 
    public Libro agregarLibro(Libro libro){
        if(totalL !=0){
            libros.add(libro);
            totalL++;
        }
        else{
            System.out.println("No existen libor registrados");
            }
        return libro;
    }
    
    public void mostrarLibros(){
        for (Libro libro : libros) {
            System.out.println("Los libros son los siguientes: "+libro);
        }
    }
}
