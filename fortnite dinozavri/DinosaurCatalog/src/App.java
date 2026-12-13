
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;

public class App extends JFrame {
    private String url = "jdbc:sqlserver://127.0.0.1:1433;"
            + "databaseName=DinosaurCatalog;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private DefaultTableModel model;
    private JTable table;

    public App() {
        setTitle("Dinosaur Catalog - BRAYAN STANISLAVOV STOYANOV - 24180123");
        setSize(650, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Dinosaurs");

        JMenuItem addItem = new JMenuItem("Add Dinosaur");
        JMenuItem showItem = new JMenuItem("Show Dinosaurs");
        JMenuItem deleteItem = new JMenuItem("Delete Dinosaur");

        menu.add(addItem);
        menu.add(showItem);
        menu.add(deleteItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        String[] columns = {"ID", "Name", "Period", "Diet"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setDefaultEditor(Object.class, null);

        add(new JScrollPane(table));

        addItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addDinosaur();
            }
        });

        showItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showDinosaurs();
            }
        });

        deleteItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteDinosaur();
            }
        });

        setVisible(true);
    }

    private void showDinosaurs() {
        try (Connection connection = DriverManager.getConnection(url);
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery("SELECT * FROM Dinosaurs ORDER BY ID")) {

            model.setRowCount(0);

            while (result.next()) {
                model.addRow(new Object[]{
                    result.getInt("ID"),
                    result.getString("Name"),
                    result.getString("Period"),
                    result.getString("Diet")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void addDinosaur() {
        JTextField nameField = new JTextField();
        JTextField periodField = new JTextField();
        JTextField dietField = new JTextField();

        Object[] fields = {
            "Name:", nameField,
            "Period:", periodField,
            "Diet:", dietField
        };

        int option = JOptionPane.showConfirmDialog(
            this, fields, "Add Dinosaur",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            String period = periodField.getText().trim();
            String diet = dietField.getText().trim();

            if (name.isEmpty() || period.isEmpty() || diet.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill in all fields!");
                return;
            }

            String sql = "INSERT INTO Dinosaurs (Name, Period, Diet) VALUES (?, ?, ?)";

            try (Connection connection = DriverManager.getConnection(url);
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, name);
                statement.setString(2, period);
                statement.setString(3, diet);
                statement.executeUpdate();

                JOptionPane.showMessageDialog(this, "Dinosaur added!");
                showDinosaurs();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }

    private void deleteDinosaur() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a dinosaur first!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);

        int option = JOptionPane.showConfirmDialog(
            this, "Delete the selected dinosaur?",
            "Delete Dinosaur", JOptionPane.YES_NO_OPTION
        );

        if (option == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM Dinosaurs WHERE ID = ?";

            try (Connection connection = DriverManager.getConnection(url);
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, id);
                statement.executeUpdate();

                JOptionPane.showMessageDialog(this, "Dinosaur deleted!");
                showDinosaurs();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new App();
    }
}
