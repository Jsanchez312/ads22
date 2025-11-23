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
import javafx.stage.Stage;
import model.*;
import java.util.List;

public class HorarioEstudianteView {

    public void start(Stage stage) {
        AppController controller = AppController.getInstance();
        Usuario usuario = controller.getUsuarioActual();

        if (!(usuario instanceof Estudiante)) {
            return;
        }

        Estudiante estudiante = (Estudiante) usuario;

        BorderPane root = new BorderPane();

        // ENCABEZADO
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

        // CONTENIDO CENTRAL
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));

        Label semestre = new Label("Horario 2025/2");
        semestre.setFont(Font.font(16));
        content.getChildren().add(semestre);

        // Mostrar clases inscritas
        List<Clase> clasesInscritas = estudiante.getClasesInscritas();

        Color[] colores = {
                Color.web("#f5a623"),
                Color.web("#6cc24a"),
                Color.web("#4a90e2"),
                Color.web("#e24a4a")
        };

        for (int i = 0; i < clasesInscritas.size(); i++) {
            Clase clase = clasesInscritas.get(i);
            VBox card = crearTarjeta(
                    clase.getAsignatura().getNombre() + " – " + clase.getAsignatura().getCodigo(),
                    colores[i % colores.length],
                    clase.getProfesor().getNombre() + " - " + clase.getSalon()
            );
            content.getChildren().add(card);
        }

        // AVISO
        int creditosInscritos = clasesInscritas.stream()
                .mapToInt(c -> c.getAsignatura().getCreditos())
                .sum();
        int creditosFaltantes = Math.max(0, 18 - creditosInscritos);

        if (creditosFaltantes > 0) {
            VBox alert = new VBox();
            alert.setStyle("""
                -fx-background-color: white;
                -fx-padding: 15;
                -fx-background-radius: 10;
                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0, 0, 2);
            """);
            alert.setAlignment(Pos.CENTER);

            Label avisoTxt = new Label("Le hacen falta por inscribir " + creditosFaltantes + " créditos");
            alert.getChildren().add(avisoTxt);
            content.getChildren().add(alert);
        }

        // BOTONES
        Button btnRetirar = botonPrincipal("Retirar asignatura");
        btnRetirar.setOnAction(e -> mostrarDialogoRetirar(estudiante, stage));

        Button btnAñadir = botonPrincipal("Añadir asignatura");
        btnAñadir.setOnAction(e -> controller.mostrarInscripcionEstudiante());

        Button btnCambiar = botonPrincipal("Cambiar asignatura");

        content.getChildren().addAll(btnRetirar, btnAñadir, btnCambiar);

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
        stage.setTitle("Horario Estudiante");
        stage.show();
    }

    private VBox crearTarjeta(String titulo, Color puntoColor, String detalle) {
        VBox card = new VBox(8);
        card.setStyle("""
            -fx-background-color: white;
            -fx-padding: 15;
            -fx-background-radius: 12;
            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 2);
        """);

        Label title = new Label(titulo);
        title.setFont(Font.font(16));
        title.setStyle("-fx-font-weight: bold;");

        HBox info = new HBox(6);
        Circle punto = new Circle(5, puntoColor);
        Label detalleTxt = new Label(detalle);

        info.getChildren().addAll(punto, detalleTxt);
        card.getChildren().addAll(title, info);
        return card;
    }

    private Button botonPrincipal(String txt) {
        Button btn = new Button(txt);
        btn.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-background-radius: 20;
            -fx-font-size: 14px;
            -fx-padding: 10 20;
        """);
        btn.setMaxWidth(Double.MAX_VALUE);
        return btn;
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

    private void mostrarDialogoRetirar(Estudiante estudiante, Stage owner) {
        if (estudiante.getClasesInscritas().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Información");
            alert.setHeaderText(null);
            alert.setContentText("No tiene clases inscritas para retirar");
            alert.showAndWait();
            return;
        }

        Dialog<Clase> dialog = new Dialog<>();
        dialog.setTitle("Retirar asignatura");
        dialog.setHeaderText("Seleccione la clase que desea retirar:");

        VBox content = new VBox(10);
        content.setPadding(new Insets(20));

        ToggleGroup group = new ToggleGroup();

        for (Clase clase : estudiante.getClasesInscritas()) {
            RadioButton rb = new RadioButton(
                    clase.getAsignatura().getCodigo() + " - " +
                            clase.getAsignatura().getNombre()
            );
            rb.setUserData(clase);
            rb.setToggleGroup(group);
            content.getChildren().add(rb);
        }

        dialog.getDialogPane().setContent(content);

        ButtonType retirarButton = new ButtonType("Retirar", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(retirarButton, ButtonType.CANCEL);

        dialog.setResultConverter(button -> {
            if (button == retirarButton && group.getSelectedToggle() != null) {
                return (Clase) group.getSelectedToggle().getUserData();
            }
            return null;
        });

        dialog.showAndWait().ifPresent(clase -> {
            clase.retirarEstudiante(estudiante);
            AppController.getInstance().mostrarHorarioEstudiante();
        });
    }
}