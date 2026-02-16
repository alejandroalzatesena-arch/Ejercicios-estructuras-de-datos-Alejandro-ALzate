package Arraylist;
import java.util.ArrayList;

public class EliminarEstudiante {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();
        lista.add("Ana");
        lista.add("Pedro");
        lista.add("Juan");
        
        lista.remove("Pedro"); // Elimina por nombre
        System.out.println("Lista actualizada: " + lista);
    }
}