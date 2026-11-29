package biblioteca;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static biblioteca.FuncoesBase.*;
import static biblioteca.MenuAdmin.menuAdmin;
public class FuncoesAdmin {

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
            System.out.println(e.getMessage()); esperarEnter();
        }

    }

    public static void consultarFicheiros(){
        System.out.println("teste consulta Fich func");
    }
    public static void estatisticasVendas(){
        System.out.println("teste estatistica fun");
    }
    public static void receitaSala(){
        System.out.println("teste receita sala func");
    }
    public static void receitaFilme(){
        System.out.println("teste receita filme func");
    }
    public static void topFilmesMaiorReceita(){
        System.out.println("teste top 3 func");
    }
    public static void resetarAriquivo(){
        System.out.println("teste reset func");
    }
}
