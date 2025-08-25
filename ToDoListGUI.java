import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ToDoListGUI extends JFrame {
    private DefaultListModel<String> taskListModel; // stores tasks for display
    private JList<String> taskList; // UI list component
    private JTextField taskField; // input field

    // Constructor (builds the UI)
    public ToDoListGUI() {
        setTitle("To-Do List App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Task list
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        JScrollPane scrollPane = new JScrollPane(taskList);
        add(scrollPane, BorderLayout.CENTER);

        // Input field + Add button
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout());
        taskField = new JTextField();
        JButton addButton = new JButton("Add Task");
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);
        add(inputPanel, BorderLayout.NORTH);

        // Delete + Complete buttons
        JPanel buttonPanel = new JPanel();
        JButton deleteButton = new JButton("Delete Task");
        JButton completeButton = new JButton("Mark Complete");
        buttonPanel.add(deleteButton);
        buttonPanel.add(completeButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Action: Add Task
        addButton.addActionListener(e -> {
            String task = taskField.getText().trim();
            if (!task.isEmpty()) {
                taskListModel.addElement("[ ] " + task);
                taskField.setText("");
            }
        });

        // Action: Delete Task
        deleteButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                taskListModel.remove(index);
            }
        });

        // Action: Mark Complete
        completeButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                String task = taskListModel.get(index);
                if (!task.startsWith("[✔]")) {
                    taskListModel.set(index, task.replace("[ ]", "[✔]"));
                }
            }
        });
    }

    // Main Method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ToDoListGUI().setVisible(true);
        });
    }
}
