package ui;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.*;

public class LoginPageView {

    private Button rolSeleccionado = null;

    public void start(Stage stage) {

        VBox root = new VBox();
        root.setStyle("-fx-background-color: white;");

        // Logo circular
        Circle logo = new Circle(40);
        logo.setFill(Color.web("#0d3b4c"));

        Label logoText = new Label("U");
        logoText.setTextFill(Color.WHITE);
        logoText.setFont(Font.font(30));

        StackPane logoContainer = new StackPane(logo, logoText);
        logoContainer.setPadding(new Insets(40, 0, 0, 0));

        // Contenido central
        VBox content = new VBox(15);
        content.setPadding(new Insets(30, 25, 0, 25));
        content.setAlignment(Pos.CENTER);

        Label title = new Label("¿Qué rol desempeña?");
        title.setFont(Font.font("Arial", 22));
        title.setStyle("-fx-font-weight: bold;");

        // Botones de rol
        Button rol1 = crearBotonRol("Director de carrera");
        Button rol2 = crearBotonRol("Directivo de departamento");
        Button rol3 = crearBotonRol("Estudiante");

        rol1.setOnAction(e -> seleccionarRol(rol1, rol2, rol3));
        rol2.setOnAction(e -> seleccionarRol(rol2, rol1, rol3));
        rol3.setOnAction(e -> seleccionarRol(rol3, rol1, rol2));

        // Botón continuar
        Button continuar = new Button("Seleccione su rol y continue");
        continuar.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-font-weight: bold;
            -fx-background-radius: 20;
            -fx-padding: 10 20;
        """);
        continuar.setMaxWidth(Double.MAX_VALUE);

        continuar.setOnAction(e -> {
            if (rolSeleccionado != null) {
                AppController controller = AppController.getInstance();

                if (rolSeleccionado == rol1) {
                    Usuario director = new DirectorCarrera("D001", "Director", "Ingeniería");
                    controller.setUsuarioActual(director);
                    controller.mostrarAsignaturas();
                } else if (rolSeleccionado == rol2) {
                    Usuario directivo = new Directivo("DV001", "Directivo", "Sistemas");
                    controller.setUsuarioActual(directivo);
                    controller.mostrarVistaDirectivo();
                } else if (rolSeleccionado == rol3) {
                    Estudiante estudiante = controller.getRepoEstudiantes()
                            .buscarPorId("E001")
                            .orElse(new Estudiante("E001", "Luis Díaz", "Ing. Sistemas"));
                    controller.setUsuarioActual(estudiante);
                    controller.mostrarHorarioEstudiante();
                }
            }
        });

        content.getChildren().addAll(title, rol1, rol2, rol3, continuar);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Pane ola = new Pane();
        ola.setMinHeight(120);
        ola.setStyle("-fx-background-color: #0d3b4c;");

        root.getChildren().addAll(logoContainer, content, spacer, ola);

        Scene scene = new Scene(root, 380, 720);
        stage.setTitle("Login - Sistema Académico");
        stage.setScene(scene);
        stage.show();
    }

    private Button crearBotonRol(String texto) {
        Button btn = new Button(texto);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("""
            -fx-background-color: #e0e0e0;
            -fx-text-fill: black;
            -fx-font-size: 14px;
            -fx-background-radius: 20;
            -fx-padding: 10 20;
        """);
        btn.setMaxWidth(Double.MAX_VALUE);
        return btn;
    }

    private void seleccionarRol(Button seleccionado, Button otro1, Button otro2) {
        rolSeleccionado = seleccionado;

        seleccionado.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-background-radius: 20;
            -fx-padding: 10 20;
        """);

        String estiloNormal = """
            -fx-background-color: #e0e0e0;
            -fx-text-fill: black;
            -fx-font-size: 14px;
            -fx-background-radius: 20;
            -fx-padding: 10 20;
        """;

        otro1.setStyle(estiloNormal);
        otro2.setStyle(estiloNormal);
    }
}