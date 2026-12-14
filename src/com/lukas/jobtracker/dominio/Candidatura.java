package com.lukas.jobtracker.dominio;

import com.lukas.jobtracker.dominio.enums.EstadoCandidatura;
import com.lukas.jobtracker.dominio.enums.TipoEntrevista;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Candidatura {

    private final int id;
    private static int contador;
    private final Empresa empresa;
    private final String cargo;
    private final LocalDate dataEnvio;
    private EstadoCandidatura estadoCandidatura = EstadoCandidatura.ENVIADA;
    private final List<Entrevista> entrevistaList = new ArrayList<>();

    public Candidatura(Empresa empresa, String cargo, LocalDate dataEnvio) {
        if(empresa == null) {
            throw new IllegalArgumentException("A empresa é obrigatória");
        }
        if(cargo == null || cargo.isBlank()){
            throw new IllegalArgumentException("O cargo é obrigatório");
        }
        if(dataEnvio == null) {
            throw new IllegalArgumentException("A data de envio é obrigatória");
        }
        this.empresa = empresa;
        this.cargo = cargo;
        this.dataEnvio = dataEnvio;
        contador++;
        id = contador;
    }

    public int getId() {
        return id;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public String getCargo() {
        return cargo;
    }

    public LocalDate getDataEnvio() {
        return dataEnvio;
    }

    public EstadoCandidatura getEstadoCandidatura() {
        return estadoCandidatura;
    }

    public List<Entrevista> getEntrevistas() {
        return List.copyOf(entrevistaList);
    }

    private void verificarSeEstaAtiva(){
        if(estadoCandidatura.equals(EstadoCandidatura.OFERTA) ||
                estadoCandidatura.equals(EstadoCandidatura.RECUSADA) ||
                estadoCandidatura.equals(EstadoCandidatura.DESISTI)) {
            throw new IllegalStateException("A candidatura já terminou: " + estadoCandidatura);
        }
    }

    public void agendarEntrevista(LocalDate dataEntrevista, TipoEntrevista tipoEntrevista) {
       verificarSeEstaAtiva();
       Entrevista entrevistaAgendada = new Entrevista(dataEntrevista, tipoEntrevista);
       estadoCandidatura = EstadoCandidatura.EM_ENTREVISTA;
       entrevistaList.add(entrevistaAgendada);
    }

    public void registrarOferta() {
        verificarSeEstaAtiva();
        estadoCandidatura = EstadoCandidatura.OFERTA;
    }

    public void registrarRecusa() {
        verificarSeEstaAtiva();
        estadoCandidatura = EstadoCandidatura.RECUSADA;
    }

    public void desistir() {
        verificarSeEstaAtiva();
        estadoCandidatura = EstadoCandidatura.DESISTI;
    }

    @Override
    public String toString() {
        return "Candidatura { " +
                "id = " + id +
                ", empresa = " + empresa.getNome() +
                ", cargo = '" + cargo + '\'' +
                ", estadoCandidatura = " + estadoCandidatura +
                ", entrevistas = " + entrevistaList.size() +
                "}";
    }
}
