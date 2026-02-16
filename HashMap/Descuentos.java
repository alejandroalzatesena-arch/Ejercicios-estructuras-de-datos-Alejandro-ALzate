package HashMap;
import java.util.HashMap;

public class Descuentos {
    public static void main(String[] args) {
        HashMap<String, Double> precios = new HashMap<>();
        precios.put("Pizza", 20.0);
        precios.put("Soda", 5.0);
        
        precios.replaceAll((k, v) -> v * 0.9);
        System.out.println("Precios con descuento: " + precios);
    }
}