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

public class VistaDirectivoView {

    public void start(Stage stage) {
        AppController controller = AppController.getInstance();

        VBox root = new VBox();
        root.setStyle("-fx-background-color: #F5F5F5;");
        root.setPrefWidth(390);
        root.setSpacing(15);

        //-----------------------------------------------------------------------
        // ENCABEZADO SUPERIOR
        //-----------------------------------------------------------------------
        VBox header = new VBox();
        header.setPrefHeight(150);
        header.setStyle("-fx-background-color: #0E4C64;");
        header.setPadding(new Insets(20));

        Label saludo = new Label("Buenos días, Directivo");
        saludo.setTextFill(Color.WHITE);
        saludo.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        HBox perfil = new HBox();
        perfil.setAlignment(Pos.CENTER_RIGHT);
        perfil.setSpacing(10);
        Label rol = new Label("Directivo");
        rol.setTextFill(Color.WHITE);

        Circle avatar = new Circle(15);
        avatar.setFill(Color.WHITE);

        perfil.getChildren().addAll(rol, avatar);
        header.getChildren().addAll(saludo, perfil);

        //-----------------------------------------------------------------------
        // IMAGEN INSTITUCIONAL (Placeholder)
        //-----------------------------------------------------------------------
        VBox imagenPlaceholder = new VBox();
        imagenPlaceholder.setPrefHeight(180);
        imagenPlaceholder.setStyle("-fx-background-color: linear-gradient(to bottom, #0E4C64, #1a6d8c);");
        imagenPlaceholder.setAlignment(Pos.CENTER);

        Label logoLabel = new Label("Universidad");
        logoLabel.setTextFill(Color.WHITE);
        logoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        imagenPlaceholder.getChildren().add(logoLabel);

        //-----------------------------------------------------------------------
        // BOTONES PRINCIPALES
        //-----------------------------------------------------------------------
        Button btnInspeccionar = new Button("Inspeccionar clases");
        btnInspeccionar.setPrefWidth(330);
        btnInspeccionar.setPrefHeight(40);
        btnInspeccionar.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );
        btnInspeccionar.setOnAction(e -> controller.mostrarConsultaAcademica());

        Button btnListado = new Button("Listado profesores");
        btnListado.setPrefWidth(330);
        btnListado.setPrefHeight(40);
        btnListado.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );
        btnListado.setOnAction(e -> controller.mostrarListadoSiso());

        VBox botones = new VBox(10, btnInspeccionar, btnListado);
        botones.setAlignment(Pos.CENTER);
        botones.setPadding(new Insets(10));

        //-----------------------------------------------------------------------
        // FOOTER (NAVBAR)
        //-----------------------------------------------------------------------
        HBox footer = new HBox();
        footer.setPrefHeight(65);
        footer.setSpacing(70);
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: #0E4C64;");

        Button navInicio = menuItem("Inicio");
        navInicio.setOnAction(e -> controller.mostrarVistaDirectivo());

        Button navAsig = menuItem("Asignaturas");
        Button navNotif = menuItem("Notific.");

        footer.getChildren().addAll(navInicio, navAsig, navNotif);

        //-----------------------------------------------------------------------
        // ARMAR TODO
        //-----------------------------------------------------------------------
        root.getChildren().addAll(
                header,
                imagenPlaceholder,
                botones,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Vista Directivo");
        stage.show();
    }

    private Button menuItem(String text) {
        Button btn = new Button(text);
        btn.setTextFill(Color.WHITE);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setStyle("-fx-background-color: transparent;");
        return btn;
    }
}