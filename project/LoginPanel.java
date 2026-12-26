import javax.swing.*;

public class LoginPanel extends JFrame {
    private JPanel mainPanel;
    private JTextField username;
    private JPasswordField password;
    private JButton loginButton;
    private JButton exitButton;

    public LoginPanel() {
        if (mainPanel == null) {
            mainPanel = new JPanel(new java.awt.GridLayout(7, 1, 5, 5));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            JLabel title = new JLabel("Student Registration", SwingConstants.CENTER);
            title.setFont(title.getFont().deriveFont(java.awt.Font.BOLD, 22f));
            mainPanel.add(title);
            mainPanel.add(new JLabel("Username"));
            username = new JTextField();
            mainPanel.add(username);
            mainPanel.add(new JLabel("Password"));
            password = new JPasswordField();
            mainPanel.add(password);
            loginButton = new JButton("Login");
            exitButton = new JButton("Exit");
            mainPanel.add(loginButton);
            mainPanel.add(exitButton);
        }
        mainPanel.setBackground(QuizStyle.BACKGROUND);
        QuizStyle.button(loginButton, new java.awt.Color(41, 105, 180));
        QuizStyle.button(exitButton, new java.awt.Color(190, 57, 64));
        for (java.awt.Component component : mainPanel.getComponents()) {
            if (component instanceof JLabel) component.setForeground(QuizStyle.NAVY);
        }
        setTitle("Student Registration");
        setSize(400, 300);
        setContentPane(mainPanel);

        loginButton.addActionListener(e -> {
            // admin admin
            String usernameInput = username.getText();
            String passwordInput = new String(password.getPassword());

            if(usernameInput.equals("admin") && passwordInput.equals("admin")) {
                // JOptionPane.showMessageDialog(mainPanel, "Success");
                this.dispose();
                new StudentsPanel();
            } else {
                JOptionPane.showMessageDialog(mainPanel, "Failed");
            }
        });

        exitButton.addActionListener(e -> System.exit(0));



        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
