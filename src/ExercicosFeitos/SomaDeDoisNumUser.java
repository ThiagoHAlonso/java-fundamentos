package ExercicosFeitos;
import java.util.Scanner;

public class SomaDeDoisNumUser {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int A = entrada.nextInt();

        System.out.println("Digite outro: ");
        int B = entrada.nextInt();

        System.out.println("A soma de " +A+ " com " +B+ " É: ");
        System.out.println(A + B);
    }
}
