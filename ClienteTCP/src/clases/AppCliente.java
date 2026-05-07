package clases;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class AppCliente extends Application {

    private final String SERVER_IP = "192.168.56.102";
    private final int SERVER_PORT = 2025;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Sistema de Control de Asistencia");

        Label lblNombre = new Label("Nombre del Empleado:");
        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Ej. Juan Perez");

        Label lblAccion = new Label("Seleccione el registro:");
        ComboBox<String> cbAccion = new ComboBox<>();
        cbAccion.getItems().addAll(
                "Hora de Ingreso",
                "Salida al almuerzo",
                "Entrada del almuerzo",
                "Salida"
        );
        cbAccion.setValue("Hora de Ingreso");

        Button btnRegistrar = new Button("Registrar");
        btnRegistrar.setStyle("-fx-font-weight: bold; -fx-base: #2196F3; -fx-text-fill: white;");

        TextArea txtLog = new TextArea();
        txtLog.setEditable(false);
        txtLog.setPrefHeight(100);
        txtLog.setWrapText(true);

        btnRegistrar.setOnAction(e -> {
            String nombre = txtNombre.getText().trim();
            String accion = cbAccion.getValue();

            if (nombre.isEmpty()) {
                mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos", "Por favor, ingresa tu nombre.");
                return;
            }

            String respuesta = procesarPeticionTCP(nombre, accion);
            txtLog.appendText(respuesta + "\n");
        });

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER_LEFT);
        layout.getChildren().addAll(lblNombre, txtNombre, lblAccion, cbAccion, btnRegistrar, new Label("Respuesta del Servidor:"), txtLog);

        Scene scene = new Scene(layout, 380, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private String procesarPeticionTCP(String nombre, String accion) {
        try (Socket socket = new Socket(SERVER_IP, SERVER_PORT);
             DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
             DataInputStream dis = new DataInputStream(socket.getInputStream())) {

            dos.writeUTF(nombre);

            dos.writeUTF(accion);

            return dis.readUTF();

        } catch (Exception ex) {
            return "Error de conexión con el servidor (" + SERVER_IP + "): " + ex.getMessage();
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String contenido) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(contenido);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}