package com.gonnmerino.mam.model;

public class Personal_medico extends Usuario{

    private String especialidad;
    private String matricula;
    private boolean activo = true;
    private int id_db;

    public Personal_medico() {
        super();
        this.rol = 1;
    }

    public Personal_medico (int id,String dni, String nombre, String apellido,  String email, String contrasena, int rol, String especialidad, String matricula, String telefono, boolean activo) {
        super(id, dni, nombre, apellido, email, contrasena, rol, telefono);
        this.especialidad = especialidad;
        this.matricula = matricula;
        this.activo = activo;

    }

    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public boolean getActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
