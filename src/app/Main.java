package app;

import service.TarefaService;
import model.Tarefa;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TarefaService tarefaService = new TarefaService();

        int opcao;

        do {
            System.out.println("\n=== GERENCIADOR DE TAREFAS ===");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Descrição da tarefa: ");
                    String descricao = scanner.nextLine();
                    tarefaService.adicionar(descricao); // 👈 aqui
                    break;

                case 2:
                    if (tarefaService.listar().isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        for (Tarefa tarefa : tarefaService.listar()) {
                            System.out.println(
                                    tarefa.getId() + " - " +
                                            tarefa.getDescricao() + " | " +
                                            (tarefa.isConcluida() ? "✔ Concluída" : "⏳ Pendente")
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.print("ID da tarefa a concluir: ");
                    int id = scanner.nextInt();
                    boolean sucesso = tarefaService.concluir(id);

                    if (sucesso) {
                        System.out.println("Tarefa concluída com sucesso!");
                    } else {
                        System.out.println("Tarefa não encontrada.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
