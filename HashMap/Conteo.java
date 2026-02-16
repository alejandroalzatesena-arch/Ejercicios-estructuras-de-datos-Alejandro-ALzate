package HashMap;

import java.util.HashMap;

public class Conteo {
    public static void main(String[] args) {
        HashMap<String, String> capitales = new HashMap<>();
        capitales.put("España", "Madrid");
        capitales.put("Francia", "París");
        
        capitales.clear(); // Vaciar el mapa
        System.out.println("¿Mapa vacío?: " + capitales.isEmpty());
    }
}