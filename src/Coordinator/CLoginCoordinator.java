package coordinator;

import coordinator.controller.CoordinatorLoginController;
import coordinator.model.CoordinatorModel;
import coordinator.view.CoordinatorLoginView;
import javax.swing.SwingUtilities;

public class CLoginCoordinator {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Create MVC components

                CoordinatorLoginView view = new CoordinatorLoginView();
                CoordinatorModel model = new CoordinatorModel("", "", "");
                CoordinatorLoginController controller = new CoordinatorLoginController(view, model);

                // Show the login view
                view.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}