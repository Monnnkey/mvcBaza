

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainController {
    private MainView view;
    private UserModel model;

    public MainController(MainView view,UserModel model) {
        this.model = model;
        this.view = view;

        this.view.addLoginListener(e->handleLoginAttempt());
    }

    public void handleLoginAttempt() {
        String login = view.getLoginField().getText();
        String password = view.getPasswordField().getText();

        view.getBtn().setEnabled(false);
        view.getVerification().setText("trwa weryfikacja");

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() {
                return model.walidujLogowanie(login, password);
            }

            @Override
            protected void done() {
                try {
                    boolean success = get();
                    view.getBtn().setEnabled(true);
                    view.getLoginField().setText("");
                    view.getPasswordField().setText("");

                    if (success) {
                        view.getVerification().setText("logowanie pomyślne");
                    } else {
                        view.getVerification().setText("błędny login lub hasło");
                    }
                } catch (Exception e) {
                    view.getVerification().setText("błąd podczas logowania");
                    view.getBtn().setEnabled(true);
                }
            }
        }.execute();
    }
}
