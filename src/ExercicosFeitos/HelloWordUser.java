package ExercicosFeitos;
import java.util.Scanner;

public class HelloWordUser {
    public static void main(String[] args) {
     Scanner entrada = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = entrada.next();

        System.out.println("Olá " +nome+ " Bem vindo ao mundo java");
    }
}
