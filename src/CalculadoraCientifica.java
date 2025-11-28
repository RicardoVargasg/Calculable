public class CalculadoraCientifica implements Calculable {
    @Override
    public double calcular(double a, double b) {
        System.out.println("Operaciones cientificas: ");
        System.out.println(a + " ^ " + b + " = " + Math.pow(a, b));

        if (a <= 0) {
            System.out.println(" √ " + a + " = " + Math.sqrt(a));
        } else {
            System.out.println("No puedes obtener la raiz cuadrada de un negativo");
        }

        return Math.pow(a,b);
    }
}
