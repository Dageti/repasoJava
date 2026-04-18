package metodos;

public class CalcularSuma {
    public static void animo() {
        System.out.println("ánimo :)");
    }
    public void sumar(int numero1, int numero2) {
        int resultado = numero1 + numero2;
        System.out.println("Resultado suma: " + resultado);
    }
    public void restar(int numero1, int numero2) {
        int resultado = numero1 - numero2;
        System.out.println("Resultado resta: " + resultado);
    }
    public int multiplicar(int numero1, int numero2) {
        int resultado = numero1 * numero2;
        return resultado;
    }
}
