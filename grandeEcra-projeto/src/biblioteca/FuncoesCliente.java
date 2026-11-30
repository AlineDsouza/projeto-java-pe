package biblioteca;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static biblioteca.FuncoesBase.*;
import static biblioteca.MenuCliente.menuCliente;

public class FuncoesCliente {

    public static void novoRegisto(){
        //abrir o scanner
        Scanner input = new Scanner(System.in);

        //desclarar variável
        String contacto;

        String nomeUtilizador, emailUtilizador;

        //Leitura de valores
        System.out.println("Digite seu nome de utilizador");
        nomeUtilizador = input.next();
        System.out.println("Digite seu email");
        emailUtilizador = input.next();
        System.out.println("Digite seu número telefónico");
        contacto = input.next();

        System.out.println("===== Cliente, inserido com sucesso =====");
        System.out.println("Nome: " + nomeUtilizador);
        System.out.println("Email: " + emailUtilizador);
        System.out.println("Contacto Telefónico: " + contacto);
        esperarEnter();
    }

    public static void consultarArquivos(String caminho) throws FileNotFoundException {
        File ficheiroConsulta = new File(caminho);
        Scanner sc = new Scanner(ficheiroConsulta);

        System.out.println("========FILMES EM CARTAZ=========");

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }

        esperarEnter();
    }

    public static void pesquisarFilmes() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        // Declarar variável
        String nomeGeneroPesquisa;

        // Ler ficheiro dos filmes
        String[][] matrizFilmes = lerFicheiroParaMatriz("Files/GrandeEcra_Filmes.csv", ";");

        // Pedir género pretendido ao utilizador
        System.out.print("Qual nome o género deseja pesquisar? ");
        nomeGeneroPesquisa = input.nextLine().trim();

        //chamar função que pesquisa por género
        pesquisarFilmeGenero( matrizFilmes,nomeGeneroPesquisa);
        esperarEnter();

    }

    public static void visualizarMapa() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao;
        String caminho = "";
        String nomeSala = "";

        System.out.println("Visualizar mapa de uma sala");
        System.out.println("1 - Mar");
        System.out.println("2 - Terra");
        System.out.println("3 - Sol");

        System.out.print("Escolha a sala: ");

        opcao = input.nextInt();

        switch (opcao){
            case 1:
                caminho = "Files/Sala_Mar.csv";
                nomeSala = "SALA MAR";
                imprimirFicheiro(caminho);
                break;
            case 2:
                caminho = "Files/Sala_Terra.csv";
                nomeSala = "SALA TERRA";
                imprimirFicheiro(caminho);
                break;
            case 3:
                caminho = "Files/Sala_Sol.csv";
                nomeSala = "SALA SOL";
                imprimirFicheiro(caminho);
                break;
            default:
                System.out.println("\nOpção Inválida: " + opcao + "\n");
                break;
        }

        esperarEnter();
        menuCliente();
    }


    public static void reservarBilhetes(){
        System.out.println("teste");
        esperarEnter();
    }
    public static void recomendarFilmes(){
        System.out.println("teste");
        esperarEnter();
    }
    public static void quiz(){
        System.out.println("teste");
        esperarEnter();
    }
}
