package HashTable;

import java.util.Hashtable;

public class Diccionario {
    public static void main(String[] args) {
        Hashtable<String, String> dicc = new Hashtable<>();
        dicc.put("Hello", "Hola");
        dicc.put("World", "Mundo");
        System.out.println("Traducción de Hello: " + dicc.get("Hello"));
    }
}