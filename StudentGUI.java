import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

// Student Class
class Student implements Serializable {
    int roll;
    String name, grade;

    Student(int roll, String name, String grade) {
        this.roll = roll;
        this.name = name;
        this.grade = grade;
    }
}

// Main GUI Class
public class StudentGUI extends JFrame {

    JTextField rollField, nameField, gradeField;
    DefaultTableModel model;
    JTable table;

    ArrayList<Student> students = new ArrayList<>();

    // File for storage
    final String FILE_NAME = "students.dat";

    public StudentGUI() {
        setTitle("Student Management System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel (Form)
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("Roll No:"));
        rollField = new JTextField();
        panel.add(rollField);

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        panel.add(gradeField);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");

        panel.add(addBtn);
        panel.add(updateBtn);

        add(panel, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel(new String[]{"Roll", "Name", "Grade"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom Panel (Buttons)
        JPanel bottom = new JPanel();

        JButton deleteBtn = new JButton("Delete");
        JButton searchBtn = new JButton("Search");
        JButton loadBtn = new JButton("Load");
        JButton saveBtn = new JButton("Save");

        bottom.add(deleteBtn);
        bottom.add(searchBtn);
        bottom.add(loadBtn);
        bottom.add(saveBtn);

        add(bottom, BorderLayout.SOUTH);

        // Load existing data
        loadFromFile();

        // ADD
        addBtn.addActionListener(e -> addStudent());

        // UPDATE
        updateBtn.addActionListener(e -> updateStudent());

        // DELETE
        deleteBtn.addActionListener(e -> deleteStudent());

        // SEARCH
        searchBtn.addActionListener(e -> searchStudent());

        // SAVE
        saveBtn.addActionListener(e -> saveToFile());

        // LOAD
        loadBtn.addActionListener(e -> loadFromFile());

        // Table Click Fill Fields
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                rollField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                gradeField.setText(model.getValueAt(row, 2).toString());
            }
        });
    }

    // VALIDATION
    boolean validateInput() {
        if (rollField.getText().isEmpty() ||
            nameField.getText().isEmpty() ||
            gradeField.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "All fields are required!");
            return false;
        }
        return true;
    }

    // ADD
    void addStudent() {
        try {
            if (!validateInput()) return;

            int roll = Integer.parseInt(rollField.getText());
            String name = nameField.getText();
            String grade = gradeField.getText();

            students.add(new Student(roll, name, grade));
            model.addRow(new Object[]{roll, name, grade});

            clearFields();
            JOptionPane.showMessageDialog(this, "Student Added!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Roll Number!");
        }
    }

    // UPDATE
    void updateStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first!");
            return;
        }

        try {
            int roll = Integer.parseInt(rollField.getText());
            String name = nameField.getText();
            String grade = gradeField.getText();

            model.setValueAt(roll, row, 0);
            model.setValueAt(name, row, 1);
            model.setValueAt(grade, row, 2);

            students.set(row, new Student(roll, name, grade));

            JOptionPane.showMessageDialog(this, "Updated!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating!");
        }
    }

    // DELETE
    void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row!");
            return;
        }

        students.remove(row);
        model.removeRow(row);

        JOptionPane.showMessageDialog(this, "Deleted!");
    }

    // SEARCH
    void searchStudent() {
        String input = JOptionPane.showInputDialog("Enter Roll No:");
        try {
            int roll = Integer.parseInt(input);

            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).roll == roll) {
                    table.setRowSelectionInterval(i, i);
                    JOptionPane.showMessageDialog(this, "Student Found!");
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Not Found!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    // SAVE FILE
    void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
            JOptionPane.showMessageDialog(this, "Data Saved!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Saving!");
        }
    }

    // LOAD FILE
    void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (ArrayList<Student>) ois.readObject();

            model.setRowCount(0);
            for (Student s : students) {
                model.addRow(new Object[]{s.roll, s.name, s.grade});
            }

        } catch (Exception e) {
            // ignore if file not found
        }
    }

    // CLEAR
    void clearFields() {
        rollField.setText("");
        nameField.setText("");
        gradeField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGUI().setVisible(true));
    }
}