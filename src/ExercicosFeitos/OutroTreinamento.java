package ExercicosFeitos;
import java.util.Scanner;

public class OutroTreinamento {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Me dê a primeira nota: " );
        int a = entrada.nextInt();

        System.out.println("Agora me dê a segunda nota: ");
        int b = entrada.nextInt();

        System.out.println("Me dê a terceira nota: ");
        int c = entrada.nextInt();

        System.out.println("A media de " +a+ "+" +b+"+" +c+ " é: " );
        System.out.println((a+b+c) /3);


    }
}
