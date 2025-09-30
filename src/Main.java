import javax.swing.*;
import java.awt.*;

public class Main {
public static void main(String[] args) {
SwingUtilities.invokeLater(() -> new TodoApp().show());
}
}

class TodoApp {
private final JFrame frame;
private final DefaultListModel<String> listModel;
private final JList<String> taskList;
private final JTextField inputField;
private final JButton addButton;
private final JButton deleteButton;

TodoApp() {
frame = new JFrame("To-Do List");
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(400, 500);
frame.setLocationRelativeTo(null);

listModel = new DefaultListModel<>();
taskList = new JList<>(listModel);
taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
taskList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
JScrollPane scrollPane = new JScrollPane(taskList);

inputField = new JTextField();
inputField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
addButton = new JButton("Add");
deleteButton = new JButton("Delete");

addButton.addActionListener(e -> addTask());
deleteButton.addActionListener(e -> deleteSelectedTask());
inputField.addActionListener(e -> addTask());

JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
inputPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
inputPanel.add(inputField, BorderLayout.CENTER);
JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
buttons.add(addButton);
buttons.add(deleteButton);
inputPanel.add(buttons, BorderLayout.EAST);

frame.setLayout(new BorderLayout());
frame.add(scrollPane, BorderLayout.CENTER);
frame.add(inputPanel, BorderLayout.SOUTH);
}

public void show() {
frame.setVisible(true);
}

private void addTask() {
String text = inputField.getText().trim();
if (text.isEmpty()) {
Toolkit.getDefaultToolkit().beep();
return;
}
listModel.addElement(text);
inputField.setText("");
inputField.requestFocusInWindow();
}

private void deleteSelectedTask() {
int index = taskList.getSelectedIndex();
if (index >= 0) {
listModel.remove(index);
} else if (!listModel.isEmpty()) {
listModel.remove(listModel.size() - 1);
}
}
}
