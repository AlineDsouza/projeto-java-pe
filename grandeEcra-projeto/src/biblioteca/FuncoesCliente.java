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

        // criação das variáveis p utilizar no projeto
        int opcao;
        int taxaOcupacao = 0;
        int lugarOcupado = 0, lugarDisponivel = 0 ;

        String caminho = "";
        String nomeSala = "";


        // alfabeto para  identificar as linhas na matriz
        String [] linhaAlfabeto = {"A","B","C","D","E","F","G","H","I","J","K","L",
                "M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};

        // opções de salas
        System.out.println("Visualizar mapa de uma sala");
        System.out.println("1 - Mar");
        System.out.println("2 - Terra");
        System.out.println("3 - Sol");

        // utilizador escolhe a sala
        System.out.print("Escolha a sala: ");
        opcao = input.nextInt();

        // identificar a sla de escolha do utilizador
        switch (opcao){
            case 1:
                caminho = "Files/Sala_Mar.csv";
                nomeSala = "SALA MAR";
                break;
            case 2:
                caminho = "Files/Sala_Terra.csv";
                nomeSala = "SALA TERRA";
                break;
            case 3:
                caminho = "Files/Sala_Sol.csv";
                nomeSala = "SALA SOL";
                break;
            default:
                System.out.println("\nOpção Inválida: " + opcao + "\n");
        }

        // ler o ficheiro para uma matriz
        String[][] matrizSala = lerFicheiroParaMatriz(caminho, ";");

        //  percorrer a matriz para contar os lugares disponíveis e ocupados
        for (int i = 0; i < matrizSala.length; i++) {

            for (int j = 0; j < matrizSala[i].length; j++) {

                //  analisa cada lugar aqui (disponivel ou ocupado)
                if (matrizSala[i][j].equals("0")) {
                    lugarDisponivel++;
                } else {
                    lugarOcupado++;
                }
            }
        }

        // calcular a lotação total
        int lotacaoTotal = lugarOcupado + lugarDisponivel;

        // calcular a taxa de ocupação
        taxaOcupacao = lugarOcupado / lotacaoTotal * 100;

            //apresentar mapa sala
            System.out.println("\n          " + nomeSala);
            System.out.println("             ECRA");
            System.out.println("      =================");

            // apresentar números dos lugares

                System.out.print("     ");

                for (int j = 0; j < matrizSala[0].length; j++) {
                    System.out.print((j + 1) + "  ");
                }

                System.out.println();

        // chamar função para apresentar o mapa
        imprimirMapaSala(matrizSala, linhaAlfabeto);

        // chamar função para apresentar as estatísticas
        imprimirEstatisticas(lotacaoTotal, lugarDisponivel, lugarOcupado, taxaOcupacao);

        esperarEnter();
        menuCliente();
    }


    public static void reservarBilhetes(){
        System.out.println("Em construção...");
        esperarEnter();
    }
    public static void recomendarFilmes(){
        System.out.println("Em construção...");
        esperarEnter();
    }
    public static void quiz(){
        System.out.println("Em construção...");
        esperarEnter();
    }
}
