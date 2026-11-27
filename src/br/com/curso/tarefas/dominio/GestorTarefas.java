package br.com.curso.tarefas.dominio;

import java.util.ArrayList;
import java.util.List;

public class GestorTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();

    // ADICIONE ESTE MÉTODO
    public void adicionar(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public int contarPendentes() {
        int quantidade = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaPendente()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    // exibirTarefasDoResponsavel()
    public void exibirTarefasDoResponsavel() {

    }

    public void iniciarTarefasPendentes() {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaPendente()) {
                tarefa.iniciar();
            }
        }
    }
}
