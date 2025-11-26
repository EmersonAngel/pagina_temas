package com.example.pagina_temas;

import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        // Optional: enable software rendering to avoid potential GPU driver issues
        // Usage: add VM option -Dfx.software=true to force Prism software pipeline
        if ("true".equalsIgnoreCase(System.getProperty("fx.software"))) {
            System.setProperty("prism.order", "sw");
            System.setProperty("prism.verbose", "true");
        }
        Application.launch(HelloApplication.class, args);
    }
}
