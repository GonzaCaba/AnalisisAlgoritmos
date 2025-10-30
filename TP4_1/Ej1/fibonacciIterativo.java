package Algoritmos.TP4_1.Ej1;


public class fibonacciIterativo {
    
    public static void main(String[] args) {
        int n = 10;
        int a = 0, b = 1, resultado = 0;

        double startTime = System.nanoTime();

        if (n == 0) {
            resultado = 0;
        } else if(n == 1) {
            resultado = 1;
        }else{
            for (int i = 2; i <= n; i++) {
                resultado = a + b;
                a = b;
                b = resultado;
            }
        }

        double endTime = System.nanoTime();
        double tiempoNanoSegundos = endTime - startTime;

        System.out.println("Tiempo: " + tiempoNanoSegundos+"nano");
        System.out.println("Tiempo: " + tiempoNanoSegundos / 1000 + "");

        System.out.println("Resultado = "+ resultado);
    }
}