package metodos;

public class Main {
    public static void main(String[] args) {
        CalcularSuma.animo();
        CalcularSuma calcular = new CalcularSuma();
        calcular.sumar(1,2);
        calcular.restar(3,2);
        calcular.multiplicar(5,5);
        System.out.println("Resultado multiplicacion: " + calcular.multiplicar(5,5));
    }
}
