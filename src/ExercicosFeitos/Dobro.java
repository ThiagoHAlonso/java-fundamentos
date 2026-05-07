package ExercicosFeitos;
import java.util.Scanner;

public class Dobro {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);

        System.out.println("Me diga um número: ");
        float a = num.nextFloat();
        System.out.print("O Dobro de " +a+ " é:");
        System.out.print(a*2);

    }
}
