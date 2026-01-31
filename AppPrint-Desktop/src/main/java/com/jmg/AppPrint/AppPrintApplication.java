package com.jmg.AppPrint;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AppPrintApplication extends Application {

	private ConfigurableApplicationContext context;

	@Override
	public void init() {
		context = new SpringApplicationBuilder(AppPrintApplication.class).run();
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// 1. Preparamos el cargador de FXML
		FXMLLoader loader = new FXMLLoader(getClass().getResource("/main-view.fxml"));

		// 2. EL TRUCO DE MAGIA: CONECTAR SPRING CON JAVAFX
		// Le decimos al loader: "Si necesitas un Controller, búscalo en el contexto de Spring"
		loader.setControllerFactory(context::getBean);

		// 3. Cargamos la vista (Spring inyectará el servicio automáticamente en el controller)
		Parent root = loader.load();

		// 4. Mostramos la escena
		Scene scene = new Scene(root, 400, 300);
		primaryStage.setTitle("AppPrint con FXML y Spring");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	@Override
	public void stop() {
		context.close();
	}
}