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

public class NuevaClaseView {

    private Asignatura asignatura;
    private ComboBox<Profesor> profesorCombo;
    private TextField horarioField;
    private TextField salonField;
    private TextField cupoField;
    private ComboBox<Integer> semestreCombo;

    public NuevaClaseView(Asignatura asignatura) {
        this.asignatura = asignatura;
    }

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

        Label saludo = new Label("Adición clase");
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

        Label principal = new Label("Agregar clase a: " + asignatura.getNombre());
        principal.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        titulo.getChildren().add(principal);

        //-----------------------------------------------------------------------
        // FORMULARIO
        //-----------------------------------------------------------------------
        VBox form = new VBox();
        form.setSpacing(12);
        form.setPadding(new Insets(10, 20, 10, 20));

        // Selector de profesor
        profesorCombo = new ComboBox<>();
        List<Profesor> profesores = controller.getRepoProfesores().obtenerTodos();
        profesorCombo.getItems().addAll(profesores);
        profesorCombo.setPromptText("Seleccione profesor...");
        profesorCombo.setPrefWidth(Double.MAX_VALUE);

        // Configurar cómo se muestra el profesor
        profesorCombo.setButtonCell(new ListCell<Profesor>() {
            @Override
            protected void updateItem(Profesor profesor, boolean empty) {
                super.updateItem(profesor, empty);
                if (empty || profesor == null) {
                    setText("Seleccione profesor...");
                } else {
                    setText(profesor.getNombre());
                }
            }
        });

        profesorCombo.setCellFactory(lv -> new ListCell<Profesor>() {
            @Override
            protected void updateItem(Profesor profesor, boolean empty) {
                super.updateItem(profesor, empty);
                setText(empty || profesor == null ? null : profesor.getNombre());
            }
        });

        VBox profesorBox = new VBox(new Label("Profesor que la va a dictar"), profesorCombo);
        profesorBox.setSpacing(5);

        // Campos de texto
        horarioField = new TextField();
        salonField = new TextField();
        cupoField = new TextField();

        // Selector de semestre
        semestreCombo = new ComboBox<>();
        semestreCombo.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        semestreCombo.setPromptText("Escoja el semestre");
        semestreCombo.setPrefWidth(Double.MAX_VALUE);

        VBox semestreBox = new VBox(new Label("¿En qué semestre se cursa esta clase?"), semestreCombo);
        semestreBox.setSpacing(5);

        form.getChildren().addAll(
                profesorBox,
                inputText("¿En qué horario la va a dictar?", "horario...", horarioField),
                inputText("¿En qué salón se hará la clase?", "salón...", salonField),
                inputText("Cupo máximo de estudiantes", "cupo max...", cupoField),
                semestreBox
        );

        //-----------------------------------------------------------------------
        // BOTÓN REGISTRAR
        //-----------------------------------------------------------------------
        Button registrar = new Button("Registrar clase");
        registrar.setPrefWidth(330);
        registrar.setPrefHeight(40);
        registrar.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );

        registrar.setOnAction(e -> {
            try {
                Profesor profesor = profesorCombo.getValue();
                String horario = horarioField.getText().trim();
                String salon = salonField.getText().trim();
                String cupoStr = cupoField.getText().trim();
                Integer semestre = semestreCombo.getValue();

                if (profesor == null || horario.isEmpty() || salon.isEmpty() ||
                        cupoStr.isEmpty() || semestre == null) {
                    throw new Exception("Todos los campos son obligatorios");
                }

                int cupo = Integer.parseInt(cupoStr);

                String claseId = "C" + System.currentTimeMillis();
                Clase nuevaClase = new Clase(claseId, asignatura, profesor,
                        horario, salon, cupo, semestre);

                controller.getRepoClases().agregar(nuevaClase);
                asignatura.agregarClase(nuevaClase);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Éxito");
                alert.setHeaderText(null);
                alert.setContentText("Clase registrada exitosamente");
                alert.showAndWait();

                controller.mostrarClasesAsignatura(asignatura);

            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("El cupo debe ser un número");
                alert.showAndWait();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        VBox registrarContenedor = new VBox(registrar);
        registrarContenedor.setPadding(new Insets(10));
        registrarContenedor.setAlignment(Pos.CENTER);

        //-----------------------------------------------------------------------
        // BOTÓN VOLVER
        //-----------------------------------------------------------------------
        Button volverBtn = new Button("← Volver");
        volverBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #0E4C64; -fx-font-weight: bold;");
        volverBtn.setOnAction(e -> controller.mostrarClasesAsignatura(asignatura));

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
        navInicio.setOnAction(e -> controller.mostrarAsignaturas());

        Button navAsig = menuItem("Asignaturas");
        navAsig.setOnAction(e -> controller.mostrarAsignaturas());

        Button navNotif = menuItem("Notific.");

        footer.getChildren().addAll(navInicio, navAsig, navNotif);

        //-----------------------------------------------------------------------
        // ARMAR TODO
        //-----------------------------------------------------------------------
        root.getChildren().addAll(
                header,
                volverBox,
                titulo,
                form,
                registrarContenedor,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Nueva clase");
        stage.show();
    }

    private VBox inputText(String label, String placeholder, TextField textField) {
        Label l = new Label(label);
        textField.setPromptText(placeholder);
        textField.setPrefHeight(35);
        textField.setStyle("-fx-background-radius: 10; -fx-padding: 5 10 5 10;");
        VBox box = new VBox(l, textField);
        box.setSpacing(5);
        return box;
    }

    private Button menuItem(String text) {
        Button btn = new Button(text);
        btn.setTextFill(Color.WHITE);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setStyle("-fx-background-color: transparent;");
        return btn;
    }
}