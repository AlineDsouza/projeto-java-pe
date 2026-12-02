package biblioteca;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static biblioteca.FuncoesBase.*;
import static biblioteca.MenuCliente.menuCliente;

public class FuncoesCliente {

    /**
     * Função que permite registar um novo cliente.
     */
    public static void novoRegisto(){
        imprimirCabecalho("NOVO REGISTO");

        //abrir o scanner
        Scanner input = new Scanner(System.in);

        //desclarar variável
        String contacto;

        String nomeUtilizador, emailUtilizador;

        //Leitura de valores
        System.out.println("Nome de utilizador: ");
        nomeUtilizador = input.next();
        System.out.println("Email: ");
        emailUtilizador = input.next();
        System.out.println("Número de telefone: ");
        contacto = input.next();


        System.out.println("----------------------------------------");
        System.out.println("Cliente registado com sucesso!");
        System.out.println("----------------------------------------");
        System.out.println("Nome: " + nomeUtilizador);
        System.out.println("Email: " + emailUtilizador);
        System.out.println("Contacto Telefónico: " + contacto);
        System.out.println("----------------------------------------");
        esperarEnter();
    }

    /**
     * Função que consulta e apresenta os filmes em cartaz.
     * @param caminho Caminho para o ficheiro que contém os filmes
     * @throws FileNotFoundException Se o ficheiro não for encontrado
     */
    public static void consultarArquivos(String caminho) throws FileNotFoundException {
        File ficheiroConsulta = new File(caminho);
        Scanner sc = new Scanner(ficheiroConsulta);

        // ler e apresentar cada linha do ficheiro
        while (sc.hasNextLine()) {
            // guardar a linha lida
            String linha = sc.nextLine();
            //print
            System.out.println(linha);
        }

        esperarEnter();
    }

    /**
     * Função que permite pesquisar filmes por género cinematográfico.
     * @throws FileNotFoundException Se o ficheiro dos filmes não for encontrado
     */
    public static void pesquisarFilmes() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        imprimirCabecalho("PESQUISAR FILMES");
        System.out.println("****************************************");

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

    /**
     * Função que permite visualizar o mapa de uma sala de cinema.
     * @throws FileNotFoundException Se o ficheiro da sala não for encontrado
     */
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

    /**
     *  Função que permite reservar bilhetes para uma sessão de cinema.
     */
    public static void reservarBilhetes() throws FileNotFoundException {
        System.out.println("Em construção...");

        //Escolher a sala
        Scanner sc = new Scanner(System.in);

        //definir variável
        String caminho = "";

        System.out.println("Escolha a sala:");
        System.out.println("1 - Sala Mar");
        System.out.println("2 - Sala Terra");
        System.out.println("3 - Sala Sol");
        System.out.print("Opção: ");

        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                caminho = "Files/Sala_Mar.csv";
                break;

            case 2:
                caminho = "Files/Sala_Terra.csv";
                break;

            case 3:
                caminho = "Files/Sala_Sol.csv";
                break;

            default:
                System.out.println("Opção inválida!");
        }

        // ler matriz da sala
        String[][] matrizSala = lerFicheiroParaMatriz(caminho, ";");

        // mostrar mapa
        // definir string ?????? talvez alfabeto novamente

        // perguntar quantidade de bilhetes
        System.out.print("Quantos bilhetes deseja reservar? ");
        int quantidadeBilhetes = sc.nextInt();

        // validar se existem lugares suficientes

        // pedir fila e numero

        // verificar se esta disponivel

        // atuaizar matriz e guardar ficheiro

        // mostrar reservas concluidas

        esperarEnter();
    }

    /**
     * Função que permite recomendar filmes ao cliente.
     */
    public static void recomendarFilmes(){
        System.out.println("Em construção...");
        esperarEnter();
    }

    /**
     * Função que permite realizar um quiz sobre filmes.
     */
    public static void quiz(){
        System.out.println("Em construção...");
        esperarEnter();
    }
}
