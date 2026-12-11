package com.registro.model;

public class Profecional {
    private int id_pro;
    private String nombre_pro;
    private String apellido_pro;
    private String telefono_pro;
    private String rut_pro;
    private int edad_pro;
    private String area_trabajo;

    public Profecional() {
    }

    public Profecional(int id_pro, String nombre_pro, String apellido_pro, String telefono_pro, String rut_pro, int edad_pro, String area_trabajo) {
        this.id_pro = id_pro;
        this.nombre_pro = nombre_pro;
        this.apellido_pro = apellido_pro;
        this.telefono_pro = telefono_pro;
        this.rut_pro = rut_pro;
        this.edad_pro = edad_pro;
        this.area_trabajo = area_trabajo;
    }

    public int getId_pro() {
        return id_pro;
    }

    public void setId_pro(int id_pro) {
        this.id_pro = id_pro;
    }

    public String getNombre_pro() {
        return nombre_pro;
    }

    public void setNombre_pro(String nombre_pro) {
        this.nombre_pro = nombre_pro;
    }

    public String getApellido_pro() {
        return apellido_pro;
    }

    public void setApellido_pro(String apellido_pro) {
        this.apellido_pro = apellido_pro;
    }

    public String getTelefono_pro() {
        return telefono_pro;
    }

    public void setTelefono_pro(String telefono_pro) {
        this.telefono_pro = telefono_pro;
    }

    public String getRut_pro() {
        return rut_pro;
    }

    public void setRut_pro(String rut_pro) {
        this.rut_pro = rut_pro;
    }

    public int getEdad_pro() {
        return edad_pro;
    }

    public void setEdad_pro(int edad_pro) {
        this.edad_pro = edad_pro;
    }

    public String getArea_trabajo() {
        return area_trabajo;
    }

    public void setArea_trabajo(String area_trabajo) {
        this.area_trabajo = area_trabajo;
    }
}
