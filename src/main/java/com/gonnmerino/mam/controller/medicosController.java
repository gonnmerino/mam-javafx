package com.gonnmerino.mam.controller;

import com.gonnmerino.mam.model.Personal_medico;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

import java.sql.*;

public class medicosController implements MostrarError{

    @FXML private AnchorPane medicosAnchorpane;
    @FXML private Button editarMedico_btn;
    @FXML private Button eliminarMedico_btn;
    @FXML private TableView<Personal_medico> medico_table;
    @FXML private TableColumn<Personal_medico, Boolean> activo_col;
    @FXML private TableColumn<Personal_medico, String> apellido_col;
    @FXML private TableColumn<Personal_medico, String> dni_col;
    @FXML private TableColumn<Personal_medico, String> especialidad_col;
    @FXML private TableColumn<Personal_medico, String> email_col;
    @FXML private TableColumn<Personal_medico, String> matricula_col;
    @FXML private TableColumn<Personal_medico, String> nombre_col;
    @FXML private TableColumn<Personal_medico, String> telefono_col;

    /*
     * Seccion Del popUp
     * */
    @FXML private Pane popupOverlay;
    @FXML private AnchorPane popupContent;
    @FXML private Button aceptar_btn;
    @FXML private TextField matricula_input;
    @FXML private TextField dni_input;
    @FXML private TextField nombre_input;
    @FXML private TextField apellido_input;
    @FXML private TextField especialidad_input;
    @FXML private TextField telefono_input;
    @FXML private TextField email_input;
    @FXML private CheckBox checkbox_input;
    @FXML private Label checkbox_label;


    @FXML private void initialize() {
        matricula_col.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        nombre_col.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        apellido_col.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        especialidad_col.setCellValueFactory(new PropertyValueFactory<>("especialidad"));
        telefono_col.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        email_col.setCellValueFactory(new PropertyValueFactory<>("email"));
        activo_col.setCellValueFactory(new PropertyValueFactory<>("activo"));
        activo_col.setCellFactory(col -> new TableCell<Personal_medico, Boolean>() {
            @Override
            protected void updateItem(Boolean activo, boolean empty) {
                super.updateItem(activo, empty);
                if (empty || activo == null) {
                    setText(null);
                } else {
                    setText(activo ? "Activo" : "Dado de baja");
                }
            }
        });
        dni_col.setCellValueFactory(new PropertyValueFactory<>("dni"));
        mostrarMedicos();
        editarMedico_btn.setDisable(true);
        eliminarMedico_btn.setDisable(true);
        selectorMedico();
    };
    @FXML private void mostrarPopup() {
        aceptar_btn.setText("Aceptar medico");
        popupOverlay.setVisible(true);
    }
    @FXML private void cerrarPopUp() {
        popupOverlay.setVisible(false);
        limpiarCampos();
    }

    private enum tipo {agregar, editar};
    private tipo tipoBoton = tipo.agregar;

    @FXML
    private void aceptarMedico() {
        if (tipoBoton == tipo.agregar) {
            checkbox_label.setVisible(false);
            checkbox_input.setVisible(false);
            agregarMedico();
        } else {
            edicionMedico();
        }
    }
    private Boolean getCheckValue() {
        if(checkbox_input.isSelected()) {
            return true;
        } else {
            return false;
        }
    }
    @FXML
    private void activaModoEdicion() {
        tipoBoton = tipo.editar;
        mostrarPopup();
        llenarCamposConDatos();
        checkbox_label.setVisible(true);
        checkbox_input.setVisible(true);
        checkbox_input.setDisable(false);
        aceptar_btn.setText("Guardar Cambios");
    }
    @FXML
    private void darBajaMedico() {

        try {
            ConexionDB objConexion = new ConexionDB();
            String sql = "UPDATE personal_medico SET activo = 0 WHERE id = ?";
            PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql);
            pstmt.setInt(1, medicoSeleccionado.getId());
            pstmt.executeUpdate();
            cerrarPopUp();
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Dar de baja medico");
            alerta.setHeaderText("");
            alerta.setContentText("Dado de baja con exito!");
            alerta.showAndWait();
            mostrarMedicos();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void edicionMedico() {
        if(validarCampos()) {
            try {
                ConexionDB objConexion = new ConexionDB();
                String sql = "UPDATE personal_medico SET matricula = ?, nombre = ?, apellido = ?, especialidad = ?, telefono = ?, email = ?, activo = ?, dni = ? WHERE id = ?";
                PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql);
                pstmt.setString(1, matricula_input.getText());
                pstmt.setString(2, nombre_input.getText());
                pstmt.setString(3, apellido_input.getText());
                pstmt.setString(4, especialidad_input.getText());
                pstmt.setString(5, telefono_input.getText());
                pstmt.setString(6, email_input.getText());
                pstmt.setBoolean(7, getCheckValue());
                pstmt.setString(8, dni_input.getText());
                pstmt.setInt(9, medicoSeleccionado.getId());
                pstmt.executeUpdate();
                cerrarPopUp();
                Alert alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setTitle("Edicion de medico");
                alerta.setHeaderText("");
                alerta.setContentText("Editado con exito!");
                alerta.showAndWait();
                mostrarMedicos();
            } catch(Exception e) {
                e.printStackTrace();
            }
        } else {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Edicion de medico");
            alerta.setHeaderText("");
            alerta.setContentText("Error al editar al medico");
            alerta.showAndWait();
        }
    }

    private Personal_medico medicoSeleccionado;
    //id_db
    private void selectorMedico() {
        medico_table.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevo) -> {
            if (nuevo != null) {
                editarMedico_btn.setDisable(false);
                eliminarMedico_btn.setDisable(false);
                this.medicoSeleccionado = nuevo;
            } else {
                editarMedico_btn.setDisable(true);
                eliminarMedico_btn.setDisable(true);
            }
        });
    }
    private void llenarCamposConDatos() {
        dni_input.setText(medicoSeleccionado.getDni());
        matricula_input.setText(medicoSeleccionado.getMatricula());
        nombre_input.setText(medicoSeleccionado.getNombre());
        apellido_input.setText(medicoSeleccionado.getApellido());
        telefono_input.setText(medicoSeleccionado.getTelefono());
        especialidad_input.setText(medicoSeleccionado.getEspecialidad());
        checkbox_input.setSelected(medicoSeleccionado.getActivo());
        email_input.setText(medicoSeleccionado.getEmail());
    }
    private void limpiarCampos() {
        dni_input.setText("");
        matricula_input.setText("");
        nombre_input.setText("");
        apellido_input.setText("");
        telefono_input.setText("");
        especialidad_input.setText("");
        email_input.setText("");
    }

    @FXML private void activaModoAgregar() {
        tipoBoton = tipo.agregar;
        if (checkbox_input != null) {
            checkbox_input.setSelected(true);
            checkbox_input.setVisible(false);
            checkbox_label.setVisible(false);
        }
        if (checkbox_label != null) {
            checkbox_label.setVisible(false);
        }
        mostrarPopup();
    }
    public void agregarMedico() {
        if(validarCampos()) {
            try {
                Personal_medico nuevoMedico = new Personal_medico();
                nuevoMedico.setMatricula(matricula_input.getText());
                nuevoMedico.setNombre(nombre_input.getText());
                nuevoMedico.setApellido(apellido_input.getText());
                nuevoMedico.setEspecialidad(especialidad_input.getText());
                nuevoMedico.setTelefono(telefono_input.getText());
                nuevoMedico.setEmail(email_input.getText());
                nuevoMedico.setDni(dni_input.getText());
                nuevoMedico.setActivo(true);
                ConexionDB objConexion = new ConexionDB();
                String sql = "INSERT INTO personal_medico (matricula, nombre, apellido, especialidad, telefono, email, activo, dni) VALUES (?,?,?,?,?,?,?,?)";
                PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql);
                pstmt.setString(1, nuevoMedico.getMatricula());
                pstmt.setString(2, nuevoMedico.getNombre());
                pstmt.setString(3, nuevoMedico.getApellido());
                pstmt.setString(4, nuevoMedico.getEspecialidad());
                pstmt.setString(5, nuevoMedico.getTelefono());
                pstmt.setString(6, nuevoMedico.getEmail());
                pstmt.setBoolean(7, nuevoMedico.getActivo());
                pstmt.setString(8, nuevoMedico.getDni());
                pstmt.executeUpdate();
                cerrarPopUp();
                mostrarMedicos();
                Alert alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setTitle("Carga de medicos");
                alerta.setHeaderText("carga de medicos");
                alerta.setContentText("Medico cargado correctamente!");
                alerta.showAndWait();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
    private Boolean validarCampos() {
      if (dni_input.getText().isEmpty() ||
          matricula_input.getText().isEmpty() ||
          nombre_input.getText().isEmpty() ||
          apellido_input.getText().isEmpty() ||
          especialidad_input.getText().isEmpty() ||
          telefono_input.getText().isEmpty() ||
          email_input.getText().isEmpty()) {

          mostrarError("Todos los campos son obligatorios");
          return false;
      }

      if (!dni_input.getText().matches("\\d+")) {
          mostrarError("El DNI solo debe contener números");
          return false;
      }

      if (!telefono_input.getText().matches("\\d+")) {
          mostrarError("El teléfono solo debe contener números");
          return false;
      }

      if (!email_input.getText().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
          mostrarError("Email inválido");
          return false;
      }
        return true;
    };
    public void mostrarMedicos() {
        ConexionDB objConexion = new ConexionDB();
        String sql = "SELECT * FROM personal_medico ORDER BY activo = 1 DESC";
        ObservableList<Personal_medico> medicosList = FXCollections.observableArrayList();
        try {
            Statement stmt = objConexion.EstablecerConexion().createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {
                Personal_medico medico = new Personal_medico();
                medico.setId(rs.getInt("id"));
                medico.setMatricula(rs.getString("matricula"));
                medico.setNombre(rs.getString("nombre"));
                medico.setApellido(rs.getString("apellido"));
                medico.setEspecialidad(rs.getString("especialidad"));
                medico.setTelefono(rs.getString("telefono"));
                medico.setEmail(rs.getString("email"));
                medico.setActivo(rs.getBoolean("activo"));
                medico.setDni(rs.getString("dni"));
                medicosList.add(medico);
            }
            medico_table.setItems(medicosList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}