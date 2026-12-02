import java.io.FileNotFoundException;
import java.util.Scanner;

import static biblioteca.FuncoesAdmin.loginAdmin;
import static biblioteca.FuncoesBase.*;
import static biblioteca.MenuCliente.menuCliente;
import static biblioteca.MenuAdmin.menuAdmin;

public class MenuAcesso {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            // limpar antes de apresentar o menu
            limparConsole();

            imprimirCabecalho("MENU PRINCIPAL");

            System.out.println("1 - ADMIN");
            System.out.println("2 - CLIENTE");
            System.out.println("0 - SAIR");
            System.out.println("****************************************");

            System.out.println("Digite a opção: ");
            opcao = input.nextInt();

                switch (opcao){
                case 0:
                    limparConsole();
                    // Copyright
                    imprimirFicheiro("Files/GrandeEcra_Copyright.txt");
                    break;
                case 1:
                    limparConsole();
                    System.out.println("-------------------Digite as credenciais ----------------");
                    System.out.print("Username: ");
                    String utilizador = input.next();

                    System.out.print("Password: ");
                    String senha = input.next();

                    // Se o login for válido, entra no menuAdmin()
                    loginAdmin(utilizador, senha);
                    break;
                case 2:
                    limparConsole();
                    //se selecionar adimin
                    menuCliente();
                    break;
                default:
                    System.out.println("\nOpção Inválida: " + opcao + "\n");
                    esperarEnter();
            }

        }while (opcao != 0);
    }

}
