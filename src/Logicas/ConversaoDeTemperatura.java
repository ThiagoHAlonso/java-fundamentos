package Logicas;
import java.util.Scanner;

public class ConversaoDeTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // FORMULA: F = C × 1.8 + 32

        System.out.println("Digite a temperatura em Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = celsius * 1.8 + 32;

        System.out.println("Temperatura em Fahrenheit: " + fahrenheit);

        sc.close();
    }
}
