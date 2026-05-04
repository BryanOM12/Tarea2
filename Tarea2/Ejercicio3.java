public class Ejercicio3 {
    public static void main(String[] args) {
        int a;
        int b;
        int c;
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Producto: " + producto);
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);

        System.out.print("Ingrese el primer numero: ");
        a = input.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        b = input.nextInt();

        System.out.print("Ingrese el tercer numero: ");
        c = input.nextInt();

        int suma = a + b + c;
        int producto = a * b * c;
        int promedio = suma / 3;

        int mayor = a;
        int menor = a;

        if (b > mayor) mayor = b;
        if (c > mayor) mayor = c;

        if (b < menor) menor = b;
        if (c < menor) menor = c;

        
    }
}