package ExercicosFeitos;
import java.util.Scanner;

public class Soma {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = 0;
        int b = 0;

        System.out.println("Digite um número: ");
        a = scan.nextInt();

        System.out.println("Digite outro: ");
        b = scan.nextInt();

        System.out.println("A soma de " +a+ " com " +b+ "É igual a " +a+b);

        scan.close();
    }
}
