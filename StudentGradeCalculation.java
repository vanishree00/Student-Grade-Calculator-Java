
import javax.swing.*;
import java.awt.*;

public class StudentGradeCalculation extends JFrame {

    JTextField txtName, txtRegNo;
    JTextField[] marks = new JTextField[5];

    JLabel lblTotal, lblAverage, lblPercentage;
    JLabel lblGrade, lblResult;

    String[] subjects = {
        "Mathematics",
        "Java Programming",
        "Data Structures",
        "Software Development",
        "Computer Networks"
    };

    Color purple = new Color(102, 51, 153);
    Color lavender = new Color(245, 240, 255);

    public StudentGradeCalculation() {

        setTitle("Student Grade Calculator");
        setSize(900, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel();
        main.setBackground(lavender);
        main.setLayout(null);

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(purple);
        header.setBounds(0, 0, 900, 110);
        header.setLayout(new GridLayout(2, 1));

        JLabel title = new JLabel(
            "STUDENT GRADE CALCULATOR",
            JLabel.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Calculate Your Academic Performance",
            JLabel.CENTER
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(Color.WHITE);

        header.add(title);
        header.add(subtitle);
        main.add(header);

        // STUDENT INFORMATION
        JLabel studentTitle = new JLabel("STUDENT INFORMATION");
        studentTitle.setFont(new Font("Arial", Font.BOLD, 17));
        studentTitle.setForeground(purple);
        studentTitle.setBounds(50, 125, 300, 30);
        main.add(studentTitle);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(50, 165, 150, 30);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        main.add(nameLabel);

        txtName = new JTextField();
        txtName.setBounds(220, 165, 250, 32);
        main.add(txtName);

        JLabel regLabel = new JLabel("Registration Number:");
        regLabel.setBounds(50, 210, 170, 30);
        regLabel.setFont(new Font("Arial", Font.BOLD, 14));
        main.add(regLabel);

        txtRegNo = new JTextField();
        txtRegNo.setBounds(220, 210, 250, 32);
        main.add(txtRegNo);

        // FIXED SUBJECTS
        JLabel subjectTitle = new JLabel("SUBJECT MARKS");
        subjectTitle.setFont(new Font("Arial", Font.BOLD, 18));
        subjectTitle.setForeground(new Color(0, 130, 130));
        subjectTitle.setBounds(50, 265, 350, 30);
        main.add(subjectTitle);

        for (int i = 0; i < 5; i++) {

            JLabel subjectLabel = new JLabel(subjects[i]);
            subjectLabel.setFont(new Font("Arial", Font.PLAIN, 15));
            subjectLabel.setBounds(50, 310 + i * 43, 250, 30);
            main.add(subjectLabel);

            marks[i] = new JTextField();
            marks[i].setBounds(300, 310 + i * 43, 170, 30);
            marks[i].setToolTipText("Enter marks out of 100");
            main.add(marks[i]);
        }

        // RESULT PANEL
        JPanel resultPanel = new JPanel();
        resultPanel.setBackground(Color.WHITE);
        resultPanel.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(purple, 2),
                "ACADEMIC PERFORMANCE"
            )
        );

        resultPanel.setBounds(510, 145, 330, 320);
        resultPanel.setLayout(new GridLayout(5, 1, 5, 5));

        lblTotal = createResultLabel("TOTAL: --");
        lblAverage = createResultLabel("AVERAGE: --");
        lblPercentage = createResultLabel("PERCENTAGE: --");
        lblGrade = createResultLabel("GRADE: --");
        lblResult = createResultLabel("RESULT: --");

        resultPanel.add(lblTotal);
        resultPanel.add(lblAverage);
        resultPanel.add(lblPercentage);
        resultPanel.add(lblGrade);
        resultPanel.add(lblResult);

        main.add(resultPanel);

        // FIXED SUBJECT BUTTON
        JButton btnCalculate = new JButton("CALCULATE");
        btnCalculate.setBounds(35, 550, 195, 45);
        styleButton(btnCalculate, purple);
        main.add(btnCalculate);

        // CUSTOM SUBJECT BUTTON
        JButton btnCustom = new JButton("CUSTOM SUBJECTS");
        btnCustom.setBounds(245, 550, 195, 45);
        styleButton(btnCustom, new Color(0, 130, 130));
        main.add(btnCustom);

        // RESET BUTTON
        JButton btnReset = new JButton("RESET");
        btnReset.setBounds(455, 550, 150, 45);
        styleButton(btnReset, new Color(230, 145, 0));
        main.add(btnReset);

        // EXIT BUTTON
        JButton btnExit = new JButton("EXIT");
        btnExit.setBounds(620, 550, 150, 45);
        styleButton(btnExit, Color.RED);
        main.add(btnExit);

        // FOOTER
        JLabel footer = new JLabel(
            "Student Grade Calculator | Java Swing Application",
            JLabel.CENTER
        );
        footer.setFont(new Font("Arial", Font.ITALIC, 12));
        footer.setBounds(100, 630, 650, 30);
        main.add(footer);

        // BUTTON EVENTS
        btnCalculate.addActionListener(e -> calculateFixed());

        btnCustom.addActionListener(e -> calculateCustom());

        btnReset.addActionListener(e -> resetFields());

        btnExit.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        add(main);
        setVisible(true);
    }

    // LABEL DESIGN
    private JLabel createResultLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(purple);

        return label;
    }

    // BUTTON DESIGN
    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
    }

    // STUDENT DETAILS VALIDATION
    private boolean validateStudent() {

        if (txtName.getText().trim().isEmpty()
                || txtRegNo.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter student name and registration number!"
            );

            return false;
        }

        return true;
    }

    // FIXED SUBJECT CALCULATION
    private void calculateFixed() {

        if (!validateStudent()) {
            return;
        }

        int[] subjectMarks = new int[5];

        try {

            for (int i = 0; i < 5; i++) {

                if (marks[i].getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Please enter " + subjects[i] + " marks!"
                    );
                    return;
                }

                subjectMarks[i] =
                    Integer.parseInt(marks[i].getText().trim());

                if (subjectMarks[i] < 0 ||
                        subjectMarks[i] > 100) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Marks must be between 0 and 100!"
                    );
                    return;
                }
            }

            showResult(subjects, subjectMarks);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid numeric marks!"
            );
        }
    }

    // CUSTOM SUBJECT CALCULATION
    private void calculateCustom() {

        if (!validateStudent()) {
            return;
        }

        // ASK SUBJECT COUNT
        String countInput = JOptionPane.showInputDialog(
            this,
            "How many subjects do you want to enter?",
            "Custom Subjects",
            JOptionPane.QUESTION_MESSAGE
        );

        if (countInput == null) {
            return;
        }

        int count;

        try {
            count = Integer.parseInt(countInput.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Please enter a valid number!"
            );
            return;
        }

        if (count < 1 || count > 20) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter between 1 and 20 subjects!"
            );
            return;
        }

        String[] customSubjects = new String[count];
        int[] customMarks = new int[count];

        // ASK SUBJECT NAMES AND MARKS
        for (int i = 0; i < count; i++) {

            String subjectName;

            while (true) {

                subjectName = JOptionPane.showInputDialog(
                    this,
                    "Enter name of Subject " + (i + 1) + ":",
                    "Custom Subject Entry",
                    JOptionPane.QUESTION_MESSAGE
                );

                if (subjectName == null) {
                    return;
                }

                subjectName = subjectName.trim();

                if (!subjectName.isEmpty()) {
                    break;
                }

                JOptionPane.showMessageDialog(
                    this, "Subject name cannot be empty!"
                );
            }

            customSubjects[i] = subjectName;

            while (true) {

                String markInput = JOptionPane.showInputDialog(
                    this,
                    "Enter marks for " + subjectName
                    + " (out of 100):",
                    "Enter Marks",
                    JOptionPane.QUESTION_MESSAGE
                );

                if (markInput == null) {
                    return;
                }

                try {

                    int mark = Integer.parseInt(markInput.trim());

                    if (mark >= 0 && mark <= 100) {
                        customMarks[i] = mark;
                        break;
                    }

                    JOptionPane.showMessageDialog(
                        this,
                        "Marks must be between 0 and 100!"
                    );

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid numeric marks!"
                    );
                }
            }
        }

        showResult(customSubjects, customMarks);
    }

    // COMMON CALCULATION METHOD
    private void showResult(String[] subjectNames, int[] subjectMarks) {

        int total = 0;
        boolean pass = true;

        for (int mark : subjectMarks) {

            total += mark;

            if (mark < 40) {
                pass = false;
            }
        }

        int count = subjectMarks.length;

        double average = (double) total / count;

        double percentage =
            (double) total / (count * 100) * 100;

        String grade;

        if (average >= 90)
            grade = "A+";
        else if (average >= 80)
            grade = "A";
        else if (average >= 70)
            grade = "B";
        else if (average >= 60)
            grade = "C";
        else if (average >= 50)
            grade = "D";
        else if (average >= 40)
            grade = "E";
        else
            grade = "F";

        String result = pass ? "PASS" : "FAIL";

        // UPDATE RESULT DASHBOARD
        lblTotal.setText(
            "TOTAL: " + total + " / " + (count * 100)
        );

        lblAverage.setText(
            String.format("AVERAGE: %.2f", average)
        );

        lblPercentage.setText(
            String.format("PERCENTAGE: %.2f%%", percentage)
        );

        lblGrade.setText("GRADE: " + grade);

        lblResult.setText("RESULT: " + result);

        lblResult.setForeground(
            pass ? new Color(0, 150, 0) : Color.RED
        );

        // RESULT REPORT
        StringBuilder report = new StringBuilder();

        report.append("STUDENT GRADE REPORT\n\n");
        report.append("Name: ")
              .append(txtName.getText().trim()).append("\n");

        report.append("Registration No: ")
              .append(txtRegNo.getText().trim()).append("\n\n");

        report.append("SUBJECT MARKS\n");

        for (int i = 0; i < count; i++) {

            report.append(subjectNames[i])
                  .append(": ")
                  .append(subjectMarks[i])
                  .append("/100\n");
        }

        report.append("\nTotal: ")
              .append(total).append("/")
              .append(count * 100);

        report.append(String.format(
            "\nAverage: %.2f", average
        ));

        report.append(String.format(
            "\nPercentage: %.2f%%", percentage
        ));

        report.append("\nGrade: ").append(grade);
        report.append("\nResult: ").append(result);

        JOptionPane.showMessageDialog(
            this,
            report.toString(),
            "Student Result Report",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // RESET METHOD
    private void resetFields() {

        txtName.setText("");
        txtRegNo.setText("");

        for (JTextField field : marks) {
            field.setText("");
        }

        lblTotal.setText("TOTAL: --");
        lblAverage.setText("AVERAGE: --");
        lblPercentage.setText("PERCENTAGE: --");
        lblGrade.setText("GRADE: --");
        lblResult.setText("RESULT: --");

        lblResult.setForeground(purple);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new StudentGradeCalculation();
        });
    }
}
