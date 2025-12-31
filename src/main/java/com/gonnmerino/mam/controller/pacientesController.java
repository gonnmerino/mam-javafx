package com.gonnmerino.mam.controller;

import com.gonnmerino.mam.model.Paciente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

import java.sql.*;

public class pacientesController implements MostrarError{
  private CambiadorFXML cambiadorFXML;
  @FXML
  private AnchorPane pacienteAnchorpane;
  @FXML
  private TableView<Paciente> pacientes_table;
  @FXML
  private TableColumn<Paciente, String> dni_col;
  @FXML
  private TableColumn<Paciente, String> nombre_col;
  @FXML
  private TableColumn<Paciente, String> apellido_col;
  @FXML
  private TableColumn<Paciente, String> direccion_col;
  @FXML
  private TableColumn<Paciente, String> telefono_col;
  @FXML
  private TableColumn<Paciente, String> historial_col;
  /*
   * Seccion Del popUp
   */
  @FXML
  private Button agregarPaciente_btn;
  @FXML
  private Pane popupOverlay;
  @FXML
  private AnchorPane popupContent;
  @FXML
  private TextField dni_input;
  @FXML
  private TextField nombre_input;
  @FXML
  private TextField apellido_input;
  @FXML
  private TextField direccion_input;
  @FXML
  private TextField telefono_input;
  @FXML
  private TextArea historial_medico_area;

  @FXML
  public void initialize() {
    dni_col.setCellValueFactory(new PropertyValueFactory<>("dni"));
    nombre_col.setCellValueFactory(new PropertyValueFactory<>("nombre"));
    apellido_col.setCellValueFactory(new PropertyValueFactory<>("apellido"));
    direccion_col.setCellValueFactory(new PropertyValueFactory<>("direccion"));
    telefono_col.setCellValueFactory(new PropertyValueFactory<>("telefono"));
    historial_col.setCellValueFactory(new PropertyValueFactory<>("historial_medico"));
    mostrarPacientes();
  }

  @FXML
  private void mostrarPopup() {
    popupOverlay.setVisible(true);
  }

  @FXML
  private void cerrarPopUp() {
    popupOverlay.setVisible(false);
    limpiarCampos();
  }

  @FXML
  private void aceptarPaciente() {
    if (validarCampos()) {
      try {
        Paciente nuevoPaciente = new Paciente();
        nuevoPaciente.setDni(dni_input.getText());
        nuevoPaciente.setNombre(nombre_input.getText());
        nuevoPaciente.setApellido(apellido_input.getText());
        nuevoPaciente.setDireccion(direccion_input.getText());
        nuevoPaciente.setTelefono(telefono_input.getText());
        nuevoPaciente.setHistorial_medico(historial_medico_area.getText());
        ConexionDB objConexion = new ConexionDB();
        String sql = "INSERT INTO paciente (dni, nombre, apellido, direccion, telefono, historial_medico) VALUES (?,?,?,?,?,?)";
        PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql);
        pstmt.setString(1, nuevoPaciente.getDni());
        pstmt.setString(2, nuevoPaciente.getNombre());
        pstmt.setString(3, nuevoPaciente.getApellido());
        pstmt.setString(4, nuevoPaciente.getDireccion());
        pstmt.setString(5, nuevoPaciente.getTelefono());
        pstmt.setString(6, nuevoPaciente.getHistorial_medico());
        pstmt.executeUpdate();
        cerrarPopUp();
        mostrarPacientes();
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Carga de paciente");
        alerta.setHeaderText("carga de paciente");
        alerta.setContentText("Paciente aceptado correctamente!");
        alerta.showAndWait();
      } catch (SQLException e) {
        throw new RuntimeException(e);
      }
    }
  }

  private boolean esTextFieldVacio(TextField tf) {
    return tf.getText() == null || tf.getText().trim().isEmpty();
  }

  private boolean esTextAreaVacio(TextArea ta) {
    return ta.getText() == null || ta.getText().trim().isEmpty();
  }

  public Boolean validarCampos() {
    /*
     * VALIDACIONES:
     * De campos validos
     * De campos no vacios
     * De Pacientes ya existentes
     */
    if (esTextFieldVacio(dni_input)) {
      mostrarError("El DNI no puede estar vacio");
      return false;
    }

    if (esTextFieldVacio(nombre_input)) {
      mostrarError("El nombre no puede estar vacio");
      return false;
    }
    if (esTextFieldVacio(apellido_input)) {
      mostrarError("El apellido no puede estar vacio");
      return false;
    }
    if (esTextFieldVacio(direccion_input)) {
      mostrarError("La direccion no puede estar vacia");
      return false;
    }

    if (esTextFieldVacio(telefono_input)) {
      mostrarError("El telefono no puede estar vacio");
      return false;
    }
    if (esTextAreaVacio(historial_medico_area)) {
      mostrarError("El historial medico no puede estar vacio");
      return false;
    }


    return true;
  };

  private void limpiarCampos() {
    dni_input.setText("");
    nombre_input.setText("");
    apellido_input.setText("");
    direccion_input.setText("");
    telefono_input.setText("");
    historial_medico_area.setText("");
  }

  public void mostrarPacientes() {
    ConexionDB objConexion = new ConexionDB();
    String sql = "SELECT * FROM paciente";
    ObservableList<Paciente> PacientesList = FXCollections.observableArrayList();

    try {
      Statement stmt = objConexion.EstablecerConexion().createStatement();
      ResultSet rs = stmt.executeQuery(sql);

      while (rs.next()) {
        Paciente paciente = new Paciente();
        paciente.setDni(rs.getString("dni"));
        paciente.setNombre(rs.getString("nombre"));
        paciente.setApellido(rs.getString("apellido"));
        paciente.setDireccion(rs.getString("direccion"));
        paciente.setTelefono(rs.getString("telefono"));
        paciente.setHistorial_medico(rs.getString("historial_medico"));
        PacientesList.add(paciente);
      }
      pacientes_table.setItems(PacientesList);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void setCambiadorFXML(CambiadorFXML cambiador) {
    this.cambiadorFXML = cambiador;
  }
}
