package biblioteca;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import static biblioteca.MenuCliente.menuCliente;

public class FuncoesBase {

    /**
     *Aguarda que o utilizador pressione a tecla ENTER
     * para continuar a execução do programa.
     */
    public static void esperarEnter() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nPressione ENTER para continuar...");

        input.nextLine();
    }

    /**
     * Limpa o console, imprimindo várias linhas em branco
     * para afastar o conteúdo apresentado anteriormente.
     */
    public static void limparConsole() {

        for (int i = 0; i < 30; i++) {
            System.out.println();
        }

    }

    /**
     *  Lê e apresenta no console o conteúdo de um ficheiro
     *  linha por linha
     * @param caminho caminho do ficheiro a consultar
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static void imprimirFicheiro(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
    }

    /**
     * Função que escreve, num ficheiro, algum conteúdo
     *
     * @param caminho  Caminho para o ficheiro a ser escrito
     * @param conteudo Conteúdo que queremos escrever
     * @throws FileNotFoundException caso não seja possível criar ou abrir o ficheiro
     */
    public static void escreverFicheiro(String caminho, String conteudo) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        PrintWriter pw = new PrintWriter(ficheiro);

        pw.println(conteudo);

        pw.close();
    }

    /**
     * Escreve os valores de uma matriz num ficheiro
     * @param caminho caminho do ficheiro a escrever
     * @param matriz matriz com os dados a guardar
     * @throws FileNotFoundException caso não seja possível criar ou abrir o ficheiro
     */
    public  static void  escreverMatrizParaFicheiro(String caminho, String[][] matriz) throws FileNotFoundException{
        File ficheiro = new File(caminho);
        PrintWriter pw = new PrintWriter(ficheiro);

        //percorrer a matriz
        for (int linha = 0; linha < matriz.length; linha++) { //percorre linha

            for (int coluna = 0; coluna < matriz[linha].length; coluna++) { //percorre coluna

                pw.print(matriz[linha][coluna]);

                if (coluna < matriz[linha].length - 1) {
                    pw.print(";");
                }
            }

            if (linha < matriz.length - 1) {
                pw.println();
            }
        }
        pw.close();
    }

    /**
     * Função que copia o conteúdo de um ficheiro para outro ficheiro
     *
     * @param caminhoOriginal Caminho do ficheiro original (que contém a informação)
     * @param caminhoCopia    Caminho do ficheiro cópia (onde queremos colocar a informação)
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado
     */
    public static void copiarFicheiro(String caminhoOriginal, String caminhoCopia) throws FileNotFoundException {

        File ficheiroOriginal = new File(caminhoOriginal);
        Scanner sc = new Scanner(ficheiroOriginal);

        File ficheiroCopia = new File(caminhoCopia);
        PrintWriter pw = new PrintWriter(ficheiroCopia);

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            pw.println(linhaAtual);
        }

        pw.close();

    }

    /**
     * Conta o número de palavras existentes num ficheiro
     * @param caminho caminho do ficheiro a consultar
     * @return  número total de palavras encontradas no ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static int contarPalavrasFicheiro(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroPalavras=0;

        while (sc.hasNext()){
            numeroPalavras++;
            sc.next();
        }

        return numeroPalavras;

    }

    /**
     * Apresenta os elementos de uma matriz no console,
     * mantendo o cabeçalho quando este existe.
     *
     * @param matriz matriz que contém os dados a apresentar
     */
    public static void imprimirMatriz(String[][] matriz) {

        // Impressão da matriz
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[0].length; coluna++) {
                System.out.print(matriz[linha][coluna] + "\n | ");
            }
            System.out.println();
        }
    }

    /**
     * Conta o número de linhas existentes num ficheiro
     * @param caminho caminho do ficheiro a consultar
     * @return número total de linhas do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static int contarLinhasFicheiro(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroLinhas=0;

        while (sc.hasNextLine()){
            numeroLinhas++;
            sc.nextLine();
        }

        return numeroLinhas;

    }

    /**
     * Conta o número de colunas existentes na primeira linha
     * de um ficheiro, utilizando o separador indicado.
     * @param caminho caminho do ficheiro a consultar
     * @param separador separador utilizado para dividir os campos
     * @return número de colunas encontradas na primeira linha
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static int contarColunasFicheiro(String caminho, String separador) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);
        // Ler a primeira linha do ficheiro (cabeçalho)
        String primeiraLinha = sc.nextLine();

        // Separar os campos pelo separador
        String[] colunas = primeiraLinha.split(separador);

        // Devolver o número de colunas
        return colunas.length;
    }

    /**
     * Lê os dados de um ficheiro e guarda-os numa matriz
     * (sem cabeçalho)
     * @param caminho caminho do ficheiro a ler
     * @param separador separador utilizado para dividir os campos
     * @return matriz com os dados do ficheiro, sem o cabeçalho
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static String[][] lerFicheiroParaMatriz(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhas = contarLinhasFicheiro(caminho);
        int numeroColunas = contarColunasFicheiro(caminho, separador);

        //reserva espaço na matriz apenas para as linhas de dados, sem contar o cabeçalho
        String[][] matrizFilmes = new String[numeroLinhas - 1][numeroColunas];


        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int linhaPreencher = 0;

        // Avançar cabeçalho
        sc.nextLine();


        while (sc.hasNextLine()) {

            String linhaAtual = sc.nextLine();

            matrizFilmes[linhaPreencher] = linhaAtual.split(separador);

            linhaPreencher++;
        }


        return matrizFilmes;
    }

    /**
     * Lê os dados de um ficheiro e guarda-os numa matriz
     * (com cabeçalho)
     * @param caminho caminho do ficheiro a ler
     * @param separador separador utilizado para dividir os campos
     * @return matriz com os dados do ficheiro, incluindo o cabeçalho
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static String[][] lerFicheiroParaMatrizCabecalho(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhas = contarLinhasFicheiro(caminho);
        int numeroColunas = contarColunasFicheiro(caminho, separador);

        String[][] matrizFilmes = new String[numeroLinhas][numeroColunas];


        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int linhaPreencher = 0;


        while (sc.hasNextLine()) {

            String linhaAtual = sc.nextLine();

            matrizFilmes[linhaPreencher] = linhaAtual.split(separador);

            linhaPreencher++;
        }


        return matrizFilmes;
    }

    /**
     * Pesquisa e apresenta os filmes de um determinado género
     * @param matriz matriz que contém os dados dos filmes
     * @param genero género cinematográfico a pesquisar
     */
    public static void pesquisarFilmeGenero(String[][] matriz, String genero){

        System.out.println("Filmes de " + genero);
        int contador = 0;

        for (int linha = 0; linha < matriz.length; linha++){

            if (matriz[linha][2].equalsIgnoreCase(genero)) {
                System.out.println("TÍTULO | " + matriz[linha][1] + " | REALIZADOR | " + matriz[linha][3] + " | ANO | " + matriz[linha][4] + " | DURAÇÃO | " + matriz[linha][5]);
                contador++;
            }
        }
            if (contador == 0) {
                System.out.println("Nenhum filme encontrado para o género: " + genero);
        }
    }

    /**
     * Apresenta o mapa da sala, identificando as filas
     * @param matrizSala matriz que contém a ocupação dos lugares da sala
     * @param linhaAlfabeto vetor com as letras correspondentes às filas
     */
    public static void imprimirMapaSala(String[][] matrizSala, String[] linhaAlfabeto) {

        // percorrer a matriz para apresentar as filas e os lugares
        for (int i = 0; i < matrizSala.length; i++) {

            // apresentar a letra correspondente à fila
            System.out.print("   " + linhaAlfabeto[i] + " ");

            for (int j = 0; j < matrizSala[i].length; j++) {

                //  O para disponível e X para ocupado
                if (matrizSala[i][j].equals("0")) {
                    System.out.print(" O ");
                } else {
                    System.out.print(" X ");
                }
            }

            System.out.println();
        }
    }

    /**
     * Apresenta as estatísticas da ocupação da sala
     * @param lotacaoTotal número total de lugares da sala
     * @param lugarDisponivel número de lugares disponíveis
     * @param lugarOcupado número de lugares ocupados
     * @param taxaOcupacao taxa de ocupação da sala
     */
    public static void imprimirEstatisticas(int lotacaoTotal, int lugarDisponivel, int lugarOcupado, int taxaOcupacao) {

        // apresentar mensagem
        System.out.println("\nO - Disponível | X - Ocupado");

        // apresentar estatísticas
        System.out.println("Lotação: " + lotacaoTotal + " | Disponíveis: " + lugarDisponivel + " | Ocupados: " + lugarOcupado);
    }

    /**
     * Repõe todos os lugares da matriz da sala para disponíveis
     * @param matrizSala matriz que contém a ocupação dos lugares da sala
     */
    public static  void resetarMatriz(String[][] matrizSala){

        int  lugaresLibertados = 0;

        // Percorrer a matriz e reseta
        for (int linha = 0; linha < matrizSala.length; linha++) {
            for (int coluna = 0; coluna < matrizSala[linha].length; coluna++) {

                // conta lugares ocupados
                if (matrizSala[linha][coluna].equals("1")) {
                    lugaresLibertados++;
                }

                // reseta lugar
                matrizSala[linha][coluna] = "0";
            }
        }
        System.out.println(lugaresLibertados + " lugares libertados.");
    }

    /**
     * Apresenta o cabeçalho do programa GrandeEcra
     * @param titulo  título a apresentar no cabeçalho
     */
    public static void imprimirCabecalho(String titulo) {

        System.out.println();
        System.out.println("****************************************");
        System.out.println("*             GRANDEECRA              *");
        System.out.println("*       GRANDES HISTÓRIAS...         *");
        System.out.println("****************************************");
        System.out.println();
        System.out.println("             " + titulo);
        System.out.println();
    }

    public static int contarLugaresLivres(String[][] matrizSala) throws FileNotFoundException {

        //conta lugares disponiveis
        int lugaresLivres = 0;

        for (int linha = 0; linha < matrizSala.length; linha++) {
            for (int coluna = 0; coluna < matrizSala[linha].length; coluna++) {

                if (matrizSala[linha][coluna].equals("0")) {
                    lugaresLivres++;
                }

            }
        }
        // Verificar se a sala está cheia
        if (lugaresLivres == 0) {
            System.out.println("Sala cheia!");
            esperarEnter();
            menuCliente();
        }
        return lugaresLivres;
    }

    public static int validarQuantidadeBilhetes(Scanner sc, int lugaresLivres) {

        System.out.print("Quantidade de bilhetes: ");
        int quantidadeBilhetes = sc.nextInt();

        while (quantidadeBilhetes <= 0 || quantidadeBilhetes > lugaresLivres) {

            System.out.println("Quantidade inválida ou lugares insuficientes!");

            System.out.print("Quantidade de bilhetes: ");
            quantidadeBilhetes = sc.nextInt();
        }

        return quantidadeBilhetes;
    }
}
