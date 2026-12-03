package br.com.curso.tarefas.dominio;

import java.util.ArrayList;
import java.util.List;

public class GestorTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();

    // ADICIONE ESTE MÉTODO
    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public void exibirResumo() {
        for (Tarefa tarefa : tarefas) {
            System.out.println(
                    tarefa.obterCodigo()
                            + " - "
                            + tarefa.obterTitulo()
                            + " - "
                            + tarefa.obterSituacao());
        }
    }

    // for (Tarefa tarefa : tarefas)

    public int obterQuantidadeTarefas() {
        return tarefas.size();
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

    public Tarefa buscarPorCodigo(String codigo) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.possuiCodigo(codigo)) {
                return tarefa;
            }
        }

        return null;
    }

    public int contarConcluidas() {
        int quantidade = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaConcluida()) {
                quantidade++;
            }
        }

        return quantidade;
    }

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
