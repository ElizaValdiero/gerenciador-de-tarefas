package service;

import model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TarefaService {

    private List<Tarefa> tarefas = new ArrayList<>();
    private int contadorId = 1;

    public void adicionar(String descricao) {
        tarefas.add(new Tarefa(contadorId++, descricao));
    }

    public List<Tarefa> listar() {
        return tarefas;
    }

    public boolean concluir(int id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                tarefa.concluir();
                return true;
            }
        }
        return false;
    }

    public boolean remover(int id) {
        var iterator = tarefas.iterator();

        while (iterator.hasNext()) {
            Tarefa tarefa = iterator.next();
            if (tarefa.getId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

}

