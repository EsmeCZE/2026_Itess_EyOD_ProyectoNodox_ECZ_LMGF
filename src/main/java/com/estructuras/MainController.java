package com.estructuras;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.*;

public class MainController {

    @FXML
    private BorderPane rootPane;

    @FXML
    private VBox menuPrincipalView;

    private final LinkedList<String> listaLineal = new LinkedList<>(Arrays.asList("Nodo 10", "Nodo 20", "Nodo 30"));
    private final TreeSet<Integer> arbolBinario = new TreeSet<>(Arrays.asList(50, 30, 70, 20, 40, 60, 80));
    private final Map<String, List<String>> grafo = new LinkedHashMap<>();
    private final List<Integer> arregloDatos = new ArrayList<>(Arrays.asList(42, 15, 8, 23, 4, 16));

    public MainController() {
        grafo.put("A", new ArrayList<>(Arrays.asList("B", "C")));
        grafo.put("B", new ArrayList<>(Arrays.asList("A", "D")));
        grafo.put("C", new ArrayList<>(Arrays.asList("A", "D")));
        grafo.put("D", new ArrayList<>(Arrays.asList("B", "C")));
    }

    @FXML
    private void irAInicio() {
        rootPane.setCenter(menuPrincipalView);
    }

    @FXML
    private void salirAplicacion() {
        Platform.exit();
    }

    @FXML
    private void mostrarAcercaDe() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Acerca de");
        alert.setHeaderText("Sistema de Estructuras de Datos");
        alert.setContentText("Aplicación interactiva en JavaFX para explorar Listas, Pilas, Colas, Árboles, Grafos y Algoritmos de Ordenamiento/Búsqueda.");
        alert.showAndWait();
    }

    private VBox crearContenedorModulo(String titulo, String subtitulo, String colorAcento, Node contenido) {
        VBox contenedor = new VBox(18);
        contenedor.setAlignment(Pos.TOP_CENTER);
        contenedor.setPadding(new Insets(25, 45, 30, 45));

        HBox barraSuperior = new HBox(15);
        barraSuperior.setAlignment(Pos.CENTER_LEFT);
        barraSuperior.setMaxWidth(860);

        Button btnVolver = new Button("← Volver al Menú");
        btnVolver.setStyle("-fx-background-color: #374151; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 16; -fx-cursor: hand;");
        btnVolver.setOnAction(e -> irAInicio());

        VBox titulos = new VBox(4);
        Label lblTitulo = new Label(titulo);
        lblTitulo.setStyle("-fx-text-fill: " + colorAcento + "; -fx-font-size: 26px; -fx-font-weight: bold;");
        Label lblSub = new Label(subtitulo);
        lblSub.setStyle("-fx-text-fill: #cbd5e1; -fx-font-size: 14px;");
        titulos.getChildren().addAll(lblTitulo, lblSub);

        barraSuperior.getChildren().addAll(btnVolver, titulos);

        VBox tarjetaContenido = new VBox(15);
        tarjetaContenido.setMaxWidth(860);
        tarjetaContenido.setPrefHeight(500);
        tarjetaContenido.setPadding(new Insets(25));
        tarjetaContenido.setStyle("-fx-background-color: #1f2937; -fx-background-radius: 16; -fx-border-color: " + colorAcento + "; -fx-border-radius: 16; -fx-border-width: 1.5;");
        tarjetaContenido.getChildren().add(contenido);

        contenedor.getChildren().addAll(barraSuperior, tarjetaContenido);
        return contenedor;
    }

    @FXML
    private void abrirEstructurasLineales() {
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER_LEFT);

        Label lblEstado = new Label("Elementos actuales: " + listaLineal);
        lblEstado.setStyle("-fx-text-fill: #93c5fd; -fx-font-size: 18px; -fx-font-weight: bold;");
        lblEstado.setWrapText(true);

        TextField txtValor = new TextField();
        txtValor.setPromptText("Escribe un elemento (ej. Nodo 40)");
        txtValor.setMaxWidth(280);

        HBox botones = new HBox(10);
        Button btnPush = new Button("Apilar / Agregar al inicio (Push)");
        Button btnEncolar = new Button("Encolar / Agregar al final (Enqueue)");
        Button btnPop = new Button("Desapilar / Sacar primero (Pop/Dequeue)");

        String btnStyle = "-fx-background-color: #315b91; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 14; -fx-cursor: hand;";
        btnPush.setStyle(btnStyle);
        btnEncolar.setStyle(btnStyle);
        btnPop.setStyle("-fx-background-color: #991b1b; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 14; -fx-cursor: hand;");

        Label lblLog = new Label("Selecciona una operación para interactuar con la estructura.");
        lblLog.setStyle("-fx-text-fill: #d1d5db; -fx-font-size: 14px;");

        btnPush.setOnAction(e -> {
            String val = txtValor.getText().trim();
            if (!val.isEmpty()) {
                listaLineal.addFirst(val);
                lblEstado.setText("Elementos actuales: " + listaLineal);
                lblLog.setText("Insertado al inicio (Pila Push): " + val);
                txtValor.clear();
            }
        });

        btnEncolar.setOnAction(e -> {
            String val = txtValor.getText().trim();
            if (!val.isEmpty()) {
                listaLineal.addLast(val);
                lblEstado.setText("Elementos actuales: " + listaLineal);
                lblLog.setText("Insertado al final (Cola Enqueue): " + val);
                txtValor.clear();
            }
        });

        btnPop.setOnAction(e -> {
            if (!listaLineal.isEmpty()) {
                String eliminado = listaLineal.removeFirst();
                lblEstado.setText("Elementos actuales: " + listaLineal);
                lblLog.setText("Elemento extraído del frente: " + eliminado);
            } else {
                lblLog.setText("La estructura está vacía.");
            }
        });

        botones.getChildren().addAll(btnPush, btnEncolar, btnPop);
        box.getChildren().addAll(lblEstado, txtValor, botones, lblLog);

        rootPane.setCenter(crearContenedorModulo("Estructuras Lineales", "Simulación interactiva de Listas, Pilas (LIFO) y Colas (FIFO)", "#93c5fd", box));
    }

    @FXML
    private void abrirArboles() {
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER_LEFT);

        Label lblInorden = new Label("Recorrido Inorden (ordenado): " + arbolBinario);
        lblInorden.setStyle("-fx-text-fill: #86efac; -fx-font-size: 18px; -fx-font-weight: bold;");
        lblInorden.setWrapText(true);

        TextField txtNumero = new TextField();
        txtNumero.setPromptText("Ingresa un número entero (ej. 45)");
        txtNumero.setMaxWidth(260);

        HBox botones = new HBox(10);
        Button btnInsertar = new Button("Insertar Nodo");
        Button btnBuscar = new Button("Buscar Nodo");
        Button btnEliminar = new Button("Eliminar Nodo");

        String btnStyle = "-fx-background-color: #34784b; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 14; -fx-cursor: hand;";
        btnInsertar.setStyle(btnStyle);
        btnBuscar.setStyle(btnStyle);
        btnEliminar.setStyle("-fx-background-color: #991b1b; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 14; -fx-cursor: hand;");

        Label lblResultado = new Label("Árbol Binario de Búsqueda (BST) listo.");
        lblResultado.setStyle("-fx-text-fill: #d1d5db; -fx-font-size: 14px;");

        btnInsertar.setOnAction(e -> {
            try {
                int num = Integer.parseInt(txtNumero.getText().trim());
                arbolBinario.add(num);
                lblInorden.setText("Recorrido Inorden (ordenado): " + arbolBinario);
                lblResultado.setText("Nodo " + num + " insertado correctamente.");
                txtNumero.clear();
            } catch (NumberFormatException ex) {
                lblResultado.setText("Por favor ingresa un número entero válido.");
            }
        });

        btnBuscar.setOnAction(e -> {
            try {
                int num = Integer.parseInt(txtNumero.getText().trim());
                boolean existe = arbolBinario.contains(num);
                lblResultado.setText(existe ? "El nodo " + num + " SÍ existe en el árbol." : "El nodo " + num + " NO se encontró.");
            } catch (NumberFormatException ex) {
                lblResultado.setText("Por favor ingresa un número entero válido.");
            }
        });

        btnEliminar.setOnAction(e -> {
            try {
                int num = Integer.parseInt(txtNumero.getText().trim());
                boolean removed = arbolBinario.remove(num);
                lblInorden.setText("Recorrido Inorden (ordenado): " + arbolBinario);
                lblResultado.setText(removed ? "Nodo " + num + " eliminado." : "El nodo " + num + " no existía.");
                txtNumero.clear();
            } catch (NumberFormatException ex) {
                lblResultado.setText("Por favor ingresa un número entero válido.");
            }
        });

        botones.getChildren().addAll(btnInsertar, btnBuscar, btnEliminar);
        box.getChildren().addAll(lblInorden, txtNumero, botones, lblResultado);

        rootPane.setCenter(crearContenedorModulo("Árboles", "Operaciones en Árbol Binario de Búsqueda (BST)", "#86efac", box));
    }

    @FXML
    private void abrirGrafos() {
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER_LEFT);

        TextArea areaAdyacencia = new TextArea();
        areaAdyacencia.setEditable(false);
        areaAdyacencia.setPrefHeight(160);
        areaAdyacencia.setStyle("-fx-control-inner-background: #111827; -fx-text-fill: #fdba74; -fx-font-family: monospace; -fx-font-size: 14px;");
        actualizarVistaGrafo(areaAdyacencia);

        HBox filaConexion = new HBox(10);
        TextField txtOrigen = new TextField();
        txtOrigen.setPromptText("Origen (ej. A)");
        txtOrigen.setPrefWidth(120);
        TextField txtDestino = new TextField();
        txtDestino.setPromptText("Destino (ej. E)");
        txtDestino.setPrefWidth(120);

        Button btnConectar = new Button("Agregar Arista");
        btnConectar.setStyle("-fx-background-color: #a56624; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 14; -fx-cursor: hand;");

        Label lblInfo = new Label("Lista de adyacencia de grafo no dirigido.");
        lblInfo.setStyle("-fx-text-fill: #d1d5db; -fx-font-size: 14px;");

        btnConectar.setOnAction(e -> {
            String u = txtOrigen.getText().trim().toUpperCase();
            String v = txtDestino.getText().trim().toUpperCase();
            if (!u.isEmpty() && !v.isEmpty() && !u.equals(v)) {
                grafo.putIfAbsent(u, new ArrayList<>());
                grafo.putIfAbsent(v, new ArrayList<>());
                if (!grafo.get(u).contains(v)) grafo.get(u).add(v);
                if (!grafo.get(v).contains(u)) grafo.get(v).add(u);
                actualizarVistaGrafo(areaAdyacencia);
                lblInfo.setText("Conexión agregada entre " + u + " y " + v);
                txtOrigen.clear();
                txtDestino.clear();
            }
        });

        filaConexion.getChildren().addAll(txtOrigen, txtDestino, btnConectar);
        box.getChildren().addAll(areaAdyacencia, filaConexion, lblInfo);

        rootPane.setCenter(crearContenedorModulo("Grafos", "Representación mediante Lista de Adyacencia", "#fdba74", box));
    }

    private void actualizarVistaGrafo(TextArea area) {
        StringBuilder sb = new StringBuilder("Lista de Adyacencia:\n");
        for (Map.Entry<String, List<String>> entry : grafo.entrySet()) {
            sb.append("  Vértice ").append(entry.getKey()).append(" -> ").append(entry.getValue()).append("\n");
        }
        area.setText(sb.toString());
    }

    @FXML
    private void abrirOrdenamientoBusqueda() {
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER_LEFT);

        Label lblArreglo = new Label("Arreglo actual: " + arregloDatos);
        lblArreglo.setStyle("-fx-text-fill: #d8b4fe; -fx-font-size: 18px; -fx-font-weight: bold;");

        HBox controles = new HBox(10);
        Button btnOrdenar = new Button("Ordenar (Ascendente)");
        Button btnDesordenar = new Button("Mezclar Aleatoriamente");
        TextField txtBuscar = new TextField();
        txtBuscar.setPromptText("Número a buscar");
        txtBuscar.setPrefWidth(140);
        Button btnBuscar = new Button("Buscar");

        String btnStyle = "-fx-background-color: #8050a5; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 14; -fx-cursor: hand;";
        btnOrdenar.setStyle(btnStyle);
        btnDesordenar.setStyle("-fx-background-color: #4b5563; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 14; -fx-cursor: hand;");
        btnBuscar.setStyle(btnStyle);

        Label lblEstado = new Label("Usa los botones para ordenar o buscar un elemento.");
        lblEstado.setStyle("-fx-text-fill: #d1d5db; -fx-font-size: 14px;");

        btnOrdenar.setOnAction(e -> {
            Collections.sort(arregloDatos);
            lblArreglo.setText("Arreglo actual: " + arregloDatos);
            lblEstado.setText("Arreglo ordenado de menor a mayor.");
        });

        btnDesordenar.setOnAction(e -> {
            Collections.shuffle(arregloDatos);
            lblArreglo.setText("Arreglo actual: " + arregloDatos);
            lblEstado.setText("Arreglo desordenado.");
        });

        btnBuscar.setOnAction(e -> {
            try {
                int objetivo = Integer.parseInt(txtBuscar.getText().trim());
                int idx = arregloDatos.indexOf(objetivo);
                if (idx != -1) {
                    lblEstado.setText("Elemento " + objetivo + " encontrado en el índice [" + idx + "].");
                } else {
                    lblEstado.setText("El número " + objetivo + " no está en el arreglo.");
                }
            } catch (NumberFormatException ex) {
                lblEstado.setText("Ingresa un número entero válido para buscar.");
            }
        });

        controles.getChildren().addAll(btnOrdenar, btnDesordenar, txtBuscar, btnBuscar);
        box.getChildren().addAll(lblArreglo, controles, lblEstado);

        rootPane.setCenter(crearContenedorModulo("Ordenamiento y Búsqueda", "Algoritmos sobre arreglos dinámicos", "#d8b4fe", box));
    }
}
