package com.lukas.jobtracker.dominio;

public class Empresa {

    private final String nome;
    private final String pais;
    private final String cidade;

    public Empresa(String nome, String pais, String cidade){
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório");
        }
        if (pais == null || pais.isBlank()) {
            throw new IllegalArgumentException("O país é obrigatório");
        }
        this.nome = nome;
        this.pais = pais;
        this.cidade = cidade;
    }

    public String getNome() {
        return nome;
    }
    public String getPais() {
        return pais;
    }
    public String getCidade() {
        return cidade;
    }
}
