package com.template;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class GrafoTest {

    private final Map<String, Map<String, Integer>> conexiones;

    public GrafoTest() {
        conexiones = new HashMap<>();
    }

    public void agregarConexion(String origen, String destino, int peso) {

        conexiones.putIfAbsent(origen, new HashMap<>());
        conexiones.putIfAbsent(destino, new HashMap<>());

        conexiones.get(origen).put(destino, peso);
    }

    public Set<String> obtenerNodos() {
        return conexiones.keySet();
    }
}