package com.gonnmerino.mam.controller;

import com.gonnmerino.mam.model.Personal_administrativo;
import com.gonnmerino.mam.model.Personal_medico;
import com.gonnmerino.mam.model.Super_admin;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.io.IOException;

public class loginController {
    public BorderPane loginBorder;
    @FXML private ComboBox<String> combobox_input;
    @FXML private TextField contrasena_input;
    @FXML private TextField email_input;
    @FXML private Button login_btn;
    @FXML private TextField nombre_input;



    @FXML private void initialize() {
        int Medico = pm.getRol();
        int Administrativo = pa.getRol();
        int SuperAdmin = saa.getRol();

        String m = "";
        String pa ="";
        String saa= "";

        if(Medico == 1) {
            m = "Medico";
        }
        if(Administrativo == 2) {
            pa = "Administrativo";
        }
        if(SuperAdmin == 3) {
            saa = "SuperAdmin";
        }

        combobox_input.getItems().addAll(m, pa, saa);
        combobox_input.setValue(pa);
    }





    public Boolean loginCorrecto() {
        // TODO
        // AGREGAR VERIFICACIONES
        return true;
    };

    @FXML
    private void Ingresar(ActionEvent actionEvent) {
        if (loginCorrecto()) {
            cambiarAVistaApp();
        }
    }
    Personal_medico pm = new Personal_medico();
    Personal_administrativo pa = new Personal_administrativo();
    Super_admin saa = new Super_admin();
    private void cambiarAVistaApp() {
        try {
            Stage stage = (Stage) loginBorder.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/interfaceView.fxml"));
            stage.getScene().setRoot(root);
            stage.setTitle("MAM - Medical Appointment Manager");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}