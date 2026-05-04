public class Ejercicio1 {
    public static void main(String[] args) {


        int num1, num2;

        System.out.print("Ingrese el primer numero: ");
        num1 = input.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        num2 = input.nextInt();

        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Producto: " + (num1 * num2));
        System.out.println("Diferencia: " + (num1 - num2));

        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("No se puede dividir entre 0");
        }
    }
}