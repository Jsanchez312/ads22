package ui;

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

public class ListadoView {

    public void start(Stage stage) {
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

        Label saludo = new Label("Listado");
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
        // BOTÓN DE SELECCIÓN
        //-----------------------------------------------------------------------
        Button seleccionarClase = new Button("¿De asignatura clase quiere el listado?");
        seleccionarClase.setPrefWidth(330);
        seleccionarClase.setPrefHeight(40);
        seleccionarClase.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );

        VBox botonContenedor = new VBox(seleccionarClase);
        botonContenedor.setAlignment(Pos.CENTER);
        botonContenedor.setPadding(new Insets(10));

        //-----------------------------------------------------------------------
        // LISTA DE ASIGNATURAS
        //-----------------------------------------------------------------------
        VBox listaAsignaturas = new VBox(15);
        listaAsignaturas.setPadding(new Insets(10, 20, 10, 20));

        listaAsignaturas.getChildren().addAll(
                asignaturaItem("2023/2", "3244 - BASES DE DATOS I", 4),
                asignaturaItem("2023/2", "6784 - SISTEMAS OPERATIVOS", 3),
                asignaturaItem("2023/2", "8586 - PROGRAMACIÓN AVANZADA", 3)
        );

        //-----------------------------------------------------------------------
        // FOOTER (NAVBAR)
        //-----------------------------------------------------------------------
        HBox footer = new HBox();
        footer.setPrefHeight(65);
        footer.setSpacing(70);
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: #0E4C64;");

        footer.getChildren().addAll(
                menuItem("Inicio"),
                menuItem("Asignaturas"),
                menuItem("Notific.")
        );

        //-----------------------------------------------------------------------
        // ARMAR TODO
        //-----------------------------------------------------------------------
        root.getChildren().addAll(
                header,
                botonContenedor,
                listaAsignaturas,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Listado");
        stage.show();
    }

    //----------------------------------------------------------------------------------
    // COMPONENTES REUTILIZABLES
    //----------------------------------------------------------------------------------

    private VBox asignaturaItem(String periodo, String nombre, int creditos) {
        Label periodoLabel = new Label(periodo);
        periodoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        Label nombreLabel = new Label(nombre);
        nombreLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

        Label creditosLabel = new Label(creditos + " CRÉDITOS");
        creditosLabel.setTextFill(Color.GRAY);

        VBox box = new VBox(5, periodoLabel, nombreLabel, creditosLabel);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #CCCCCC;");
        return box;
    }

    private VBox menuItem(String text) {
        Label l = new Label(text);
        l.setTextFill(Color.WHITE);
        l.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        VBox box = new VBox(l);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}