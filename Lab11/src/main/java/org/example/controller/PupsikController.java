package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.Pupsik;
import org.example.service.*;
import org.example.view.MainView;
import org.example.view.PupsikDialog;
import javax.swing.*;
import java.io.IOException;

public class PupsikController {
    private static final Logger LOGGER = LogManager.getLogger(PupsikController.class);
    private final PupsikService service;
    private final MainView view;

    public PupsikController(PupsikService service, MainView view) {
        this.service = service;
        this.view = view;
        view.getAddButton().addActionListener(e -> openDialog(null));
        view.getEditButton().addActionListener(e -> edit());
        view.getDeleteButton().addActionListener(e -> delete());
        view.getSortButton().addActionListener(e -> sort());
        refresh();
    }

    private void refresh() {
        view.showArmy(service.getAll());
    }

    private void openDialog(Pupsik current) {
        PupsikDialog dialog = new PupsikDialog(view,
                current == null ? "Add Pupsik" : "Edit Pupsik", current);
        dialog.getSaveButton().addActionListener(e -> {
            try {
                if (current == null) {
                    service.add(dialog.getPupsikName(), dialog.getHealthValue(), dialog.getStrengthValue(),
                            dialog.getRankValue(), dialog.getTypeValue());
                } else {
                    service.edit(current.getId(), dialog.getPupsikName(), dialog.getHealthValue(), dialog.getStrengthValue(),
                            dialog.getRankValue(), dialog.getTypeValue());
                }
                dialog.dispose();
                refresh();
            } catch (NumberFormatException ex) {
                LOGGER.warn("Characteristics must be integers");
                view.showError("Enter whole numbers for health and strength");
            } catch (IllegalArgumentException | ArithmeticException ex) {
                view.showError(ex.getMessage());
            } catch (IOException ex) {
                view.showError("Could not save data");
            }
        });
        dialog.setVisible(true);
    }

    private void edit() {
        Integer id = view.selectedId();
        if (id == null) {
            view.showError("Select a Pupsik");
            return;
        }
        for (Pupsik p : service.getAll()) {
            if (p.getId() == id) {
                openDialog(p);
                return;
            }
        }
    }

    private void delete() {
        Integer id = view.selectedId();
        if (id == null) {
            view.showError("Select a Pupsik");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(view, "Delete this Pupsik?", "Delete", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            try {
                service.delete(id);
                refresh();
            } catch (IOException ex) {
                view.showError("Could not save data");
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            }
        }
    }

    private void sort() {
        Object choice = JOptionPane.showInputDialog(view, "Sort by:", "Sort",
                JOptionPane.QUESTION_MESSAGE, null, new String[]{"Strength", "Health"}, "Strength");
        if (choice != null) {
            SortStrategy strategy;
            if (choice.equals("Strength")) {
                strategy = new StrengthSort();
            } else {
                strategy = new HealthSort();
            }
            view.showArmy(service.sort(strategy));
        }
    }
}
