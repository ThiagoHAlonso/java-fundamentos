package ExercicosFeitos;

import java.util.Scanner;

public class FahrenheirtParaCelsius {
    public static void main(String[] args) {
        Scanner count = new Scanner (System.in);
        System.out.println("Digite o número em fahrenheit: ");
        double fahrenheit = count.nextDouble();

        double celsius = (fahrenheit - 32) / 1.8;

        System.out.println("esta temperatura correponde a " +celsius+ " graus em celsius");

        count.close();

    }
}
