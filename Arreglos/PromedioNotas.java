package Arreglos;

public class PromedioNotas {
    public static void main(String[] args) {
        double[] notas = {4.5, 3.8, 5.0, 2.9, 4.2};
        double suma = 0;
        for (double nota : notas) suma += nota;
        System.out.println("El promedio es: " + (suma / notas.length));
    }
}