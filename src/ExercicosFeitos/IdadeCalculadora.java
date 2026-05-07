package ExercicosFeitos;
import java.sql.SQLOutput;
import java.util.Scanner;

public class IdadeCalculadora {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite seu nome ");
        String nome = entrada.nextLine();

        System.out.println("Digite o ano que voce nasceu");
        int ano = entrada.nextInt();
        int idade = 2025 - ano;

        System.out.println("Olá," +nome+ " Você nasceu em " +ano+ " logo você tem " +idade+ " anos de vida");

        entrada.close();

    }
}
