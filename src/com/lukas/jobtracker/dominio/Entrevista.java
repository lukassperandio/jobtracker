package com.lukas.jobtracker.dominio;

import com.lukas.jobtracker.dominio.enums.TipoEntrevista;

import java.time.LocalDate;

public class Entrevista {

    private final LocalDate data;
    private final TipoEntrevista tipoEntrevista;
    private String notas;

    Entrevista(LocalDate data, TipoEntrevista tipoEntrevista){
        if(data == null) {
            throw new IllegalArgumentException("A data é obrigatória");
        }
        if(tipoEntrevista == null) {
            throw new IllegalArgumentException("O tipo é obrigatório");
        }
        this.data = data;
        this.tipoEntrevista = tipoEntrevista;
    }

    public LocalDate getData() {
        return data;
    }
    public TipoEntrevista getTipoEntrevista() {
        return tipoEntrevista;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }
}
