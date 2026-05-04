public class Ejercicio5 {
    public static void main(String[] args) {

        int numero;

        System.out.print("Ingrese un numero de 5 digitos: ");
        numero = input.nextInt();

        int a1 = numero / 10000;
        numero = numero % 10000;

        int a2 = numero / 1000;
        numero = numero % 1000;

        int a3  = numero / 100;
        numero = numero % 100;

        int a4 = numero / 10;
        int a5 = numero % 10;

        System.out.println(a1 + "   " + a2 + "   " + a3 + "   " + a4 + "   " + a5);
    }
}