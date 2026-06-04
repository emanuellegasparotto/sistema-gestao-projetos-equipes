package com.oracle.gestaoprojetos.model;

public class Colaborador extends Pessoa {
    private String cargo;

    public Colaborador(int id, String nome, String email, String cargo) {
        super(id, nome, email);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return getId() + " - " + getNome() + " | " + cargo + " | " + getEmail();
    }
}
