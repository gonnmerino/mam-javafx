package com.gonnmerino.mam.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.ResourceBundle;

public class MainController implements Initializable, CambiadorFXML {

  @FXML
  private AnchorPane InicioAnchor;
  @FXML
  private BorderPane MainBorderpane;
  @FXML
  private Button inicio_btn;
  @FXML
  private Button medicos_btn;
  @FXML
  private Button pacientes_btn;
  @FXML
  private Button turnos_btn;
  @FXML
  private Label labelFecha;



  @FXML
  void mostrarInicioView(ActionEvent event) {
    System.out.println("inicio");
    cambiarView("/inicioView.fxml");
  }

  @FXML
  void mostrarTurnosView(ActionEvent event) {
    System.out.println("turnos");
    cambiarView("/turnosView.fxml");
  }

  @FXML
  void mostrarPacientesView(ActionEvent event) {
    System.out.println("pacientes");
    cambiarView("/pacientesView.fxml");
  }

  @FXML
  void mostrarMedicosView(ActionEvent event) {
    System.out.println("medicos");
    cambiarView("/medicosView.fxml");
  }

  public void cambiarView(String fxmlFile) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
      AnchorPane nuevoAnchor = loader.load();
      MainBorderpane.setCenter(nuevoAnchor);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    ConexionDB objConexion = new ConexionDB();
    objConexion.EstablecerConexion();

    cambiarView("/turnosView.fxml");
      LocalDate hoy = LocalDate.now();
      Locale espanol = new Locale("es", "ES");
      String diaSemana = hoy.getDayOfWeek().getDisplayName(TextStyle.FULL, espanol);
      int diaMes = hoy.getDayOfMonth();
      String mes = hoy.getMonth().getDisplayName(TextStyle.FULL, espanol);
      String fechaTexto = diaSemana + " " + diaMes + " de " + mes;
      fechaTexto = fechaTexto.substring(0, 1).toUpperCase() +fechaTexto.substring(1);
      labelFecha.setText(fechaTexto);
  }

  public void cierreSesion() {
    try {
      Stage stage = (Stage) MainBorderpane.getScene().getWindow();
      Parent root = FXMLLoader.load(getClass().getResource("/loginView.fxml"));
      stage.getScene().setRoot(root);
      stage.setTitle("MAM - Medical Appointment Manager");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}

/*
 * Medico inicia sesion >
 * Tiene Agenda >
 * Tiene turnos >
 * cumple blques d tiempo con pacientes >
 * cada paciente tiene su historial y su diagnostico
 */