package com.gonnmerino.mam.model;

public class Super_admin extends Usuario{

    public Super_admin() {
        super();
        this.rol = 3;
    }
    public Super_admin(int id,String dni, String nombre, String apellido, String email, String contrasena, int rol, String telefono) {
        super(id, dni, nombre, apellido, email, contrasena, rol, telefono);
    }
}
