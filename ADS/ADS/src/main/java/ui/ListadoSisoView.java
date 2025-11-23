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

public class ListadoSisoView {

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

        Label saludo = new Label("Listado Siso");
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
        // TÍTULO DE ASIGNATURA
        //-----------------------------------------------------------------------
        VBox titulo = new VBox(5);
        titulo.setPadding(new Insets(10, 20, 0, 20));

        Label principal = new Label("Listado 6784 – SISTEMAS OPERATIVOS");
        principal.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        titulo.getChildren().add(principal);

        //-----------------------------------------------------------------------
        // LISTADO DE PERSONAS
        //-----------------------------------------------------------------------
        VBox listado = new VBox(10);
        listado.setPadding(new Insets(10, 20, 10, 20));

        listado.getChildren().addAll(
                personaItem("Alejandra Hurtado", "Ing. Sistemas", null),
                personaItem("Fernando Cruz", "Ing. Civil", "Especializado en IA"),
                personaItem("John Jairo Alvarez", "Ing. Sistemas", "Especializado en desarrollo de sistemas seguros")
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
                titulo,
                listado,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Listado Siso");
        stage.show();
    }

    //----------------------------------------------------------------------------------
    // COMPONENTES REUTILIZABLES
    //----------------------------------------------------------------------------------

    private VBox personaItem(String nombre, String profesion, String especialidad) {
        Circle icono = new Circle(15, Color.web("#0E4C64"));

        Label nombreLabel = new Label(nombre);
        nombreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label profesionLabel = new Label(profesion);
        profesionLabel.setTextFill(Color.GRAY);

        VBox datos = new VBox(3, nombreLabel, profesionLabel);
        if (especialidad != null && !especialidad.isEmpty()) {
            Label espLabel = new Label(especialidad);
            espLabel.setTextFill(Color.GRAY);
            datos.getChildren().add(espLabel);
        }

        HBox box = new HBox(10, icono, datos);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #CCCCCC;");
        return new VBox(box);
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