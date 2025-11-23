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

public class ConsultaAcademicaView {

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

        Label saludo = new Label("Consulta académica");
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
        // TÍTULO DE SECCIÓN
        //-----------------------------------------------------------------------
        VBox titulo = new VBox(5);
        titulo.setPadding(new Insets(10, 20, 0, 20));

        Label principal = new Label("¿Qué clase quiere inspeccionar?");
        principal.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        titulo.getChildren().add(principal);

        //-----------------------------------------------------------------------
        // LISTA DE CLASES
        //-----------------------------------------------------------------------
        VBox listaClases = new VBox(15);
        listaClases.setPadding(new Insets(10, 20, 10, 20));

        List<Clase> todasClases = controller.getRepoClases().obtenerTodas();

        for (Clase clase : todasClases) {
            VBox claseBox = claseItem(
                    clase.getAsignatura().getCodigo() + " - " + clase.getAsignatura().getNombre(),
                    clase.getProfesor().getNombre(),
                    clase.getHorario(),
                    clase.getSalon(),
                    clase
            );
            listaClases.getChildren().add(claseBox);
        }

        //-----------------------------------------------------------------------
        // BOTÓN VOLVER
        //-----------------------------------------------------------------------
        Button volverBtn = new Button("← Volver");
        volverBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #0E4C64; -fx-font-weight: bold;");
        volverBtn.setOnAction(e -> controller.mostrarVistaDirectivo());

        VBox volverBox = new VBox(volverBtn);
        volverBox.setPadding(new Insets(0, 20, 0, 20));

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
                volverBox,
                titulo,
                listaClases,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Consulta académica");
        stage.show();
    }

    private VBox claseItem(String codigoNombre, String profesor, String horario, String salon, Clase clase) {
        Label nombreLabel = new Label(codigoNombre);
        nombreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label profesorLabel = new Label(profesor);
        Label horarioLabel = new Label(horario);
        Label salonLabel = new Label(salon);

        VBox datos = new VBox(3, profesorLabel, horarioLabel, salonLabel);
        datos.setPadding(new Insets(5, 0, 0, 0));

        Button boton = new Button("+");
        boton.setPrefSize(30, 30);
        boton.setStyle("-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;");
        boton.setOnAction(e -> mostrarDetallesClase(clase));

        HBox fila = new HBox(10);
        fila.setAlignment(Pos.CENTER_LEFT);
        fila.setPadding(new Insets(10));
        fila.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #CCCCCC;");

        VBox infoBox = new VBox(nombreLabel, datos);
        HBox.setHgrow(infoBox, Priority.ALWAYS);
        fila.getChildren().addAll(infoBox, boton);

        return new VBox(fila);
    }

    private Button menuItem(String text) {
        Button btn = new Button(text);
        btn.setTextFill(Color.WHITE);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setStyle("-fx-background-color: transparent;");
        return btn;
    }

    private void mostrarDetallesClase(Clase clase) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Detalles de la clase");
        alert.setHeaderText(clase.getAsignatura().getNombre());

        StringBuilder sb = new StringBuilder();
        sb.append("Profesor: ").append(clase.getProfesor().getNombre()).append("\n");
        sb.append("Horario: ").append(clase.getHorario()).append("\n");
        sb.append("Salón: ").append(clase.getSalon()).append("\n");
        sb.append("Cupos: ").append(clase.getEstudiantesInscritos().size())
                .append("/").append(clase.getCupoMaximo()).append("\n\n");
        sb.append("Estudiantes inscritos:\n");

        if (clase.getEstudiantesInscritos().isEmpty()) {
            sb.append("(Ninguno)");
        } else {
            for (Estudiante est : clase.getEstudiantesInscritos()) {
                sb.append("• ").append(est.getNombre())
                        .append(" - ").append(est.getPrograma()).append("\n");
            }
        }

        alert.setContentText(sb.toString());
        alert.showAndWait();
    }
}