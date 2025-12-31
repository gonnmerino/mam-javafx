package com.gonnmerino.mam.controller;

import javafx.scene.control.Alert;

public interface MostrarExito {
    default void mostrarExito(String mensaje) {
    Alert alerta = new Alert(Alert.AlertType.INFORMATION);
    alerta.setTitle("exito ");
    alerta.setHeaderText(null);
    alerta.setContentText(mensaje);
    alerta.showAndWait();
  }
}
