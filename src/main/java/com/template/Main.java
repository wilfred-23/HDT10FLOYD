package com.template;

public class Main {

    public static void main(String[] args) {

        Grafo rutas = new Grafo();

        rutas.cargarArchivo("Lugares.txt");

        System.out.println("===== LISTADO DE RUTAS =====");

        rutas.mostrarConexiones();
    }
}