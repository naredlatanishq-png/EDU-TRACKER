import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EduTrackerPro extends JFrame {

    // Login Fields
    JTextField userField;
    JPasswordField passField;

    // Dashboard Fields
    JTextField name, m1, m2, m3;
    DefaultTableModel model;
    JLabel result;

    CardLayout cardLayout;
    JPanel mainPanel;

    public EduTrackerPro() {

        setTitle("EduTrackerPro");
        setSize(900,550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(loginPanel(), "login");
        mainPanel.add(dashboardPanel(), "dashboard");

        add(mainPanel);
    }

    // ================= LOGIN PANEL =================
    private JPanel loginPanel() {

        JPanel panel = new JPanel(new GridLayout(6,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(50,200,50,200));

        userField = new JTextField();
        passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");

        panel.add(new JLabel("Username"));
        panel.add(userField);
        panel.add(new JLabel("Password"));
        panel.add(passField);
        panel.add(loginBtn);

        loginBtn.addActionListener(e -> {
            if(userField.getText().equals("admin") &&
               new String(passField.getPassword()).equals("1234")) {

                cardLayout.show(mainPanel, "dashboard");

            } else {
                JOptionPane.showMessageDialog(this,"Invalid Login");
            }
        });

        return panel;
    }

    // ================= DASHBOARD PANEL =================
    private JPanel dashboardPanel() {

        JPanel main = new JPanel(new BorderLayout(10,10));

        JLabel title = new JLabel("EduTrackerPro Dashboard", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        main.add(title, BorderLayout.NORTH);

        // LEFT PANEL
        JPanel left = new JPanel(new GridLayout(9,1,5,5));

        name = new JTextField();
        m1 = new JTextField();
        m2 = new JTextField();
        m3 = new JTextField();

        left.add(new JLabel("Student Name"));
        left.add(name);
        left.add(new JLabel("Marks 1"));
        left.add(m1);
        left.add(new JLabel("Marks 2"));
        left.add(m2);
        left.add(new JLabel("Marks 3"));
        left.add(m3);

        JButton addBtn = new JButton("Add Student");
        JButton clearBtn = new JButton("Clear");

        left.add(addBtn);
        left.add(clearBtn);

        main.add(left, BorderLayout.WEST);

        // TABLE
        model = new DefaultTableModel(
                new String[]{"Name","Average","Grade","GPA"},0);

        JTable table = new JTable(model);
        main.add(new JScrollPane(table), BorderLayout.CENTER);

        // RIGHT PANEL (RESULT)
        result = new JLabel("No Data", JLabel.CENTER);
        result.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel right = new JPanel(new BorderLayout());
        right.add(result, BorderLayout.CENTER);

        main.add(right, BorderLayout.EAST);

        // BUTTON LOGIC
        addBtn.addActionListener(e -> calculate());
        clearBtn.addActionListener(e -> clearFields());

        return main;
    }

    // ================= LOGIC =================
    private void calculate() {
        try {
            String n = name.getText();
            int a = Integer.parseInt(m1.getText());
            int b = Integer.parseInt(m2.getText());
            int c = Integer.parseInt(m3.getText());

            double avg = (a+b+c)/3.0;

            String grade;
            if(avg >= 90) grade = "A+";
            else if(avg >= 75) grade = "A";
            else if(avg >= 60) grade = "B";
            else if(avg >= 40) grade = "C";
            else grade = "Fail";

            double gpa = avg / 10;

            model.addRow(new Object[]{n, avg, grade, gpa});

            // Advice
            String advice;
            if(avg < 40) advice = "❌ Fail - Study basics daily";
            else if(avg < 60) advice = "⚠️ Improve - Practice more";
            else if(avg < 80) advice = "👍 Good - Keep revising";
            else advice = "🌟 Excellent - Keep it up";

            result.setText("<html><center>"
                    + "<b>" + n + "</b><br>"
                    + "Average: " + avg + "<br>"
                    + "Grade: " + grade + "<br>"
                    + "GPA: " + gpa + "<br><br>"
                    + advice
                    + "</center></html>");

            clearFields();

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,"Invalid Input");
        }
    }

    private void clearFields() {
        name.setText("");
        m1.setText("");
        m2.setText("");
        m3.setText("");
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EduTrackerPro().setVisible(true));
    }
}