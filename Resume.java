package resume;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Resume extends JFrame {
    // ... rest of your code

    // Declare all form components
    private JTextField nameField, emailField, phoneField;
    private JTextArea addressArea;
    private JRadioButton maleRadio, femaleRadio;
    private ButtonGroup genderGroup;
    private JComboBox<String> degreeCombo;
    private JCheckBox javaCheck, pythonCheck, cppCheck;
    private JButton submitButton, clearButton;

    public Resume() {
        // Set up the main frame
        setTitle("Student Resume Registration");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setLayout(new BorderLayout(10, 10));

        // --- Header Panel ---
        JLabel headerLabel = new JLabel("Student Resume Application", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        // --- Form Panel (GridLayout for aligned label-input pairs) ---
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // 1. Full Name (JTextField)
        formPanel.add(new JLabel("Full Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        // 2. Email Address (JTextField)
        formPanel.add(new JLabel("Email Address:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        // 3. Phone Number (JTextField)
        formPanel.add(new JLabel("Phone Number:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        // 4. Gender (JRadioButton & ButtonGroup)
        formPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        formPanel.add(genderPanel);

        // 5. Degree/Course (JComboBox)
        formPanel.add(new JLabel("Highest Degree:"));
        String[] degrees = {"B.Sc. Computer Science", "B.Tech", "BCA", "MCA", "M.Tech"};
        degreeCombo = new JComboBox<>(degrees);
        formPanel.add(degreeCombo);

        // 6. Skills (JCheckBox)
        formPanel.add(new JLabel("Programming Skills:"));
        JPanel skillsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        javaCheck = new JCheckBox("Java");
        pythonCheck = new JCheckBox("Python");
        cppCheck = new JCheckBox("C++");
        skillsPanel.add(javaCheck);
        skillsPanel.add(pythonCheck);
        skillsPanel.add(cppCheck);
        formPanel.add(skillsPanel);

        // 7. Address (JTextArea with JScrollPane)
        formPanel.add(new JLabel("Permanent Address:"));
        addressArea = new JTextArea(3, 20);
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(addressArea);
        formPanel.add(scrollPane);

        // --- Button Panel ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 15));
        submitButton = new JButton("Submit Resume");
        clearButton = new JButton("Clear Form");
        
        // Style buttons
        submitButton.setBackground(new Color(34, 139, 34));
        submitButton.setForeground(Color.WHITE);
        clearButton.setBackground(new Color(220, 20, 60));
        clearButton.setForeground(Color.WHITE);
        
        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);

        // --- Add Panels to Frame ---
        add(headerLabel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- Action Listeners ---
        
        // Submit Button Event
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // In a real application, you would extract this data and save it to a database
                if (nameField.getText().trim().isEmpty() || emailField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(Resume.this, 
                            "Please fill in all mandatory fields!", 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(Resume.this, 
                            "Resume Submitted Successfully for " + nameField.getText() + "!", 
                            "Success", 
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        // Clear Button Event
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                emailField.setText("");
                phoneField.setText("");
                genderGroup.clearSelection();
                degreeCombo.setSelectedIndex(0);
                javaCheck.setSelected(false);
                pythonCheck.setSelected(false);
                cppCheck.setSelected(false);
                addressArea.setText("");
            }
        });
    }

    // Main method to run the application
    public static void main(String[] args) {
        // Ensure GUI creation is done on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Resume().setVisible(true);
            }
        });
    }
}