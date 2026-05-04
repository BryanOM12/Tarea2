public class Ejercicio4 {
    public static void main(String[] args) {

        int num;
        int mayor;
        int menor;

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);

        System.out.print("Ingrese un numero: ");
        num = input.nextInt();

        mayor = num;
        menor = num;

        for (int i = 1; i < 5; i+) {
            System.out.print("Ingrese otro numero: ");
            num = input.nextInt();

            if (num > mayor) {
                mayor = num;
            }

            if (num < menor) {
                menor = num;
            }
        }

        
    }
}