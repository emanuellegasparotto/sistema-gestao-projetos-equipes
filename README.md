package com.oracle.gestaoprojetos.model;

import com.oracle.gestaoprojetos.interfacepkg.Relatorio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Projeto implements Relatorio {
    private int id;
    private String nome;
    private String descricao;
    private LocalDate prazoEntrega;
    private Equipe equipe;
    private List<Tarefa> tarefas;

    public Projeto(int id, String nome, String descricao, LocalDate prazoEntrega, Equipe equipe) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.prazoEntrega = prazoEntrega;
        this.equipe = equipe;
        this.tarefas = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getPrazoEntrega() {
        return prazoEntrega;
    }

    public void setPrazoEntrega(LocalDate prazoEntrega) {
        this.prazoEntrega = prazoEntrega;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public List<Tarefa> getTarefas() {
        return tarefas;
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public double percentualConcluido() {
        if (tarefas.isEmpty()) {
            return 0;
        }
        long concluidas = tarefas.stream().filter(t -> t.getStatus() == StatusTarefa.CONCLUIDA).count();
        return (concluidas * 100.0) / tarefas.size();
    }

    @Override
    public String gerarRelatorio() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== RELATÓRIO DO PROJETO =====\n");
        sb.append("Projeto: ").append(nome).append("\n");
        sb.append("Descrição: ").append(descricao).append("\n");
        sb.append("Equipe: ").append(equipe.getNome()).append("\n");
        sb.append("Prazo final: ").append(prazoEntrega).append("\n");
        sb.append("Progresso: ").append(String.format("%.2f", percentualConcluido())).append("%\n");
        sb.append("Tarefas:\n");
        for (Tarefa tarefa : tarefas) {
            sb.append("- ").append(tarefa).append(tarefa.estaAtrasada() ? " | ATRASADA" : "").append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return id + " - " + nome + " | Prazo: " + prazoEntrega + " | Progresso: " + String.format("%.2f", percentualConcluido()) + "%";
    }
}
