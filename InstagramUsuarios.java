import java.util.Scanner;

public class InstagramUsuarios {
    public static void main(String[] args) {
        // Lista de usuários simulando o banco de dados
        String[] usuarios = {"Ana", "Bruno", "Carlos", "Daniela", "Eduardo"};

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu nome de usuário: ");
        String nome = sc.nextLine();

        // Busca simples no array
        boolean encontrado = false;
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i].equalsIgnoreCase(nome)) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Usuário encontrado! Acesso liberado ✅");
        } else {
            System.out.println("Usuário não encontrado ❌");
        }

        sc.close();
    }
}
