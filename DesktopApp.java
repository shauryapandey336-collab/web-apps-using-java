import javax.swing.*;
import java.awt.event.*;

public class DesktopApp {

    public static void main(String[] args) {
        new LoginFrame();
    }
}

/* ---------------- LOGIN FRAME ---------------- */
class LoginFrame extends JFrame {

    JTextField tfUser;
    JPasswordField pfPass;

    LoginFrame() {
        setTitle("Login - Desktop App");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("Login Here");
        lblTitle.setBounds(150, 30, 100, 30);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(50, 80, 100, 30);

        tfUser = new JTextField();
        tfUser.setBounds(150, 80, 180, 30);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 130, 100, 30);

        pfPass = new JPasswordField();
        pfPass.setBounds(150, 130, 180, 30);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 190, 100, 35);

        JLabel msg = new JLabel("");
        msg.setBounds(100, 240, 250, 30);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = tfUser.getText();
                String pass = new String(pfPass.getPassword());

                if (user.equals("admin") && pass.equals("1234")) {
                    new DashboardFrame(user);
                    dispose(); // close login
                } else {
                    msg.setText("Invalid username or password ❌");
                }
            }
        });

        add(lblTitle);
        add(lblUser);
        add(tfUser);
        add(lblPass);
        add(pfPass);
        add(btnLogin);
        add(msg);

        setVisible(true);
    }
}

/* ---------------- DASHBOARD FRAME ---------------- */
class DashboardFrame extends JFrame {

    DashboardFrame(String username) {
        setTitle("Dashboard");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel welcome = new JLabel("Welcome, " + username + " 🎉");
        welcome.setBounds(140, 50, 250, 30);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(160, 150, 120, 40);

        btnLogout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new LoginFrame();
                dispose();
            }
        });

        add(welcome);
        add(btnLogout);

        setVisible(true);
    }
}
