package biblioteca;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Random;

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
        // scanner p/ ler os dados introduzidos pelo cliente
        Scanner sc = new Scanner(System.in);

        // Definir variáveis
        String caminho = "";
        String nomeSala = "";
        // variáveis para para guardar a quantidade de bilhetes e lugares livres
        int quantidadeBilhetes,lugaresLivres;

        System.out.println("Escolha a sala:");
        System.out.println("1 - Sala Mar");
        System.out.println("2 - Sala Terra");
        System.out.println("3 - Sala Sol");
        System.out.print("Opção: ");

        //ler opcao escolhida
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                caminho = "Files/Sala_Mar.csv";
                nomeSala = "Mar";
                break;

            case 2:
                caminho = "Files/Sala_Terra.csv";
                nomeSala = "Terra";
                break;

            case 3:
                caminho = "Files/Sala_Sol.csv";
                nomeSala = "Sol";
                break;

            default:
                System.out.println("Opção inválida!");
        }

        // Ler o ficheiro escolhido e guarda na matriz
        String[][] matrizSala = lerFicheiroParaMatrizCabecalho(caminho, ";");

        // cria um vetor com as letras das filas da sala
        String[] linhaAlfabeto = {
                "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T",
                "U", "V", "W", "X", "Y", "Z"
        };

        // Mostrar nome e mapa da sala escolhida c/ disponíveis e ocupados
        System.out.println("Sala: " + nomeSala);
        imprimirMapaSala(matrizSala, linhaAlfabeto);

        // contar lugares livres
        lugaresLivres = contarLugaresLivres(matrizSala);

        // valida se qtd é valida
        quantidadeBilhetes = validarQuantidadeBilhetes(sc, lugaresLivres);
        esperarEnter();
    }

    /**
     * Função que permite recomendar filmes ao cliente.
     */
    public static void recomendarFilmes() throws FileNotFoundException {
        // scanner para ler os dados
        Scanner sc = new Scanner(System.in);

        //definir variável
        int idadeCliente,tempoDisponivel,anoMinimo;
        String genero = "";

        // Definir o caminho do ficheiro
        String caminho = "Files/GrandeEcra_Filmes.csv";

        // Ler os filmes do ficheiro e guardar numa matriz
        String[][] matrizFilmes = lerFicheiroParaMatriz(caminho, ";");

        // Mostrar menu
        System.out.println("===== RECOMENDAR FILMES =====");

        // Pedir a idade do cliente
        System.out.print("Introduza a sua idade: ");
        idadeCliente = sc.nextInt();

        // Pedir o género de filme preferido
        System.out.print("Género preferido: ");
        genero = sc.next();

        // Pedir o tempo disponível para assistir ao filme
        System.out.print("Tempo disponível (minutos): ");
        tempoDisponivel = sc.nextInt();

        // Pedir o ano mínimo de lançamento pretendido
        System.out.print("Ano mínimo de lançamento: ");
        anoMinimo = sc.nextInt();

        // Código em construção:
        System.out.println("*******************************************");
        System.out.println("              Em construção...              ");
        System.out.println("*******************************************");

        // Esperar que o cliente pressione Enter
        esperarEnter();
    }

    /**
     * Função que permite realizar um quiz sobre filmes.
     */
    public static void quiz() throws FileNotFoundException {
        Random rd = new Random();

        String[][] todasPerguntas = lerFicheiroParaMatriz("Files/GrandeEcra_Quiz.csv", ";");
        // imprimirMatriz(todasPerguntas);

        int indexSorteado = rd.nextInt(todasPerguntas.length);
        System.out.println("Pergunta com index: " + indexSorteado);

        System.out.println("****************************** PERGUNTA DE CINEMA ******************************");
        System.out.println(todasPerguntas[indexSorteado][0]);

        System.out.println("1. "+todasPerguntas[indexSorteado][1]);
        System.out.println("2. "+todasPerguntas[indexSorteado][2]);
        System.out.println("3. "+todasPerguntas[indexSorteado][3]);
        System.out.println("4. "+todasPerguntas[indexSorteado][4]);

        System.out.print("Resposta: ");

        // Código em construção:
        System.out.println("*******************************************");
        System.out.println("              Em construção...              ");
        System.out.println("*******************************************");

        esperarEnter();
        menuCliente();
    }
}