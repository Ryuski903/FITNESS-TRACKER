import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FitnessDashboard extends JFrame {
    private FitnessManager manager;
    private JTable table;
    private DefaultTableModel model;
    private JLabel totalStepsLabel, totalCaloriesLabel;

    public FitnessDashboard() {
        manager = new FitnessManager();

        setTitle("Fitness Tracker Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout setup
        setLayout(new BorderLayout());

        // ===== Input Panel =====
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Daily Record"));

        JTextField dateField = new JTextField();
        JTextField stepsField = new JTextField();
        JTextField caloriesField = new JTextField();
        JTextField exerciseField = new JTextField();

        JButton addButton = new JButton("Add Record");

        inputPanel.add(new JLabel("Date (DD/MM/YYYY):"));
        inputPanel.add(dateField);
        inputPanel.add(new JLabel("Steps:"));
        inputPanel.add(stepsField);
        inputPanel.add(new JLabel("Calories:"));
        inputPanel.add(caloriesField);
        inputPanel.add(new JLabel("Exercise:"));
        inputPanel.add(exerciseField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        // ===== Table Panel =====
        String[] columns = {"Date", "Steps", "Calories", "Exercise"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== Stats Panel =====
        JPanel statsPanel = new JPanel(new GridLayout(1, 2));
        totalStepsLabel = new JLabel("Total Steps: 0");
        totalCaloriesLabel = new JLabel("Total Calories: 0");
        statsPanel.add(totalStepsLabel);
        statsPanel.add(totalCaloriesLabel);
        add(statsPanel, BorderLayout.SOUTH);

        // ===== Add Record Button Action =====
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String date = dateField.getText();
                    int steps = Integer.parseInt(stepsField.getText());
                    int calories = Integer.parseInt(caloriesField.getText());
                    String exercise = exerciseField.getText();

                    UserRecord record = new UserRecord(date, steps, calories, exercise);
                    manager.addRecord(record);

                    model.addRow(new Object[]{date, steps, calories, exercise});

                    totalStepsLabel.setText("Total Steps: " + manager.getTotalSteps());
                    totalCaloriesLabel.setText("Total Calories: " + manager.getTotalCalories());

                    dateField.setText("");
                    stepsField.setText("");
                    caloriesField.setText("");
                    exerciseField.setText("");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Please enter valid data!");
                }
            }
        });
    }
}

