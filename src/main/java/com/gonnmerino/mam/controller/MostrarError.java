package com.gonnmerino.mam.controller;

import javafx.scene.control.Alert;

public interface MostrarError {
    default void mostrarError(String mensaje) {
    Alert alerta = new Alert(Alert.AlertType.ERROR);
    alerta.setTitle("error");
    alerta.setHeaderText(null);
    alerta.setContentText(mensaje);
    alerta.showAndWait();
  }
}
