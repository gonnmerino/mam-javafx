package com.gonnmerino.mam.controller;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {
    Connection conectar = null;

    private String usuario = "root";
    private String password = "";
    private String puerto = "3307";
    private String ip = "127.0.0.1";
    private String db = "bd_mam";
    private String url = "jdbc:mysql://" + ip + ":" + puerto + "/" + db;

    public Connection EstablecerConexion() {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = DriverManager.getConnection(url, usuario, password);
        }catch(Exception e){
        }
        return conectar;
    }
    public void CerrarConexion(){
        try{
            if(conectar != null && !conectar.isClosed()) {
                conectar.close();
            }
        }catch(Exception e){
        }
    }
}