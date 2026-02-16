package HashTable;

import java.util.Hashtable;

public class StockTienda {
    public static void main(String[] args) {
        Hashtable<String, Integer> stock = new Hashtable<>();
        stock.put("Zapatos", 50);
        stock.put("Camisas", 30);
        
        if(stock.get("Zapatos") > 0) {
            System.out.println("Hay " + stock.get("Zapatos") + " zapatos disponibles.");
        }
    }
}