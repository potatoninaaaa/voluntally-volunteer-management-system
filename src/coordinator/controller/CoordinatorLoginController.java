package coordinator.controller;

import coordinator.interfaces.CoordinatorLoginInterface;
import coordinator.view.CoordinatorLoginView;
import coordinator.model.CoordinatorModel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CoordinatorLoginController implements CoordinatorLoginInterface {
    private CoordinatorLoginView view;
    private CoordinatorModel model;

    public CoordinatorLoginController(CoordinatorLoginView view, CoordinatorModel model) {
        this.view = view;
        this.model = model;
        this.view.addLoginListener(new LoginListener());
    }

    @Override
    public boolean authenticate(String coordinatorId, String password) {
        // TODO: Implement actual authentication logic with database
        return coordinatorId.equals(model.getCoordinatorId()) && 
               password.equals(model.getPassword());
    }

    @Override
    public void login() {
        // TODO: Implement login logic
        view.clearFields();
    }

    @Override
    public void logout() {
        // TODO: Implement logout logic
        view.dispose();
    }

    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String coordinatorId = view.getCoordinatorId();
            String password = view.getPassword();

            if (authenticate(coordinatorId, password)) {
                login();
                // TODO: Open services dashboard
            } else {
                view.showError("Invalid coordinator ID or password");
            }
        }
    }
} 