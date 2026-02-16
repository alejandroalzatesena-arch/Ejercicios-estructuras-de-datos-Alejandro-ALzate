package Arreglos;

public class InvertirArreglo {
    public static void main(String[] args) {
        String[] colores = {"Rojo", "Azul", "Verde"};
        System.out.println("Arreglo invertido:");
        for (int i = colores.length - 1; i >= 0; i--) {
            System.out.println(colores[i]);
        }
    }
}