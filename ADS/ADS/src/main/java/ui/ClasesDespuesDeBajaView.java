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

public class ClasesDespuesDeBajaView {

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

        Label saludo = new Label("Clases después de la baja");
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
        // INFORMACIÓN DE LA ASIGNATURA
        //-----------------------------------------------------------------------
        VBox infoAsignatura = new VBox(5);
        infoAsignatura.setPadding(new Insets(10, 20, 0, 20));

        Label nombre = new Label("6784 - SISTEMAS OPERATIVOS");
        nombre.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label detalles = new Label("3 créditos · 2025/2");
        detalles.setTextFill(Color.GRAY);

        ProgressBar progreso = new ProgressBar(0.85);
        progreso.setPrefWidth(300);
        Label progresoLabel = new Label("85 % progreso");
        progresoLabel.setTextFill(Color.GRAY);

        infoAsignatura.getChildren().addAll(nombre, detalles, progreso, progresoLabel);

        //-----------------------------------------------------------------------
        // LISTA DE CLASES
        //-----------------------------------------------------------------------
        VBox listaClases = new VBox(15);
        listaClases.setPadding(new Insets(10, 20, 10, 20));

        listaClases.getChildren().addAll(
                claseItem("John Jairo Alvarez", "Lunes 8-10am", "102-2", "24/30 cupos", "3er semestre"),
                claseItem("Fernando Cruz", "Jueves 7-9am", "508-3", "29/30 cupos", "3er semestre")
        );

        //-----------------------------------------------------------------------
        // BOTÓN AÑADIR CLASE
        //-----------------------------------------------------------------------
        Button añadirClase = new Button("Añadir nueva clase");
        añadirClase.setPrefWidth(330);
        añadirClase.setPrefHeight(40);
        añadirClase.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );

        VBox añadirContenedor = new VBox(añadirClase);
        añadirContenedor.setPadding(new Insets(10));
        añadirContenedor.setAlignment(Pos.CENTER);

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
                menuItem("Clases"),
                menuItem("Notific.")
        );

        //-----------------------------------------------------------------------
        // ARMAR TODO
        //-----------------------------------------------------------------------
        root.getChildren().addAll(
                header,
                infoAsignatura,
                listaClases,
                añadirContenedor,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Clases después de la baja");
        stage.show();
    }

    //----------------------------------------------------------------------------------
    // COMPONENTES REUTILIZABLES
    //----------------------------------------------------------------------------------

    private VBox claseItem(String profesor, String horario, String salon, String cupos, String semestre) {
        Label profLabel = new Label(profesor);
        profLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label horarioLabel = new Label(horario);
        Label salonLabel = new Label(salon);
        Label cuposLabel = new Label(cupos);
        Label semestreLabel = new Label(semestre);

        VBox datos = new VBox(3, horarioLabel, salonLabel, cuposLabel, semestreLabel);
        datos.setPadding(new Insets(5, 0, 0, 0));

        VBox claseBox = new VBox(5, profLabel, datos);
        claseBox.setPadding(new Insets(10));
        claseBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #CCCCCC;");
        return claseBox;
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
