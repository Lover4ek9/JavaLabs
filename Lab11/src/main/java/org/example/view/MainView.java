package org.example.view;

import org.example.model.Pupsik;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainView extends JFrame {
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Name", "Type", "Health", "Strength", "Rank"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);
    private final JButton add = new JButton("Add");
    private final JButton edit = new JButton("Edit");
    private final JButton delete = new JButton("Delete");
    private final JButton sort = new JButton("Sort");

    public MainView() {
        super("Pupsik Army");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 460);
        setLocationRelativeTo(null);
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(32, 63, 54));
        JLabel title = new JLabel("  Pupsik Army");
        title.setFont(new Font("Dialog", Font.BOLD, 25));
        title.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 60));
        header.add(title, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel buttons = new JPanel();
        buttons.add(add);
        buttons.add(edit);
        buttons.add(delete);
        buttons.add(sort);
        add(buttons, BorderLayout.SOUTH);
    }

    public void showArmy(List<Pupsik> army) {
        model.setRowCount(0);
        for (Pupsik p : army) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getType(),
                    p.getHealth(), p.getStrength(), p.getRank()});
        }
    }

    public Integer selectedId() {
        int row = table.getSelectedRow();
        return row == -1 ? null : (Integer) model.getValueAt(row, 0);
    }

    public JButton getAddButton() { return add; }
    public JButton getEditButton() { return edit; }
    public JButton getDeleteButton() { return delete; }
    public JButton getSortButton() { return sort; }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
