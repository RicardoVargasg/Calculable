public class MainCalculadora {
    public static void main (String[] args){
        Calculable basica = new CalculadoraBasica();
        Calculable cientifica = new CalculadoraCientifica();

        double a = 67;
        double b = 61;

        System.out.println("Calculadora basica: ");
        basica.calcular(a, b);

        System.out.println("Calculadora Científica: ");
        cientifica.calcular(a, b);
    }
}