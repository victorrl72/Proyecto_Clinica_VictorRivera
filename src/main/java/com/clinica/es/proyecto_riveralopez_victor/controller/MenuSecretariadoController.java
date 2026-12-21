package com.clinica.es.proyecto_riveralopez_victor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.clinica.es.proyecto_riveralopez_victor.config.StageManager;
import com.clinica.es.proyecto_riveralopez_victor.view.FxmlView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

@Controller
public class MenuSecretariadoController {

	@Lazy
	@Autowired
	private StageManager stageManager;

	@FXML
	private void logout(ActionEvent event) {
		stageManager.switchScene(FxmlView.LOGIN);
	}
}