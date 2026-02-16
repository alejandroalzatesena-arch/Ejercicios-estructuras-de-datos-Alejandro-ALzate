package HashTable;

import java.util.Hashtable;

public class BuscarValor {
    public static void main(String[] args) {
        Hashtable<Integer, String> meses = new Hashtable<>();
        meses.put(1, "Enero");
        if (meses.contains("Enero")) {
            System.out.println("Enero sí está en la tabla.");
        }
    }
}