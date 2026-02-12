import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainView extends JFrame {
    private JButton btn;
    private JTextField loginField;
    private JLabel verification;
    private JPasswordField passwordField;
    public MainView(){
        JLabel login = new JLabel("Login:");
        JLabel password = new JLabel("Password");
        passwordField = new JPasswordField();
        verification = new JLabel();
        loginField = new JTextField();
        btn = new JButton("Zaloguj");

        setLayout(new GridLayout(6,1));
        add(login);
        add(loginField);
        add(password);
        add(passwordField);
        add(verification);
        add(btn);

        setVisible(true);
        setSize(600,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public void addLoginListener(ActionListener listener){
        btn.addActionListener(listener);
    }

    public JButton getBtn() {
        return btn;
    }

    public JLabel getVerification() {
        return verification;
    }

    public JTextField getLoginField() {
        return loginField;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }
}
