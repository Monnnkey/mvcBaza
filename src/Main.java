import javax.swing.*;

public class Main {
    static void main() {
        SwingUtilities.invokeLater(() -> {
            new MainController(new MainView(), new UserModel());
        });
    }
}
