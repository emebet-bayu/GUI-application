import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;

public class GUIapp extends JFrame {
    private JTextField nameField;
    private JTextField idField;
    private JComboBox<String> yearCombo;
    private JRadioButton maleButton;
    private JRadioButton femaleButton;
    private JCheckBox consentBox;
    private JTextArea outputArea;

    public GUIapp() {
        setTitle("Student Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel();
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Student Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(18);
        formPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Student ID:"), gbc);

        gbc.gridx = 1;
        idField = new JTextField(18);
        formPanel.add(idField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Academic Year:"), gbc);

        gbc.gridx = 1;
        yearCombo = new JComboBox<>(new String[]{"Freshman", "Sophomore", "Junior", "Senior"});
        formPanel.add(yearCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Gender:"), gbc);

        gbc.gridx = 1;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderPanel.add(maleButton);
        genderPanel.add(Box.createHorizontalStrut(10));
        genderPanel.add(femaleButton);
        formPanel.add(genderPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        consentBox = new JCheckBox("I agree to the registration terms.");
        formPanel.add(consentBox, gbc);

        gbc.gridy = 5;
        JButton registerButton = new JButton("Register");
        registerButton.addActionListener(new RegisterListener());
        formPanel.add(registerButton, gbc);

        add(formPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        outputArea.setBorder(BorderFactory.createTitledBorder("Registration Summary"));
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
    }

    private class RegisterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText().trim();
            String id = idField.getText().trim();
            String year = (String) yearCombo.getSelectedItem();
            String gender = maleButton.isSelected() ? "Male" : femaleButton.isSelected() ? "Female" : "Not selected";

            if (name.isEmpty() || id.isEmpty()) {
                JOptionPane.showMessageDialog(GUIapp.this,
                        "Please enter both student name and ID.",
                        "Missing Information",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!consentBox.isSelected()) {
                JOptionPane.showMessageDialog(GUIapp.this,
                        "You must agree to the registration terms.",
                        "Consent Required",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String result = String.format(
                    "Student registered successfully!\n\nName: %s\nID: %s\nYear: %s\nGender: %s\n",
                    name, id, year, gender);
            outputArea.setText(result);
        }
    }

    public static void main(String[] args) {
        if (isHeadlessEnvironment()) {
            runConsoleMode();
            return;
        }

        SwingUtilities.invokeLater(() -> {
            try {
                GUIapp app = new GUIapp();
                app.setVisible(true);
            } catch (HeadlessException ex) {
                runConsoleMode();
            }
        });
    }

    private static boolean isHeadlessEnvironment() {
        if (GraphicsEnvironment.isHeadless()) {
            return true;
        }
        String display = System.getenv("DISPLAY");
        String wayland = System.getenv("WAYLAND_DISPLAY");
        return (display == null || display.isEmpty()) && (wayland == null || wayland.isEmpty());
    }

    private static void runConsoleMode() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("No display found. Running student registration in console mode.");

        System.out.print("Student Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Student name is required.");
            return;
        }

        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Error: Student ID is required.");
            return;
        }

        System.out.print("Academic Year (Freshman/Sophomore/Junior/Senior): ");
        String year = scanner.nextLine().trim();
        if (year.isEmpty()) {
            year = "Freshman";
        }

        System.out.print("Gender (Male/Female): ");
        String gender = scanner.nextLine().trim();
        if (gender.isEmpty()) {
            gender = "Not selected";
        }

        System.out.print("Agree to the registration terms? (yes/no): ");
        String consent = scanner.nextLine().trim();
        if (!consent.equalsIgnoreCase("yes")) {
            System.out.println("Registration canceled: consent is required.");
            return;
        }

        System.out.println("\nStudent registered successfully!");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Year: " + year);
        System.out.println("Gender: " + gender);
    }
}
