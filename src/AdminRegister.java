import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AdminRegister extends javax.swing.JFrame {

    private JTextField txtUsername, txtEmail;
    private JPasswordField txtPassword, txtConfirmPassword;
    private JLabel lblMessage;

    public AdminRegister() {
        initComponents();
        setTitle("Admin Registration");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setupForm();     // cutom method for design form    
    }

    private void setupForm() {
        getContentPane().setLayout(null);
        getContentPane().setBackground(Color.WHITE );

        JLabel lblTitle = new JLabel("Register New Admin");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBounds(100, 20, 250, 30);
        getContentPane().add(lblTitle);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(40, 70, 100, 25);
        getContentPane().add(lblUser);

        txtUsername = new JTextField();
        txtUsername.setBounds(160, 70, 180, 25);
        getContentPane().add(txtUsername);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(40, 110, 100, 25);
        getContentPane().add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(160, 110, 180, 25);
        getContentPane().add(txtEmail);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(40, 150, 100, 25);
        getContentPane().add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 150, 180, 25);
        getContentPane().add(txtPassword);

        JLabel lblConfirm = new JLabel("Confirm Password:");
        lblConfirm.setBounds(40, 190, 130, 25);
        getContentPane().add(lblConfirm);

        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setBounds(160, 190, 180, 25);
        getContentPane().add(txtConfirmPassword);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(80, 240, 100, 30);
        getContentPane().add(btnRegister);

        JButton btnCancel = new JButton("Cancel");
        btnCancel.setBounds(220, 240, 100, 30);
        getContentPane().add(btnCancel);

        lblMessage = new JLabel("", SwingConstants.CENTER);
        lblMessage.setBounds(50, 280, 300, 25);
        lblMessage.setForeground(Color.RED);
        getContentPane().add(lblMessage);

        btnRegister.addActionListener(e -> registerAction());
        btnCancel.addActionListener(e -> dispose());
    }

    private void registerAction() {
        String user = txtUsername.getText();
        String email = txtEmail.getText();
        String pass = new String(txtPassword.getPassword());
        String confirm = new String(txtConfirmPassword.getPassword());

        if (user.isEmpty() || email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            lblMessage.setText("All fields are required!");
            return;
        }

        if (!pass.equals(confirm)) {
            lblMessage.setText("Passwords do not match!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO admin(username, email, password) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, user);
            pst.setString(2, email);
            pst.setString(3, pass);

            pst.executeUpdate();
            lblMessage.setForeground(Color.GREEN);
            lblMessage.setText("Registration successful!");

            new Timer(1000, e -> dispose()).start();   //javax swing timer

        } catch (Exception ex) {
            ex.printStackTrace();
            lblMessage.setText("Database Error!");
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new AdminRegister().setVisible(true));
    }
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
