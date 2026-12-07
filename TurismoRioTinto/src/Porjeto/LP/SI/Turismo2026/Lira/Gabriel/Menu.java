package Porjeto.LP.SI.Turismo2026.Lira.Gabriel;

import java.io.IOException;
import java.util.Scanner;

// Req. 5: menu principal
public class Menu {
    public static void main(String[] args) {
        GerenciadorAtrativos sistema = new RepositorioAtrativos("atrativos.txt");
        Scanner sc = new Scanner(System.in);

        try {
            sistema.carregar();
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo.");
        }

        String opcao = "";
        while (!opcao.equals("0")) {
            System.out.println("\n=== Turismo em Rio Tinto - PB ===");
            System.out.println("1 - Cadastrar atrativo");
            System.out.println("2 - Listar atrativos");
            System.out.println("3 - Pesquisar por nome");
            System.out.println("4 - Remover atrativo");
            System.out.println("5 - Salvar dados");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextLine();


            try {
                switch (opcao) {
                    case "1":
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Categoria (Histórico, Natureza, Cultural...): ");
                        String categoria = sc.nextLine();
                        System.out.print("Descrição: ");
                        String descricao = sc.nextLine();
                        sistema.cadastrar(new AtrativoTuristico(nome, categoria, descricao));
                        System.out.println("Cadastrado!");
                        break;
                    case "2":
                        for (AtrativoTuristico a : sistema.listarTodos()) {
                            System.out.println("- " + a);
                        }
                        break;
                    case "3":
                        System.out.print("Nome: ");
                        System.out.println(sistema.pesquisar(sc.nextLine()));
                        break;
                    case "4":
                        System.out.print("Nome: ");
                        sistema.remover(sc.nextLine());
                        System.out.println("Removido!");
                        break;
                    case "5":
                        sistema.salvar();
                        System.out.println("Dados salvos!");
                        break;
                    case "0":
                        sistema.salvar();
                        System.out.println("Dados salvos. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (AtrativoException e) {
                System.out.println("Aviso: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Erro ao gravar o arquivo.");
            }
        }
        sc.close();
    }
}

