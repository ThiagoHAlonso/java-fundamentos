package ExercicosFeitos;

public class Votação {
    public static void main(String[] args) {

        int idade = 17;

        if (idade < 16) {
            System.out.println("Não pode votar");
        } else if ((idade == 16 || idade == 17) || idade >= 70) {
            System.out.println("Voto opcional");
        } else if (idade >= 18) {
                System.out.println("Voto obrigatório");
        }
    }
}
