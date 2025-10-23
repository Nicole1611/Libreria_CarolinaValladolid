/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libreria_carolinavalladolid;

/**
 *
 * @author SO_LAB1_PC07
 */
public class Libro {
    private String titulo;
    private Autor autor;
    private String genero;
    private double precio;

    public Libro(String titulo, Autor autor, String genero, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.precio = precio;
    }
    
}
