package Arraylist;

import java.util.ArrayList;

public class Reemplazar {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Pera");
        frutas.set(1, "Mango"); // Cambia Pera por Mango
        System.out.println("Lista: " + frutas);
    }
}