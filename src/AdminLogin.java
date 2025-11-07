import javax.swing.*;
import java.awt.*;
import java.sql.*;


public class AdminLogin extends JPanel {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnRegister;
    private JLabel lblMessage;

    public AdminLogin() {
        setLayout(null);
        setBackground(new Color(255, 255, 255, 230)); 
        setBounds(550, 100, 300, 300); 

        JLabel lblTitle = new JLabel("Admin Login");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setBounds(90, 10, 200, 30);
        add(lblTitle);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(30, 70, 100, 25);
        add(lblUser);

        txtUsername = new JTextField();
        txtUsername.setBounds(130, 70, 140, 25);
        add(txtUsername);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(30, 110, 100, 25);
        add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(130, 110, 140, 25);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(40, 170, 100, 30);
        add(btnLogin);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(160, 170, 100, 30);
        add(btnRegister);

        lblMessage = new JLabel("", SwingConstants.CENTER);
        lblMessage.setForeground(Color.RED);
        lblMessage.setBounds(50, 220, 200, 25);
        add(lblMessage);

        btnLogin.addActionListener(e -> loginAction());

        btnRegister.addActionListener(e -> new AdminRegister().setVisible(true));
    }

    private void loginAction() {   //method
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            lblMessage.setForeground(Color.RED);
            lblMessage.setText("Please enter username & password");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM admin WHERE username=? AND password=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, user);
            pst.setString(2, pass);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                lblMessage.setForeground(Color.GREEN);
                lblMessage.setText("Login Successful!");

            SwingUtilities.getWindowAncestor(this).dispose(); // close login frame 
            BillingWindow billing = new BillingWindow();
            billing.setVisible(true);
            } else {
                lblMessage.setForeground(Color.RED);
                lblMessage.setText("Invalid Username or Password!");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            lblMessage.setText("Database Error!");
        }
    }
}
