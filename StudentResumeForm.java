package StudentResumeForm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentResumeForm extends JFrame implements ActionListener {

    JTextField nameField, dobField, emailField, phoneField;
    JTextArea addressArea, summaryArea;

    JRadioButton male, female, other;
    ButtonGroup genderGroup;

    JComboBox<String> educationBox;

    JCheckBox java, python, cpp, html;

    JButton submitButton, clearButton;

    public StudentResumeForm() {

        setTitle("Student Resume Form");
        setSize(600, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Student Resume Form", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(0,100,0));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(153,255,153));
        titlePanel.add(title);

        add(titlePanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(13,2,10,10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        mainPanel.setBackground(new Color(204,255,204));

        // Name
        mainPanel.add(new JLabel("Full Name :"));
        nameField = new JTextField();
        mainPanel.add(nameField);

        // Gender
        mainPanel.add(new JLabel("Gender :"));

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.setBackground(new Color(204,255,204));

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        male.setBackground(new Color(204,255,204));
        female.setBackground(new Color(204,255,204));
        other.setBackground(new Color(204,255,204));

        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);

        genderPanel.add(male);
        genderPanel.add(female);
        genderPanel.add(other);

        mainPanel.add(genderPanel);

        // DOB
        mainPanel.add(new JLabel("Date of Birth (dd/mm/yyyy) :"));
        dobField = new JTextField();
        mainPanel.add(dobField);

        // Email
        mainPanel.add(new JLabel("Email :"));
        emailField = new JTextField();
        mainPanel.add(emailField);

        // Phone
        mainPanel.add(new JLabel("Phone Number :"));
        phoneField = new JTextField();
        mainPanel.add(phoneField);

        // Address
        mainPanel.add(new JLabel("Address :"));
        addressArea = new JTextArea(3,20);
        mainPanel.add(new JScrollPane(addressArea));

        // Education
        mainPanel.add(new JLabel("Education :"));
        String edu[] = {
                "Select",
                "SSC",
                "HSC",
                "Diploma",
                "B.Sc",
                "BCA",
                "B.Tech",
                "M.Sc",
                "MCA"
        };

        educationBox = new JComboBox<>(edu);
        mainPanel.add(educationBox);

        // Skills
        mainPanel.add(new JLabel("Skills :"));

        JPanel skillPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        skillPanel.setBackground(new Color(204,255,204));

        java = new JCheckBox("Java");
        python = new JCheckBox("Python");
        cpp = new JCheckBox("C++");
        html = new JCheckBox("HTML");

        java.setBackground(new Color(204,255,204));
        python.setBackground(new Color(204,255,204));
        cpp.setBackground(new Color(204,255,204));
        html.setBackground(new Color(204,255,204));

        skillPanel.add(java);
        skillPanel.add(python);
        skillPanel.add(cpp);
        skillPanel.add(html);

        mainPanel.add(skillPanel);

        // Career Summary
        mainPanel.add(new JLabel("Career Summary :"));
        summaryArea = new JTextArea(4,20);
        mainPanel.add(new JScrollPane(summaryArea));

        // Buttons
        submitButton = new JButton("Submit");
        clearButton = new JButton("Clear");

        submitButton.addActionListener(this);
        clearButton.addActionListener(this);

        mainPanel.add(submitButton);
        mainPanel.add(clearButton);

        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==submitButton){

            String gender="";

            if(male.isSelected())
                gender="Male";
            else if(female.isSelected())
                gender="Female";
            else if(other.isSelected())
                gender="Other";

            String skills="";

            if(java.isSelected())
                skills+="Java ";

            if(python.isSelected())
                skills+="Python ";

            if(cpp.isSelected())
                skills+="C++ ";

            if(html.isSelected())
                skills+="HTML ";

            JOptionPane.showMessageDialog(this,

                    "Resume Submitted Successfully!\n\n"

                    +"Name : "+nameField.getText()

                    +"\nGender : "+gender

                    +"\nDOB : "+dobField.getText()

                    +"\nEmail : "+emailField.getText()

                    +"\nPhone : "+phoneField.getText()

                    +"\nAddress : "+addressArea.getText()

                    +"\nEducation : "+educationBox.getSelectedItem()

                    +"\nSkills : "+skills

                    +"\nSummary : "+summaryArea.getText()

            );

        }

        if(e.getSource()==clearButton){

            nameField.setText("");
            dobField.setText("");
            emailField.setText("");
            phoneField.setText("");
            addressArea.setText("");
            summaryArea.setText("");

            genderGroup.clearSelection();

            educationBox.setSelectedIndex(0);

            java.setSelected(false);
            python.setSelected(false);
            cpp.setSelected(false);
            html.setSelected(false);

        }

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new StudentResumeForm());

    }

}