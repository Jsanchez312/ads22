package controller;

import javafx.stage.Stage;
import model.*;
import ui.*;

public class AppController {
    private static AppController instance;
    private Stage primaryStage;
    private Usuario usuarioActual;

    // Repositorios
    private RepositorioAsignaturas repoAsignaturas;
    private RepositorioClases repoClases;
    private RepositorioEstudiantes repoEstudiantes;
    private RepositorioProfesores repoProfesores;

    private AppController() {
        repoAsignaturas = new RepositorioAsignaturas();
        repoClases = new RepositorioClases();
        repoEstudiantes = new RepositorioEstudiantes();
        repoProfesores = new RepositorioProfesores();
        cargarDatosPrueba();
    }

    public static AppController getInstance() {
        if (instance == null) {
            instance = new AppController();
        }
        return instance;
    }

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    // Navegación
    public void mostrarLogin() {
        new LoginPageView().start(primaryStage);
    }

    public void mostrarVistaDirectivo() {
        new VistaDirectivoView().start(primaryStage);
    }

    public void mostrarHorarioEstudiante() {
        new HorarioEstudianteView().start(primaryStage);
    }

    public void mostrarInscripcionEstudiante() {
        new InscripcionEstudianteView().start(primaryStage);
    }

    public void mostrarAsignaturas() {
        new AsignaturasView().start(primaryStage);
    }

    public void mostrarClasesAsignatura(Asignatura asignatura) {
        new ClasesAsignaturaView(asignatura).start(primaryStage);
    }

    public void mostrarGestionAsignaturas() {
        new GestionAsignaturasView().start(primaryStage);
    }

    public void mostrarNuevaClase(Asignatura asignatura) {
        new NuevaClaseView(asignatura).start(primaryStage);
    }

    public void mostrarBajaEstudiantes(Clase clase) {
        new BajaEstudiantesView(clase).start(primaryStage);
    }

    public void mostrarConsultaAcademica() {
        new ConsultaAcademicaView().start(primaryStage);
    }

    public void mostrarListado() {
        new ListadoView().start(primaryStage);
    }

    public void mostrarListadoSiso() {
        new ListadoSisoView().start(primaryStage);
    }

    // Repositorios
    public RepositorioAsignaturas getRepoAsignaturas() {
        return repoAsignaturas;
    }

    public RepositorioClases getRepoClases() {
        return repoClases;
    }

    public RepositorioEstudiantes getRepoEstudiantes() {
        return repoEstudiantes;
    }

    public RepositorioProfesores getRepoProfesores() {
        return repoProfesores;
    }

    private void cargarDatosPrueba() {
        // Crear profesores
        Profesor bianca = new Profesor("P001", "Bianca López", "Ingeniería de Sistemas");
        Profesor fernando = new Profesor("P002", "Fernando Cruz", "Ingeniería de Sistemas");
        Profesor gerardo = new Profesor("P003", "Gerardo Lopez", "Ingeniería de Sistemas");
        Profesor alejandra = new Profesor("P004", "Alejandra Hurtado", "Ingeniería de Sistemas");
        Profesor johnJairo = new Profesor("P005", "John Jairo Alvarez", "Ingeniería de Sistemas");

        repoProfesores.agregar(bianca);
        repoProfesores.agregar(fernando);
        repoProfesores.agregar(gerardo);
        repoProfesores.agregar(alejandra);
        repoProfesores.agregar(johnJairo);

        // Crear asignaturas
        Asignatura basesDatos = new Asignatura("3244", "BASES DE DATOS I", 4, 3);
        Asignatura sistemasOp = new Asignatura("6784", "SISTEMAS OPERATIVOS", 3, 3);
        Asignatura progAvanzada = new Asignatura("5686", "PROGRAMACIÓN AVANZADA", 3, 3);

        repoAsignaturas.agregar(basesDatos);
        repoAsignaturas.agregar(sistemasOp);
        repoAsignaturas.agregar(progAvanzada);

        // Crear clases
        Clase claseBaseDatos1 = new Clase("C001", basesDatos, bianca, "Jueves 5-7pm", "504-3", 30, 3);
        Clase claseSistemasOp1 = new Clase("C002", sistemasOp, fernando, "Jueves 7-9am", "508-3", 30, 3);
        Clase claseSistemasOp2 = new Clase("C003", sistemasOp, alejandra, "Jueves 4-6pm", "304-52", 30, 3);
        Clase claseSistemasOp3 = new Clase("C004", sistemasOp, johnJairo, "Lunes 8-10am", "102-2", 30, 3);
        Clase claseProgAvanzada1 = new Clase("C005", progAvanzada, gerardo, "Lunes 4-7pm", "204-51", 30, 3);

        repoClases.agregar(claseBaseDatos1);
        repoClases.agregar(claseSistemasOp1);
        repoClases.agregar(claseSistemasOp2);
        repoClases.agregar(claseSistemasOp3);
        repoClases.agregar(claseProgAvanzada1);

        // Agregar clases a asignaturas
        basesDatos.agregarClase(claseBaseDatos1);
        sistemasOp.agregarClase(claseSistemasOp1);
        sistemasOp.agregarClase(claseSistemasOp2);
        sistemasOp.agregarClase(claseSistemasOp3);
        progAvanzada.agregarClase(claseProgAvanzada1);

        // Crear estudiantes
        Estudiante luis = new Estudiante("E001", "Luis Díaz", "Ingeniería de Sistemas");
        Estudiante juan = new Estudiante("E002", "Juan David Mora", "Ingeniería de Sistemas");
        Estudiante radamel = new Estudiante("E003", "Radamel Falcao", "Ingeniería de Sistemas");
        Estudiante alexa = new Estudiante("E004", "Alexa Villa", "Ingeniería de Sistemas");
        Estudiante valeria = new Estudiante("E005", "Valeria Lopez", "Ingeniería Mecatrónica");

        repoEstudiantes.agregar(luis);
        repoEstudiantes.agregar(juan);
        repoEstudiantes.agregar(radamel);
        repoEstudiantes.agregar(alexa);
        repoEstudiantes.agregar(valeria);

        // Inscribir estudiantes en clases
        try {
            claseSistemasOp1.inscribirEstudiante(luis);
            claseSistemasOp1.inscribirEstudiante(juan);
            claseSistemasOp1.inscribirEstudiante(radamel);
            claseProgAvanzada1.inscribirEstudiante(luis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}