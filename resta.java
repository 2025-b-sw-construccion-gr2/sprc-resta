import java.util.Scanner;
public class resta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextInt();
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextInt();
        double suma = num1 - num2;
        System.out.println("La resta de " + num1 + " y " + num2 + " es: " + suma);
        scanner.close();
    }
}
