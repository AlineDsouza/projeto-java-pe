package biblioteca;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.PrintWriter;

import static biblioteca.FuncoesBase.*;
import static biblioteca.MenuAdmin.menuAdmin;
public class FuncoesAdmin {

    /**
     * Função que permite realizar o login de um administrador.
     * @param utilizador Nome de utilizador do administrador
     * @param senha Senha do administrador
     */
    public static void loginAdmin(String utilizador, String senha){
        System.out.println("\n===== BEM VINDO(A) ADMIN =====");

        // cria variável para verificar se login é valido
        boolean isLoginValido = false;

        try {
            // Ler o ficheiro com logins e senhas para uma matriz
            String[][] matrizLoginFich = lerFicheiroParaMatrizCabecalho("Files/GrandeEcra_AdminLogin.csv", ";");

            // Percorrer a matriz
            for (int linha = 0; linha < matrizLoginFich.length; linha++) {

                // Verificar utilizador e senha
                if (matrizLoginFich[linha][0].equals(utilizador)
                        && matrizLoginFich[linha][1].equals(senha)) {

                    isLoginValido = true;
                }
            }

            // Verificar se o login é válido
            if (isLoginValido) {
                menuAdmin();
            } else {
                System.out.println("Credenciais inválidas!");
            }

        } catch (FileNotFoundException e) {
            //System.out.println("Algo não correu bem! Clique ENTER para voltar ao o menu inicial... \n");

            System.out.println("Erro ao encontrar o ficheiro!");
            System.out.println(e.getMessage());
            esperarEnter();
        }

    }

    /**
     * Função que permite ao administrador consultar os ficheiros do projeto.
     * @throws FileNotFoundException Se o ficheiro selecionado não for encontrado
     */
    public static void consultarFicheiros() throws FileNotFoundException {

        //submenu com os nove ficheiros do projeto
        Scanner input = new Scanner(System.in);
        int opcao;
        String caminho;

        //submenu com os ficheiros
        do {
            System.out.println("\n===== CONSULTAR FICHEIROS =====");
            System.out.println("1 - GrandeEcra_Bilhetes.csv");
            System.out.println("2 - GrandeEcra_Filmes.csv");
            System.out.println("3 - GrandeEcra_AdminLogin.csv");
            System.out.println("4 - GrandeEcra_Quiz.csv");
            System.out.println("5 - Sala_Mar.csv");
            System.out.println("6 - Sala_Terra.csv");
            System.out.println("7 - Sala_Sol.csv");
            System.out.println("8 - GrandeEcra_Cartaz.txt");
            System.out.println("9 - GrandeEcra_Copyright.txt");
            System.out.println("0 - Voltar");

            System.out.print("Escolha uma opção: ");
            opcao = input.nextInt();
            caminho = "";

        // administrador escolhe uma opção
            switch (opcao){
                case 0:
                    System.out.println("A voltar ao menu ADMIN...");
                break;
                case 1:
                    caminho = "Files/GrandeEcra_Bilhetes.csv";
                    break;

                case 2:
                    caminho = "Files/GrandeEcra_Filmes.csv";
                    break;

                case 3:
                    caminho = "Files/GrandeEcra_AdminLogin.csv";
                    break;

                case 4:
                    caminho = "Files/GrandeEcra_Quiz.csv";
                    break;

                case 5:
                    caminho = "Files/Sala_Mar.csv";
                    break;

                case 6:
                    caminho = "Files/Sala_Terra.csv";
                    break;

                case 7:
                    caminho = "Files/Sala_Sol.csv";
                    break;

                case 8:
                    caminho = "GrandeEcra_Ficheiros/GrandeEcra_Cartaz.txt";
                    break;

                case 9:
                    caminho = "GrandeEcra_Ficheiros/GrandeEcra_Copyright.txt";
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        //Imprimir o conteúdo completo desse ficheiro, incluindo o cabeçalho, quando existir
            if (opcao >= 1 && opcao <= 9){
                System.out.println("\n===== CONTEÚDO DO FICHEIRO SELECIONADO =====");

                imprimirFicheiro(caminho);
            }

            esperarEnter();
        } while (opcao != 0);
    }

    /**
     * Apresenta as estatísticas das vendas de bilhetes,
     * @throws FileNotFoundException caso o ficheiro de bilhetes não seja encontrado
     */
    public static void estatisticasVendas() throws FileNotFoundException {
        imprimirCabecalho("ESTATÍSTICAS GERAIS DE VENDAS");
        // criar caminho para o ficheiro de bilhetes
        String caminho = "Files/GrandeEcra_Bilhetes.csv";

        String[][] matrizBilhetes = lerFicheiroParaMatriz(caminho, ";");

        // variáveis para as estatísticas
        //  total de bilhetes igual ao número de linhas da matriz
        double totalBilhetesVendidos = matrizBilhetes.length;
        double receitaTotal = 0;
        double valorMedioPorBilhete = 0;

        for (int i = 0; i < matrizBilhetes.length; i++) {
            receitaTotal = receitaTotal + Double.parseDouble(matrizBilhetes[i][10]);
        }

        // calcular valor médio
        if(totalBilhetesVendidos > 0){
            valorMedioPorBilhete = receitaTotal / totalBilhetesVendidos;
        } else {
            System.out.println(" Sem bilhetes vendidos... ");
        }

        // apresentar estatísticas
        System.out.println(" Total de bilhetes vendidos: " + totalBilhetesVendidos);
        System.out.println("Receito total: " + receitaTotal + " €");
        System.out.println("Valor médio por bilhete: " + valorMedioPorBilhete + " €");
        esperarEnter();
    }

    /**
     * Calcula e apresenta a receita total e a quantidade de bilhetes vendidos
     * para cada sala (Mar, Terra e Sol), com base no ficheiro de bilhetes.
     * @throws FileNotFoundException caso o ficheiro de bilhetes não seja encontrado
     */
    public static void receitaSala() throws FileNotFoundException {
        // cria caminho
        String caminho = "Files/GrandeEcra_Bilhetes.csv";
        System.out.println("teste receita sala func");

        //ler ficheiro para uma matriz
        String[][] matrizBilhetesReceita = lerFicheiroParaMatriz(caminho,";");

        // variével sala MAR
        int bilheteMar = 0;
        double receitaMar = 0;

        //variével sala TERRA
        int bilheteTerra = 0 ;
        double receitaTerra = 0;

        //variável sala SOL
        int bilheteSol = 0;
        double receitaSol = 0;

        // percorre a matriz
        for (int i = 0; i < matrizBilhetesReceita.length ; i++) {

            //pega o nome da sala
            String nomeSala = matrizBilhetesReceita[i][6];

            //pega o valor do bilhete
            double valorBilhete = Double.parseDouble(matrizBilhetesReceita[i][10]);

            // recebe sala e calcula receita

            switch (nomeSala){
                case "Mar":
                    receitaMar = receitaMar + valorBilhete;
                    bilheteMar++;
                    break;
                case "Terra":
                    receitaTerra = receitaTerra + valorBilhete;
                    bilheteTerra++;
                    break;
                case "Sol":
                    receitaSol = receitaSol + valorBilhete;
                    bilheteSol++;
                    break;
                default:
                    System.out.println("Sala não encontrada: " + nomeSala);
            }

        }
        // apresentar os resultados
        System.out.println("\n--- RECEITA POR SALA ---");

        // Sala Mar
        System.out.println("================================");
        System.out.println("Sala Mar: ");
        System.out.println("Bilhetes vendidos: " + bilheteMar);
        System.out.println("Receita total: " + receitaMar + " €\n");

        // Sala Terra
        System.out.println("================================");
        System.out.println("Sala Terra:");
        System.out.println("Bilhetes vendidos: " + bilheteTerra);
        System.out.println("Receita total: " + receitaTerra + " €\n");

        // Sala Sol
        System.out.println("================================");
        System.out.println("Sala Sol:");
        System.out.println("Bilhetes vendidos: " + bilheteSol);
        System.out.println("Receita total: " + receitaSol + " €\n");

        esperarEnter();
    }

    /**
     * Calcula e apresenta a quantidade de bilhetes vendidos (valor dado pelo utilizador)
     * @throws FileNotFoundException caso o ficheiro de bilhetes não seja encontrado
     */
    public static void receitaFilme() throws FileNotFoundException {
        // criar caminho
        String caminho = "Files/GrandeEcra_Bilhetes.csv";

        //ler todos bilhetes vendidos
        String[][] matrizBilhetesReceita = lerFicheiroParaMatriz(caminho, ";");

        //definir varáreis a ser utilizadas no projeto
        String nomeFilme = "";
        int numeroBilhetes = 0;
        double receitaTotal = 0;

        // solicitar título ao utilizador
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o título do filme: ");
        String tituloFilme = input.nextLine();

        //contar quantidade de bilhetes
        for (int i = 0; i < matrizBilhetesReceita.length; i++) {
            // recebe nome do filme
            nomeFilme = matrizBilhetesReceita[i][5];

            // verifica se é igual ao filme escolhido pleo utilizador
            if(nomeFilme.equalsIgnoreCase(tituloFilme)){

                // conta quantidade de bilhetes
                numeroBilhetes++;

                // pega o valor do bilhete
                double valorBilhete = Double.parseDouble(matrizBilhetesReceita[i][10]);

                // soma o valor dos bilhetes
                receitaTotal = receitaTotal + valorBilhete;
            }
        }

        // se não houver vendas para esse filme, avisar utilizador
        if (numeroBilhetes < 1){
            System.out.println("Não foram vendidos bilhetes para este filme...");
        } else {
            // mostra resultados
            System.out.println("\n--- RECEITA POR FILME ---");
            System.out.println("================================");
            System.out.println("Filme: " + tituloFilme);
            System.out.println("Bilhetes vendidos: " + numeroBilhetes);
            System.out.println("Receita total: " + receitaTotal + " €");
        }

        esperarEnter();
    }

    /**
     * Apresenta top 3 filmes com maior receita
     */
    public static void topFilmesMaiorReceita() throws FileNotFoundException {
        // ler os dados
        Scanner sc = new Scanner(System.in);

        // caminho do ficheiro
        String caminho = "Files/GrandeEcra_Filmes.csv";

        // ficheiro e guardar numa matriz
        String[][] matrizFilmes = lerFicheiroParaMatriz(caminho, ";");

        //  menu
        System.out.println("===== TOP 3 FILMES COM MAIOR RECEITA =====");

        // código em contrução
        System.out.println("****************************************");
        System.out.println("           Em construção...             ");
        System.out.println("****************************************");

        esperarEnter();
    }

    /**
     * Permite repor a lotação de uma sala
     * @throws FileNotFoundException caso o ficheiro da sala não seja encontrado
     */
    public static void resetarLotacaoSala() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        // iniciar variáveis
        int opcao,numeroLinhas, numeroColunas, lotacaoTotal;

        String caminho = "";
        String nomeSala = "";
        String confirmacao = "";

        // menu escolher sala
        System.out.println("Resetar lotação de uma sala");
        System.out.println(" 1 - Mar | 2 - Terra | 3 - Sol ");
        System.out.print("Sala a resetar: ");
        opcao = input.nextInt();

        // identificar sala escolhida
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
                break;
        }

        //pedir confimação s/n
        System.out.print("Confirma a reposição da lotação? (S/N): ");
        confirmacao = input.next();

        //verifica confirmação
        if (confirmacao.equalsIgnoreCase("S")) {

            // Contar linhas e colunas (utilizado lotação total da sala)
            numeroLinhas = contarLinhasFicheiro(caminho);
            numeroColunas = contarColunasFicheiro(caminho, ";");

            // Calcular lotação total
            lotacaoTotal = numeroLinhas * numeroColunas;

            // Ler matriz escolhida com cabeçalho
            String[][] matrizSala = lerFicheiroParaMatrizCabecalho(caminho, ";");

            // reseta matriz
            resetarMatriz(matrizSala);

            // guarda matriz no ficheiro
            escreverMatrizParaFicheiro(caminho, matrizSala);

            // apresenta lotação da sala (os outros resultados chamados dentro das funções acima)
            System.out.println("Sala " + nomeSala + ": " + lotacaoTotal + " lugares disponíveis de " + lotacaoTotal + ".");
            System.out.println("----------------------------");
            System.out.println("A operação foi realizada com sucesso!");

        } else {
            System.out.println("Operação cancelada....");
        }
        esperarEnter();
        menuAdmin();
    }
}
