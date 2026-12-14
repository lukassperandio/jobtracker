package com.lukas.jobtracker;

import com.lukas.jobtracker.dominio.Candidatura;
import com.lukas.jobtracker.dominio.Empresa;
import com.lukas.jobtracker.dominio.enums.TipoEntrevista;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Empresa bradesco = new Empresa("Bradesco", "Brasil", "Osasco");
        Empresa google = new Empresa("Google", "Suiça", "Zurique");

        LocalDate dataEnvioCEO = LocalDate.of(2026, 1, 15);
        LocalDate dataEnvioDEV = LocalDate.of(2023, 12, 21);
        LocalDate dataEnvioEstudante = LocalDate.of(2011, 2, 2);

        Candidatura candidaturaCEO = new Candidatura(bradesco, "CEO - Chief Executive Office", dataEnvioCEO);
        Candidatura candidaturaDEV = new Candidatura(google, "FullStack Developer", dataEnvioDEV);
        Candidatura candidaturaEstudante = new Candidatura(bradesco, "Estudante", dataEnvioEstudante);

        candidaturaEstudante.agendarEntrevista(dataEnvioEstudante, TipoEntrevista.FINAL);

        candidaturaEstudante.registrarOferta();

        candidaturaDEV.registrarRecusa();

        try {
            candidaturaDEV.agendarEntrevista(dataEnvioDEV, TipoEntrevista.FINAL);
        } catch (IllegalStateException illegalStateException) {
            System.out.println(illegalStateException.getMessage());
        }

        candidaturaCEO.desistir();

        System.out.println(candidaturaEstudante);
        System.out.println(candidaturaCEO);
        System.out.println(candidaturaDEV);
    }
}
