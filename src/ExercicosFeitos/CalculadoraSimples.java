package ExercicosFeitos;
import java.util.Scanner;

public class CalculadoraSimples {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int a = scan.nextInt();
        System.out.println("Agora, me diga outro número: ");
        int b = scan.nextInt();

        System.out.print("A soma de "+a+" e " +b+ " é: ");
        System.out.println(a+b);
        System.out.print("A subtração de "+a+" e " +b+ " é: ");
        System.out.println(a-b);
        System.out.print("A divisão de "+a+" e " +b+ " é: ");
        System.out.println(a/b);
        System.out.print("A multiplicação de "+a+" e " +b+ " é: ");
        System.out.println(a*b);



    }
}
