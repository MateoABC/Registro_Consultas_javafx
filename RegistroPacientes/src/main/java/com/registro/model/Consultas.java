package com.registro.model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class Consultas implements CobroConsultas {
    private int id_con;
    private LocalDate fecha_con;
    private LocalTime hora_ini;
    private LocalTime hora_fina;
    private Paciente paciente;
    private Profecional profecional;
    private String tipo;

    public Consultas() {
    }

    public Consultas(int id_con, LocalDate fecha_con, LocalTime hora_ini, LocalTime hora_fina, Paciente paciente, Profecional profecional, String tipo) {
        this.id_con = id_con;
        this.fecha_con = fecha_con;
        this.hora_ini = hora_ini;
        this.hora_fina = hora_fina;
        this.paciente = paciente;
        this.profecional = profecional;
        this.tipo = tipo;
    }

    public int getId_con() {
        return id_con;
    }

    public void setId_con(int id_con) {
        this.id_con = id_con;
    }

    public LocalDate getFecha_con() {
        return fecha_con;
    }

    public void setFecha_con(LocalDate fecha_con) {
        this.fecha_con = fecha_con;
    }

    public LocalTime getHora_ini() {
        return hora_ini;
    }

    public void setHora_ini(LocalTime hora_ini) {
        this.hora_ini = hora_ini;
    }

    public LocalTime getHora_fina() {
        return hora_fina;
    }

    public void setHora_fina(LocalTime hora_fina) {
        this.hora_fina = hora_fina;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Profecional getProfecional() {
        return profecional;
    }

    public void setProfecional(Profecional profecional) {
        this.profecional = profecional;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double calculoConsultas() {
        if (hora_ini == null || hora_fina == null) {
            return 0.0;
        }

        long minutos = Duration.between(hora_ini, hora_fina).toMinutes();
        double horas = minutos / 60.0;

        if ("operacion".equalsIgnoreCase(this.tipo)) {
            return horas * 3000.0;

        } else {
            return horas * 1000.0;
        }
    }
}