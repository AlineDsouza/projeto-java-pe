package biblioteca;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FuncoesBase {

    public static void esperarEnter() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nPressione ENTER para continuar...");

        input.nextLine();
    }

    public static void imprimirFicheiro(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
    }

    //função mantém o cabeçalho
    public static void imprimirMatriz(String[][] matriz) {

        // Impressão da matriz
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[0].length; coluna++) {
                System.out.print(matriz[linha][coluna] + "\n | ");
            }
            System.out.println();
        }
    }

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

    // sem cabeçalho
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

    // com cabeçalho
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

    public static void imprimirEstatisticas(int lotacaoTotal, int lugarDisponivel, int lugarOcupado, int taxaOcupacao) {

        // apresentar mensagem
        System.out.println("\nO - Disponível | X - Ocupado");

        // apresentar estatísticas
        System.out.println("Lotação: " + lotacaoTotal + " | Disponíveis: " + lugarDisponivel + " | Ocupados: " + lugarOcupado);
    }

}
