public class Ejercicio2 {
    public static void main(String[] args) {

        int num1;
        int num2;

        System.out.print("Ingrese el primer numero: ");
        num1 = input.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        num2 = input.nextInt();

        if (num1 > num2) {
            System.out.println(num1 + " es mas grande");
        } else if (num2 > num1) {
            System.out.println(num2 + " es mas grande");
        } else {
            System.out.println("Estos numeros son iguales");
        }
    }
}