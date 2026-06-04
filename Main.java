package com.oracle.gestaoprojetos.model;

import java.time.LocalDate;

public class Tarefa {
    private int id;
    private String descricao;
    private Colaborador responsavel;
    private LocalDate prazo;
    private StatusTarefa status;

    public Tarefa(int id, String descricao, Colaborador responsavel, LocalDate prazo) {
        this.id = id;
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.prazo = prazo;
        this.status = StatusTarefa.PENDENTE;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Colaborador getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Colaborador responsavel) {
        this.responsavel = responsavel;
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public void setPrazo(LocalDate prazo) {
        this.prazo = prazo;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }

    public boolean estaAtrasada() {
        return status != StatusTarefa.CONCLUIDA && prazo.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        return id + " - " + descricao + " | Responsável: " + responsavel.getNome() + " | Prazo: " + prazo + " | Status: " + status;
    }
}
