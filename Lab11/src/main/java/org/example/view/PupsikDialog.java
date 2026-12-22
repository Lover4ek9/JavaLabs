package org.example.view;

import org.example.model.Pupsik;
import org.example.model.Rank;
import javax.swing.*;
import java.awt.*;

public class PupsikDialog extends JDialog {
    private final JTextField name = new JTextField();
    private final JTextField health = new JTextField("100");
    private final JTextField strength = new JTextField("50");
    private final JComboBox<Rank> rank = new JComboBox<>(Rank.values());
    private final JComboBox<String> type = new JComboBox<>(new String[]{"Soldier", "Medic"});
    private final JButton save = new JButton("Save");

    public PupsikDialog(JFrame owner, String title, Pupsik current) {
        super(owner, title, true);
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        form.add(new JLabel("Name")); form.add(name);
        form.add(new JLabel("Health")); form.add(health);
        form.add(new JLabel("Strength")); form.add(strength);
        form.add(new JLabel("Rank")); form.add(rank);
        form.add(new JLabel("Type")); form.add(type);
        if (current != null) {
            name.setText(current.getName());
            health.setText(String.valueOf(current.getHealth()));
            strength.setText(String.valueOf(current.getStrength()));
            rank.setSelectedItem(current.getRank());
            type.setSelectedItem(current.getType());
        }
        JButton cancel = new JButton("Cancel");
        cancel.addActionListener(e -> dispose());
        JPanel buttons = new JPanel();
        buttons.add(save);
        buttons.add(cancel);
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        setSize(380, 280);
        setLocationRelativeTo(owner);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    public String getPupsikName() { return name.getText(); }
    public int getHealthValue() { return Integer.parseInt(health.getText().trim()); }
    public int getStrengthValue() { return Integer.parseInt(strength.getText().trim()); }
    public Rank getRankValue() { return (Rank) rank.getSelectedItem(); }
    public String getTypeValue() { return (String) type.getSelectedItem(); }
    public JButton getSaveButton() { return save; }
}
