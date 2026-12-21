package com.clinica.es.proyecto_riveralopez_victor.view;

import java.util.ResourceBundle;

public enum FxmlView {
	LOGIN {
		@Override
		public String getTitle() { return getStringFromResourceBundle("login.title"); }
		@Override
		public String getFxmlFile() { return "/fxml/Login.fxml"; }
	},
	ADMIN {
		@Override
		public String getTitle() { return getStringFromResourceBundle("admin.title"); }
		@Override
		public String getFxmlFile() { return "/fxml/MenuAdmin.fxml"; }
	},
	SECRETARIADO {
		@Override
		public String getTitle() { return getStringFromResourceBundle("secretariado.title"); }
		@Override
		public String getFxmlFile() { return "/fxml/MenuSecretariado.fxml"; }
	},
	ENFERMERIA {
		@Override
		public String getTitle() { return getStringFromResourceBundle("enfermeria.title"); }
		@Override
		public String getFxmlFile() { return "/fxml/MenuEnfermeria.fxml"; }
	},
	CIRUGIA {
		@Override
		public String getTitle() { return getStringFromResourceBundle("cirugia.title"); }
		@Override
		public String getFxmlFile() { return "/fxml/MenuCirugia.fxml"; }
	};

	public abstract String getTitle();
	public abstract String getFxmlFile();

	String getStringFromResourceBundle(String key) {
		return ResourceBundle.getBundle("Bundle").getString(key);
	}
}