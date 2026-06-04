package com.oracle.gestaoprojetos.model;

import java.util.ArrayList;
import java.util.List;

public class Equipe {
    private int id;
    private String nome;
    private List<Colaborador> colaboradores;

    public Equipe(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.colaboradores = new ArrayList<>();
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

    public List<Colaborador> getColaboradores() {
        return colaboradores;
    }

    public void adicionarColaborador(Colaborador colaborador) {
        colaboradores.add(colaborador);
    }

    @Override
    public String toString() {
        return id + " - " + nome + " | Colaboradores: " + colaboradores.size();
    }
}
