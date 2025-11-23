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

public class ClasesAsignaturaView {

    private Asignatura asignatura;

    public ClasesAsignaturaView(Asignatura asignatura) {
        this.asignatura = asignatura;
    }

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

        Label saludo = new Label("Clases asignatura");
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

        VBox infoAsignatura = new VBox(5);
        infoAsignatura.setPadding(new Insets(10, 20, 0, 20));

        Label nombre = new Label(asignatura.getCodigo() + " - " + asignatura.getNombre());
        nombre.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label detalles = new Label(asignatura.getCreditos() + " créditos · 2025/2");
        detalles.setTextFill(Color.GRAY);

        int progreso = asignatura.getProgreso();
        ProgressBar progresoBar = new ProgressBar(progreso / 100.0);
        progresoBar.setPrefWidth(300);
        Label progresoLabel = new Label(progreso + " % progreso");
        progresoLabel.setTextFill(Color.GRAY);

        infoAsignatura.getChildren().addAll(nombre, detalles, progresoBar, progresoLabel);

        VBox listaClases = new VBox(15);
        listaClases.setPadding(new Insets(10, 20, 10, 20));

        List<Clase> clases = controller.getRepoClases().obtenerPorAsignatura(asignatura);

        for (Clase clase : clases) {
            VBox claseBox = claseItem(
                    clase.getProfesor().getNombre(),
                    clase.getHorario(),
                    clase.getSalon(),
                    clase.getEstudiantesInscritos().size() + "/" + clase.getCupoMaximo() + " cupos",
                    clase.getSemestre() + "er semestre",
                    clase
            );
            listaClases.getChildren().add(claseBox);
        }

        Button añadirClase = new Button("Añadir nueva clase");
        añadirClase.setPrefWidth(330);
        añadirClase.setPrefHeight(40);
        añadirClase.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );
        añadirClase.setOnAction(e -> controller.mostrarNuevaClase(asignatura));

        VBox añadirContenedor = new VBox(añadirClase);
        añadirContenedor.setPadding(new Insets(10));
        añadirContenedor.setAlignment(Pos.CENTER);

        Button volverBtn = new Button("← Volver a asignaturas");
        volverBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #0E4C64; -fx-font-weight: bold;");
        volverBtn.setOnAction(e -> controller.mostrarAsignaturas());

        VBox volverBox = new VBox(volverBtn);
        volverBox.setPadding(new Insets(0, 20, 0, 20));

        HBox footer = new HBox();
        footer.setPrefHeight(65);
        footer.setSpacing(70);
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: #0E4C64;");

        Button navInicio = menuItem("Inicio");
        navInicio.setOnAction(e -> controller.mostrarAsignaturas());

        Button navClases = menuItem("Clases");
        Button navNotif = menuItem("Notific.");

        footer.getChildren().addAll(navInicio, navClases, navNotif);

        root.getChildren().addAll(
                header,
                volverBox,
                infoAsignatura,
                listaClases,
                añadirContenedor,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Clases asignatura");
        stage.show();
    }

    private VBox claseItem(String profesor, String horario, String salon,
                           String cupos, String semestre, Clase clase) {
        Label profLabel = new Label(profesor);
        profLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label horarioLabel = new Label(horario);
        Label salonLabel = new Label(salon);
        Label cuposLabel = new Label(cupos);
        Label semestreLabel = new Label(semestre);

        VBox datos = new VBox(3, horarioLabel, salonLabel, cuposLabel, semestreLabel);
        datos.setPadding(new Insets(5, 0, 0, 0));

        Button verEstudiantes = new Button("Ver estudiantes");
        verEstudiantes.setStyle("-fx-font-size: 10; -fx-background-color: #0E4C64; -fx-text-fill: white;");
        verEstudiantes.setOnAction(e -> mostrarEstudiantes(clase));

        VBox claseBox = new VBox(5, profLabel, datos, verEstudiantes);
        claseBox.setPadding(new Insets(10));
        claseBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #CCCCCC;");
        return claseBox;
    }

    private Button menuItem(String text) {
        Button btn = new Button(text);
        btn.setTextFill(Color.WHITE);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setStyle("-fx-background-color: transparent;");
        return btn;
    }

    private void mostrarEstudiantes(Clase clase) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Estudiantes inscritos");
        alert.setHeaderText(clase.getAsignatura().getNombre() + " - " + clase.getProfesor().getNombre());

        StringBuilder sb = new StringBuilder();
        if (clase.getEstudiantesInscritos().isEmpty()) {
            sb.append("No hay estudiantes inscritos");
        } else {
            for (Estudiante est : clase.getEstudiantesInscritos()) {
                sb.append("• ").append(est.getNombre())
                        .append(" (").append(est.getPrograma()).append(")\n");
            }
        }

        alert.setContentText(sb.toString());
        alert.showAndWait();
    }
}