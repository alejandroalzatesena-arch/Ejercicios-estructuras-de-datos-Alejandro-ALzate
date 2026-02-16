package Arraylist;

import java.util.ArrayList;

public class ListaTareas {
    public static void main(String[] args) {
        ArrayList<String> tareas = new ArrayList<>();
        tareas.add("Estudiar Java");
        tareas.add("Ir al gimnasio");
        tareas.add("Comprar café");
        
        System.out.println("Mis tareas: " + tareas);
    }
}