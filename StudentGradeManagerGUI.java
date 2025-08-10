import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeManagerGUI extends JFrame {

    // Inner class for storing student data
    static class Student {
        String name;
        double grade;

        Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }
    }

    private ArrayList<Student> students;
    private JTextField nameField;
    private JTextField gradeField;
    private JTextArea studentList;

    public StudentGradeManagerGUI() {
        students = new ArrayList<>();

        setTitle("Student Grade Manager");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        inputPanel.add(addButton);

        JButton reportButton = new JButton("Show Report");
        inputPanel.add(reportButton);

        add(inputPanel, BorderLayout.NORTH);

        // Student List Area
        studentList = new JTextArea();
        studentList.setEditable(false);
        add(new JScrollPane(studentList), BorderLayout.CENTER);

        // Add Button Action
        addButton.addActionListener(_ -> addStudent());

        // Report Button Action
        reportButton.addActionListener(_ -> showReport());
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both name and grade.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);
            students.add(new Student(name, grade));
            studentList.append("Name: " + name + " | Grade: " + grade + "\n");
            nameField.setText("");
            gradeField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Grade must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showReport() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students added yet.", "Report", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double sum = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        String highestStudent = "";
        String lowestStudent = "";

        for (Student s : students) {
            sum += s.grade;
            if (s.grade > highest) {
                highest = s.grade;
                highestStudent = s.name;
            }
            if (s.grade < lowest) {
                lowest = s.grade;
                lowestStudent = s.name;
            }
        }

        double average = sum / students.size();

        StringBuilder report = new StringBuilder("===== Summary Report =====\n");
        for (Student s : students) {
            report.append("Name: ").append(s.name).append(" | Grade: ").append(s.grade).append("\n");
        }
        report.append("\nAverage Grade: ").append(String.format("%.2f", average));
        report.append("\nHighest Grade: ").append(String.format("%.2f", highest)).append(" (by ").append(highestStudent).append(")");
        report.append("\nLowest Grade: ").append(String.format("%.2f", lowest)).append(" (by ").append(lowestStudent).append(")");

        JOptionPane.showMessageDialog(this, report.toString(), "Summary Report", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGradeManagerGUI().setVisible(true);
        });
    }
}


