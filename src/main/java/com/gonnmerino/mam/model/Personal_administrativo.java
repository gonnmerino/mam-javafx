package com.gonnmerino.mam.model;

public class Personal_administrativo extends Usuario{
    public Personal_administrativo() {
        super();
        this.rol = 2;
    }
    public Personal_administrativo(int id, String dni, String nombre, String apellido,  String email, String contrasena, int rol, String telefono) {
        super(id,dni, nombre, apellido, email, contrasena, rol, telefono);
    }
}
