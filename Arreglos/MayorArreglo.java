package Arreglos;

public class MayorArreglo {
    public static void main(String[] args) {
        int[] datos = {5, 12, 8, 25, 3};
        int mayor = datos[0];
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > mayor) mayor = datos[i];
        }
        System.out.println("El número mayor es: " + mayor);
    }
}