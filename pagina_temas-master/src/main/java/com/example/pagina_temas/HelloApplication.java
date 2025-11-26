package com.example.pagina_temas;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

import java.net.URL;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        WebView webView = new WebView();
        WebEngine engine = webView.getEngine();
        System.out.println("[WebView] UA: " + engine.getUserAgent());

        // Diagnose loading issues and provide graceful fallbacks
        engine.getLoadWorker().exceptionProperty().addListener((obs, oldEx, ex) -> {
            if (ex != null) {
                System.err.println("[WebView] Exception: " + ex.getMessage());
            }
        });
        engine.getLoadWorker().stateProperty().addListener((obs, old, state) -> {
            switch (state) {
                case SUCCEEDED -> System.out.println("[WebView] index.html loaded successfully");
                case FAILED, CANCELLED -> {
                    Throwable ex = engine.getLoadWorker().getException();
                    String msg = ex != null ? ex.getMessage() : "Estado: " + state;
                    String html = "<div style='font-family:Segoe UI, Arial; padding:16px'>" +
                            "<h2>Recurso no cargado</h2>" +
                            "<p>Ocurrió un problema al cargar el contenido local.</p>" +
                            "<pre style='background:#222;color:#ddd;padding:12px;border-radius:8px;white-space:pre-wrap'>" + msg + "</pre>" +
                            "</div>";
                    engine.loadContent(html, "text/html");
                }
            }
        });

        // Try both resource lookups (relative and absolute)
        URL url = HelloApplication.class.getResource("index.html");
        if (url == null) {
            url = HelloApplication.class.getResource("/com/example/pagina_temas/index.html");
        }
        if (url != null) {
            engine.load(url.toExternalForm());
        } else {
            engine.loadContent("<h1>Recurso no encontrado</h1><p>No se encontró index.html</p>", "text/html");
        }

        BorderPane root = new BorderPane(webView);
        Scene scene = new Scene(root, 1200, 800);

        stage.setTitle("POO en Java - Guía educativa");
        stage.setScene(scene);
        stage.show();
    }
}
