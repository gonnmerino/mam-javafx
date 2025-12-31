package com.gonnmerino.mam.model;

public class Paciente extends Usuario {

    private String historial_medico;
    private String direccion;
    public Paciente() {
        super();
    }
    public Paciente(int id, String dni, String nombre, String apellido, String email, String contrasena, int rol, String telefono, String direccion, String historial_medico, boolean activo) {
        super(id, dni, nombre, apellido, email, contrasena, rol, telefono);
        this.direccion = direccion;
        this.historial_medico = historial_medico;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getHistorial_medico() {
        return historial_medico;
    }
    public void setHistorial_medico(String historial_medico) {
        this.historial_medico = historial_medico;
    }
}