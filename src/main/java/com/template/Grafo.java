package com.template;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Grafo {

    private final Map<String, Map<String, Integer>> conexiones;

    public Grafo() {
        conexiones = new HashMap<>();
    }

    public void agregarConexion(String origen, String destino, int peso) {

        conexiones.putIfAbsent(origen, new HashMap<>());
        conexiones.putIfAbsent(destino, new HashMap<>());

        conexiones.get(origen).put(destino, peso);
    }

    public void cargarArchivo(String archivo) {

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(" ");

                if (datos.length == 3) {

                    String inicio = datos[0];
                    String fin = datos[1];
                    int costo = Integer.parseInt(datos[2]);

                    agregarConexion(inicio, fin, costo);
                }
            }

        } catch (IOException e) {
            System.out.println("Error leyendo archivo.");
        }
    }

    public void mostrarConexiones() {

        for (String origen : conexiones.keySet()) {

            System.out.println("Origen: " + origen);

            for (Map.Entry<String, Integer> destino : conexiones.get(origen).entrySet()) {

                System.out.println(
                        "  -> " + destino.getKey() +
                        " | Distancia: " + destino.getValue()
                );
            }
        }
    }

    public Set<String> obtenerNodos() {
        return conexiones.keySet();
    }
}