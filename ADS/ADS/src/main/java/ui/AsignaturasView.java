package ui;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.*;
import java.util.List;

public class AsignaturasView {

    public void start(Stage stage) {
        AppController controller = AppController.getInstance();

        VBox root = new VBox();
        root.setStyle("-fx-background-color: #F5F5F5;");
        root.setPrefWidth(390);
        root.setSpacing(15);

        VBox header = new VBox();
        header.setPrefHeight(150);
        header.setStyle("-fx-background-color: #0E4C64;");
        header.setPadding(new Insets(20));

        Label saludo = new Label("Buenos días,\nDirector de carrera!");
        saludo.setTextFill(Color.WHITE);
        saludo.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        HBox perfil = new HBox();
        perfil.setAlignment(Pos.CENTER_RIGHT);
        perfil.setSpacing(10);
        Label rol = new Label("D.Carrera");
        rol.setTextFill(Color.WHITE);

        Circle avatar = new Circle(15);
        avatar.setFill(Color.WHITE);

        perfil.getChildren().addAll(rol, avatar);
        header.getChildren().addAll(saludo, perfil);

        Button gestionarBtn = new Button("Crear y gestionar asignaturas");
        gestionarBtn.setPrefWidth(330);
        gestionarBtn.setPrefHeight(40);
        gestionarBtn.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );
        gestionarBtn.setAlignment(Pos.CENTER);
        gestionarBtn.setOnAction(e -> controller.mostrarGestionAsignaturas());

        VBox listaAsignaturas = new VBox(15);
        listaAsignaturas.setPadding(new Insets(10, 20, 20, 20));

        List<Asignatura> asignaturas = controller.getRepoAsignaturas().obtenerTodas();

        for (Asignatura asignatura : asignaturas) {
            VBox asigBox = crearAsignatura(
                    "2025/2",
                    asignatura.getCodigo() + " - " + asignatura.getNombre(),
                    asignatura.getCreditos(),
                    asignatura.getProgreso()
            );

            asigBox.setOnMouseClicked(e -> {
                controller.mostrarClasesAsignatura(asignatura);
            });
            asigBox.setStyle(asigBox.getStyle() + "-fx-cursor: hand;");

            listaAsignaturas.getChildren().add(asigBox);
        }

        HBox footer = new HBox();
        footer.setPrefHeight(65);
        footer.setSpacing(70);
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: #0E4C64;");

        Button navInicio = menuItem("Inicio");
        navInicio.setOnAction(e -> controller.mostrarAsignaturas());

        Button navAsig = menuItem("Asignaturas");
        navAsig.setOnAction(e -> controller.mostrarAsignaturas());

        Button navNotif = menuItem("Notific.");

        footer.getChildren().addAll(navInicio, navAsig, navNotif);

        root.getChildren().addAll(
                header,
                gestionarBtn,
                listaAsignaturas,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Lista de asignaturas");
        stage.show();
    }

    private VBox crearAsignatura(String periodo, String nombre, int creditos, int progreso) {
        Label periodoLabel = new Label(periodo);
        periodoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        Label nombreLabel = new Label(nombre);
        nombreLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

        Label creditosLabel = new Label(creditos + " CRÉDITOS");
        creditosLabel.setTextFill(Color.GRAY);

        ProgressBar barraProgreso = new ProgressBar(progreso / 100.0);
        barraProgreso.setPrefWidth(300);

        Label progresoLabel = new Label(progreso + " % progreso");
        progresoLabel.setTextFill(Color.GRAY);

        VBox asignaturaBox = new VBox(5, periodoLabel, nombreLabel, creditosLabel, barraProgreso, progresoLabel);
        asignaturaBox.setPadding(new Insets(10));
        asignaturaBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #CCCCCC;");
        return asignaturaBox;
    }

    private Button menuItem(String text) {
        Button btn = new Button(text);
        btn.setTextFill(Color.WHITE);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        return btn;
    }
}