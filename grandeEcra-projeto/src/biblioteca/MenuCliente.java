package biblioteca;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static biblioteca.FuncoesBase.*;
import static biblioteca.FuncoesCliente.*;

public class MenuCliente {
    public static void menuCliente() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao;
        do {
            // limpar antes de apresentar o menu
            limparConsole();

            System.out.println("=========== MENU CLIENTE ===========");
            System.out.println("1 - Novo registo");
            System.out.println("2 - Consultar cartaz cinematografico");
            System.out.println("3 - Pesquisar filmes ");
            System.out.println("4 - Visualizar mapa de uma sala");
            System.out.println("5 - Reservar bilhetes ");
            System.out.println("6 - Recomendar filmes");
            System.out.println("7 - Quiz cinematografico");
            System.out.println("0 - Voltar");


            System.out.println("Digite a opção: ");
            opcao = input.nextInt();

            switch (opcao){
                case 0:
                    limparConsole();
                    System.out.println("Voltar ao menu principal");
                    return;
                case 1:
                    limparConsole();
                    System.out.println("Novo registo");
                    novoRegisto();
                    break;
                case 2:
                    limparConsole();
                    System.out.println("Consultar cartaz cinematografico ");
                    try {
                        consultarArquivos("Files/GrandeEcra_Cartaz.txt");
                    } catch (FileNotFoundException exception){
                        System.out.println("Cartaz não encontrado");
                        esperarEnter();
                    }

                    break;
                case 3:
                    limparConsole();
                    //System.out.println("Pesquisar filmes");
                    pesquisarFilmes();
                    break;
                case 4:
                    limparConsole();
                    visualizarMapa();
                    break;
                case 5:
                    limparConsole();
                    System.out.println("Reservar bilhetes");
                    reservarBilhetes();
                    break;
                case 6:
                    limparConsole();
                    System.out.println("Recomendar filmes");
                    recomendarFilmes();
                    break;
                case 7:
                    limparConsole();
                    System.out.println("Quiz cinematografico ");
                    quiz();
                    break;
                default:
                    System.out.println("\nOpção Inválida: " + opcao + "\n");
                    esperarEnter();
                    break;
            }

        }while (opcao != 0);
    }
}