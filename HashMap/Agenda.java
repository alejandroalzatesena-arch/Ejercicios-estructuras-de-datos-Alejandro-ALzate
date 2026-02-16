package HashMap;

import java.util.HashMap;

public class Agenda {
    public static void main(String[] args) {
        HashMap<String, String> contactos = new HashMap<>();
        contactos.put("Luis", "300123456");
        contactos.put("Elena", "310987654");
        
        for (String nombre : contactos.keySet()) {
            System.out.println(nombre + " -> " + contactos.get(nombre));
        }
    }
}