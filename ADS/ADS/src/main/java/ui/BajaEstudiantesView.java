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
import model.Clase;

public class BajaEstudiantesView {

    public BajaEstudiantesView(Clase clase) {
    }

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

        Label saludo = new Label("Baja de estudiantes");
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

        //-----------------------------------------------------------------------
        // TÍTULO DE SECCIÓN
        //-----------------------------------------------------------------------
        VBox titulo = new VBox(5);
        titulo.setPadding(new Insets(10, 20, 0, 20));

        Label principal = new Label("¡Estudiantes dados de baja!");
        principal.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        Label detalle = new Label("6784-SISTEMAS OPERATIVOS - Alejandra Hurtado");
        detalle.setTextFill(Color.GRAY);

        titulo.getChildren().addAll(principal, detalle);

        //-----------------------------------------------------------------------
        // LISTA DE ESTUDIANTES
        //-----------------------------------------------------------------------
        VBox listaEstudiantes = new VBox(10);
        listaEstudiantes.setPadding(new Insets(10, 20, 10, 20));

        listaEstudiantes.getChildren().addAll(
                estudianteItem("Alexa Villa", "ing sistemas"),
                estudianteItem("Luis Alvarez", "ing sistemas"),
                estudianteItem("Fernando Ruiz", "ing sistemas"),
                estudianteItem("Valeria Lopez", "ing. mecatronica"),
                estudianteItem("Luis Suarez", "ing sistemas"),
                estudianteItem("James Rodríguez", "ing. mecatronica"),
                estudianteItem("Luis Diaz", "ing sistemas"),
                estudianteItem("Juan David Mora", "ing sistemas"),
                estudianteItem("Radamel Falcao", "ing sistemas"),
                estudianteItem("Gerardo Villanil", "ing. mecatronica"),
                estudianteItem("José Caro", "ing. mecatronica")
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
                listaEstudiantes,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Baja de estudiantes");
        stage.show();
    }

    //----------------------------------------------------------------------------------
    // COMPONENTES REUTILIZABLES
    //----------------------------------------------------------------------------------

    private HBox estudianteItem(String nombre, String programa) {
        Circle icono = new Circle(15, Color.web("#0E4C64"));

        VBox datos = new VBox(
                new Label(nombre),
                new Label(programa)
        );
        datos.setSpacing(3);

        HBox box = new HBox(10, icono, datos);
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
