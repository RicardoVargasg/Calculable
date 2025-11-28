public class CalculadoraBasica implements Calculable {
    @Override
    public double calcular(double a, double b) {
        System.out.println("Operaciones Basicas");
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));

        if (b != 0) {
            System.out.println(a + " / " + b + " = " + (a / b));
        } else {
            System.out.println("No puedes dividir entre cero.");
        }

        return a + b;
    }
}
