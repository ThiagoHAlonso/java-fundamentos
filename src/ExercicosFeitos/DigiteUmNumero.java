package ExercicosFeitos;
import java.util.Scanner;

public class DigiteUmNumero {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num = entrada.nextInt();

        if (num % 2 == 0) {
            System.out.println("Par!");
        } else {
            System.out.println("ímpar");
        }




    }
}
