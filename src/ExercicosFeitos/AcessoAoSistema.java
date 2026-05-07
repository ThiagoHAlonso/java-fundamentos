package ExercicosFeitos;

public class AcessoAoSistema {
    public static void main(String[] args) {
        char senha = 12;
        if (senha != 1234) {
            System.out.println("Senha inválida");
        }else{
            System.out.println("Acesso permitido");
        }
    }
}