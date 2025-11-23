package ui;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.*;
import java.util.List;

public class InscripcionEstudianteView {

    public void start(Stage stage) {
        AppController controller = AppController.getInstance();
        Usuario usuario = controller.getUsuarioActual();

        if (!(usuario instanceof Estudiante)) {
            return;
        }

        Estudiante estudiante = (Estudiante) usuario;

        BorderPane root = new BorderPane();

        // HEADER
        VBox header = new VBox(5);
        header.setStyle("-fx-background-color: #0d3b4c;");
        header.setPadding(new Insets(20));

        Label saludo = new Label("Buenos días,");
        saludo.setFont(Font.font(18));
        saludo.setTextFill(Color.WHITE);

        Label nombreEstudiante = new Label(estudiante.getNombre());
        nombreEstudiante.setFont(Font.font(14));
        nombreEstudiante.setTextFill(Color.WHITE);

        Button perfil = new Button("Estudiante");
        perfil.setStyle("""
            -fx-background-color: white;
            -fx-background-radius: 20px;
            -fx-text-fill: #0d3b4c;
            -fx-font-weight: bold;
            -fx-padding: 5 15;
        """);

        header.getChildren().addAll(saludo, nombreEstudiante, perfil);
        root.setTop(header);

        // CONTENIDO PRINCIPAL
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));

        Button tituloCard = new Button("Asignaturas disponibles");
        tituloCard.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 16px;
            -fx-font-weight: bold;
            -fx-background-radius: 30;
            -fx-padding: 10 20;
        """);
        tituloCard.setDisable(true);
        tituloCard.setOpacity(1);

        content.getChildren().add(tituloCard);

        // LISTA DE CLASES DISPONIBLES
        List<Clase> todasLasClases = controller.getRepoClases().obtenerTodas();

        for (Clase clase : todasLasClases) {
            if (clase.getCuposDisponibles() > 0 &&
                    !estudiante.getClasesInscritas().contains(clase)) {

                String info = clase.getAsignatura().getCodigo() + "- " +
                        clase.getAsignatura().getNombre() + "\n" +
                        clase.getProfesor().getNombre() + "\n" +
                        clase.getHorario() + "\n" +
                        clase.getSalon() + "\n" +
                        clase.getCuposDisponibles() + " cupos disponibles";

                HBox item = asignaturaItem(info, clase, estudiante);
                content.getChildren().add(item);
            }
        }

        // BOTÓN INGRESAR A MI HORARIO
        Button btnIngresar = new Button("Ingresar a mi horario");
        btnIngresar.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 10 20;
            -fx-background-radius: 20;
        """);
        btnIngresar.setMaxWidth(Double.MAX_VALUE);
        btnIngresar.setOnAction(e -> controller.mostrarHorarioEstudiante());

        content.getChildren().add(btnIngresar);

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        root.setCenter(scroll);

        // NAVBAR
        HBox navbar = new HBox(60);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #0d3b4c;");
        navbar.setPadding(new Insets(15));

        Button navInicio = navButton("Inicio");
        navInicio.setOnAction(e -> controller.mostrarHorarioEstudiante());

        Button navAsig = navButton("Asignaturas");
        navAsig.setOnAction(e -> controller.mostrarInscripcionEstudiante());

        Button navNotif = navButton("Notific.");

        navbar.getChildren().addAll(navInicio, navAsig, navNotif);
        root.setBottom(navbar);

        Scene scene = new Scene(root, 380, 720);
        stage.setScene(scene);
        stage.setTitle("Inscripción Estudiante");
        stage.show();
    }

    private HBox asignaturaItem(String info, Clase clase, Estudiante estudiante) {
        HBox box = new HBox(15);
        box.setPadding(new Insets(10));
        box.setAlignment(Pos.CENTER_LEFT);
        box.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        Label infoTxt = new Label(info);
        infoTxt.setFont(Font.font(14));
        HBox.setHgrow(infoTxt, Priority.ALWAYS);

        Button btnMas = new Button("+");
        btnMas.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 18px;
            -fx-font-weight: bold;
            -fx-background-radius: 50%;
            -fx-pref-width: 35;
            -fx-pref-height: 35;
        """);

        btnMas.setOnAction(e -> {
            try {
                clase.inscribirEstudiante(estudiante);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Éxito");
                alert.setHeaderText(null);
                alert.setContentText("Se ha inscrito exitosamente en la clase");
                alert.showAndWait();
                AppController.getInstance().mostrarInscripcionEstudiante();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        box.getChildren().addAll(infoTxt, btnMas);
        return box;
    }

    private Button navButton(String txt) {
        Button b = new Button(txt);
        b.setStyle("""
            -fx-background-color: transparent;
            -fx-text-fill: white;
            -fx-font-size: 14px;
        """);
        return b;
    }
}