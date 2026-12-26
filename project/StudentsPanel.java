import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.Random;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    public StudentsPanel() {
        if (mainPanel == null) {
            mainPanel = new JPanel(new java.awt.BorderLayout(10, 10));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            JPanel header = new JPanel(new java.awt.GridLayout(1, 2));
            header.add(new JLabel("Welcome, Abdallah"));
            header.add(new JLabel("Student CRUD System", SwingConstants.RIGHT));
            mainPanel.add(header, java.awt.BorderLayout.NORTH);
            studentTable = new JTable();
            mainPanel.add(new JScrollPane(studentTable), java.awt.BorderLayout.CENTER);
            JPanel buttons = new JPanel(new java.awt.GridLayout(1, 3, 10, 0));
            addNewButton = new JButton("Add New");
            editButton = new JButton("Edit");
            deleteButton = new JButton("Delete");
            buttons.add(addNewButton);
            buttons.add(editButton);
            buttons.add(deleteButton);
            mainPanel.add(buttons, java.awt.BorderLayout.SOUTH);
        }
        // Visual styling only; the button logic below stays unchanged.
        mainPanel.setBackground(QuizStyle.BACKGROUND);
        QuizStyle.button(addNewButton, new java.awt.Color(27, 132, 91));
        QuizStyle.button(editButton, new java.awt.Color(41, 105, 180));
        QuizStyle.button(deleteButton, new java.awt.Color(190, 57, 64));
        QuizStyle.table(studentTable);
        java.awt.Component north = ((java.awt.BorderLayout) mainPanel.getLayout()).getLayoutComponent(java.awt.BorderLayout.NORTH);
        if (north instanceof JPanel) {
            JPanel header = (JPanel) north;
            header.setBackground(QuizStyle.NAVY);
            header.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
            for (java.awt.Component component : header.getComponents()) {
                component.setForeground(java.awt.Color.WHITE);
                component.setFont(component.getFont().deriveFont(java.awt.Font.BOLD, 16f));
            }
        }
        java.awt.Component south = ((java.awt.BorderLayout) mainPanel.getLayout()).getLayoutComponent(java.awt.BorderLayout.SOUTH);
        if (south != null) south.setBackground(QuizStyle.BACKGROUND);
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});






        addNewButton.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(mainPanel, "Enter ID");
            if (id == null) return;
            String name = JOptionPane.showInputDialog(mainPanel, "Enter Name");
            if (name == null) return;
            String age = JOptionPane.showInputDialog(mainPanel, "Enter Age");
            if (age == null) return;
            String email = JOptionPane.showInputDialog(mainPanel, "Enter Email");
            if (email == null) return;
            String phone = JOptionPane.showInputDialog(mainPanel, "Enter Phone");
            if (phone == null) return;
            model.addRow(new Object[]{id, name, age, email, phone});
        });

        deleteButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row != -1) {
                model.removeRow(studentTable.convertRowIndexToModel(row));
            } else {
                JOptionPane.showMessageDialog(mainPanel, "Select a student");
            }
        });

        editButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row != -1) {
                row = studentTable.convertRowIndexToModel(row);
                for (int i = 0; i < model.getColumnCount(); i++) {
                    String value = JOptionPane.showInputDialog(mainPanel,
                            "Edit " + model.getColumnName(i), model.getValueAt(row, i));
                    if (value != null) {
                        model.setValueAt(value, row, i);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(mainPanel, "Select a student");
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
