package com.clinica.es.proyecto_riveralopez_victor.controller;

import java.net.URL;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.clinica.es.proyecto_riveralopez_victor.config.StageManager;
import com.clinica.es.proyecto_riveralopez_victor.modelo.Perfil;
import com.clinica.es.proyecto_riveralopez_victor.services.EmpleadoService;
import com.clinica.es.proyecto_riveralopez_victor.view.FxmlView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

@Controller
public class LoginController implements Initializable {

	@FXML
	private Button btnLogin;

	@FXML
	private PasswordField password;

	@FXML
	private TextField username;

	@FXML
	private Label lblLogin;

	@Autowired
	private EmpleadoService empleadoService;

	@Lazy
	@Autowired
	private StageManager stageManager;

	@FXML
	private void login(ActionEvent event) {
		String user = username.getText().trim();
		String pass = password.getText();

		if (user.isEmpty() || pass.isEmpty()) {
			lblLogin.setText("Introduce usuario y contraseña.");
			return;
		}

		Perfil perfil = empleadoService.autenticar(user, pass);

		if (perfil == null) {
			lblLogin.setText("Credenciales incorrectas.");
			return;
		}

		switch (perfil) {
		case ADMIN:
			stageManager.switchScene(FxmlView.ADMIN);
			break;
		case SECRETARIADO:
			stageManager.switchScene(FxmlView.SECRETARIADO);
			break;
		case ENFERMERIA:
			stageManager.switchScene(FxmlView.ENFERMERIA);
			break;
		case CIRUGIA:
			stageManager.switchScene(FxmlView.CIRUGIA);
			break;
		default:
			lblLogin.setText("Rol no reconocido.");
			break;
		}
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		lblLogin.setText("");
	}
}