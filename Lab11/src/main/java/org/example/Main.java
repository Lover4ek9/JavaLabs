package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.controller.PupsikController;
import org.example.repository.CsvPupsikRepository;
import org.example.service.PupsikService;
import org.example.view.MainView;
import javax.swing.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);
        JComponent.setDefaultLocale(Locale.ENGLISH);
        SwingUtilities.invokeLater(() -> {
            try {
                PupsikService service = new PupsikService(new CsvPupsikRepository(Path.of("pupsiks.csv")));
                MainView view = new MainView();
                new PupsikController(service, view);
                view.setVisible(true);
            } catch (IOException | IllegalArgumentException e) {
                LOGGER.error("Could not load army", e);
                JOptionPane.showMessageDialog(null, "Could not load army data",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
