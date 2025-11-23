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

public class GestionAsignaturasView {

    private TextField codigoField;
    private TextField nombreField;
    private TextField creditosField;
    private ToggleButton toggleIngles;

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

        Label saludo = new Label("Buenos días,\nDirector de carrera!");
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
        // BOTÓN PRINCIPAL
        //-----------------------------------------------------------------------
        Button gestionarBtn = new Button("Crear y gestionar asignaturas");
        gestionarBtn.setPrefWidth(330);
        gestionarBtn.setPrefHeight(40);
        gestionarBtn.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );
        gestionarBtn.setAlignment(Pos.CENTER);

        //-----------------------------------------------------------------------
        // BUSCADOR
        //-----------------------------------------------------------------------
        TextField buscador = new TextField();
        buscador.setPromptText("busque por código, nombre o semestre");
        buscador.setPrefWidth(320);
        buscador.setStyle("-fx-background-radius: 15; -fx-padding: 5 10 5 10;");

        //-----------------------------------------------------------------------
        // SECCIÓN "Nueva asignatura"
        //-----------------------------------------------------------------------
        HBox nuevaAsignaturaTitulo = new HBox();
        nuevaAsignaturaTitulo.setSpacing(10);
        nuevaAsignaturaTitulo.setAlignment(Pos.CENTER_LEFT);
        nuevaAsignaturaTitulo.setPadding(new Insets(10, 20, 0, 20));

        Circle punto = new Circle(6, Color.web("#0E4C64"));
        Label nuevaAsigLabel = new Label("Nueva asignatura");
        nuevaAsigLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        nuevaAsignaturaTitulo.getChildren().addAll(punto, nuevaAsigLabel);

        //-----------------------------------------------------------------------
        // FORMULARIO
        //-----------------------------------------------------------------------
        VBox form = new VBox();
        form.setSpacing(12);
        form.setPadding(new Insets(10, 20, 10, 20));

        codigoField = new TextField();
        nombreField = new TextField();
        creditosField = new TextField();

        VBox codigoBox = inputText("Digite el código de la asignatura", "código...", codigoField);
        VBox nombreBox = inputText("Nombre de la asignatura", "nombre...", nombreField);
        VBox creditosBox = inputText("¿Cuántos créditos tiene?", "créditos...", creditosField);

        VBox inglesBox = toggleField("¿Necesita Inglés?");
        toggleIngles = (ToggleButton) ((VBox) inglesBox.getChildren().get(0)).getChildren().get(1);

        form.getChildren().addAll(
                codigoBox,
                nombreBox,
                creditosBox,
                inglesBox
        );

        //-----------------------------------------------------------------------
        // BOTÓN REGISTRAR
        //-----------------------------------------------------------------------
        Button registrar = new Button("Registrar asignatura");
        registrar.setPrefWidth(330);
        registrar.setPrefHeight(40);
        registrar.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );

        registrar.setOnAction(e -> {
            try {
                String codigo = codigoField.getText().trim();
                String nombre = nombreField.getText().trim();
                String creditosStr = creditosField.getText().trim();

                if (codigo.isEmpty() || nombre.isEmpty() || creditosStr.isEmpty()) {
                    throw new Exception("Todos los campos son obligatorios");
                }

                int creditos = Integer.parseInt(creditosStr);

                Asignatura nuevaAsig = new Asignatura(codigo, nombre, creditos, 3);
                nuevaAsig.setRequiereIngles(toggleIngles.isSelected());

                controller.getRepoAsignaturas().agregar(nuevaAsig);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Éxito");
                alert.setHeaderText(null);
                alert.setContentText("Asignatura registrada exitosamente");
                alert.showAndWait();

                controller.mostrarAsignaturas();

            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Los créditos deben ser un número");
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
        volverBtn.setOnAction(e -> controller.mostrarAsignaturas());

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
                gestionarBtn,
                buscador,
                nuevaAsignaturaTitulo,
                form,
                registrarContenedor,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Gestión de asignaturas");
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

    private VBox toggleField(String label) {
        Label l = new Label(label);
        ToggleButton toggle = new ToggleButton();
        toggle.setPrefWidth(50);
        toggle.setPrefHeight(25);
        toggle.setStyle("-fx-background-radius: 15; -fx-background-color: lightgray;");

        toggle.selectedProperty().addListener((obs, old, selected) -> {
            if (selected) {
                toggle.setStyle("-fx-background-radius: 15; -fx-background-color: #0E4C64;");
            } else {
                toggle.setStyle("-fx-background-radius: 15; -fx-background-color: lightgray;");
            }
        });

        VBox box = new VBox(l, toggle);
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