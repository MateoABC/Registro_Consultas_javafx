package com.registro.model;

public class Paciente{
    private int id;
    private String nombre_pa;
    private String apellido_pa;
    private String rut_pa;
    private String telefono_pa;
    private int edad_pa;
    private String prevision;

    public Paciente() {
    }

    public Paciente(int id, String nombre_pa, String apellido_pa, String rut_pa, String telefono_pa, int edad_pa, String prevision) {
        this.id = id;
        this.nombre_pa = nombre_pa;
        this.apellido_pa = apellido_pa;
        this.rut_pa = rut_pa;
        this.telefono_pa = telefono_pa;
        this.edad_pa = edad_pa;
        this.prevision = prevision;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre_pa() {
        return nombre_pa;
    }

    public void setNombre_pa(String nombre_pa) {
        this.nombre_pa = nombre_pa;
    }

    public String getApellido_pa() {
        return apellido_pa;
    }

    public void setApellido_pa(String apellido_pa) {
        this.apellido_pa = apellido_pa;
    }

    public String getRut_pa() {
        return rut_pa;
    }

    public void setRut_pa(String rut_pa) {
        this.rut_pa = rut_pa;
    }

    public String getTelefono_pa() {
        return telefono_pa;
    }

    public void setTelefono_pa(String telefono_pa) {
        this.telefono_pa = telefono_pa;
    }

    public int getEdad_pa() {
        return edad_pa;
    }

    public void setEdad_pa(int edad_pa) {
        this.edad_pa = edad_pa;
    }

    public String getPrevision() {
        return prevision;
    }

    public void setPrevision(String prevision) {
        this.prevision = prevision;
    }
}
