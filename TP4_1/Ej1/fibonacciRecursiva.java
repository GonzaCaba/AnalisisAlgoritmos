package Algoritmos.TP4_1.Ej1;

public class fibonacciRecursiva {
    public static void main(String[] args) {
        int n = 10;
        int resultado = 0;
        double startTime = System.nanoTime();
        resultado = fibonacci(n);
        double endTime = System.nanoTime();
        double tiempoNanoSegundos = endTime - startTime;

        System.out.println("Tiempo: " + tiempoNanoSegundos+"nano");
        System.out.println("Tiempo: " + tiempoNanoSegundos / 1000 + "");
        
        System.out.println("Resultado = "+ resultado);
    }
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        // Paso Recursivo
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
