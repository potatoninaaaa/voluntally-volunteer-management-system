package connection;

import admin.controller.AdminLoginController;
import coordinator.controller.CoordinatorLoginController;
import volunteer.controller.VolunteerLoginController;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RoleSelectionController {
    private RoleSelectionModel roleModel;
    private RoleSelectionView roleView;
    private ClientModel clientModel;
    private String serverIP;
    private String email;

    public RoleSelectionController (ClientModel clientModel, String serverIP){
        this.roleModel = new RoleSelectionModel();
        this.roleView = new RoleSelectionView();
        this.serverIP = serverIP;
        this.clientModel = clientModel;

        initController();
    }

    private void initController() {
        roleView.adminButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                roleModel.setSelectedRole("Admin");
                roleView.dispose();
                new AdminLoginController(clientModel, serverIP);
            }
        });

        roleView.coordinatorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                roleModel.setSelectedRole("Coordinator");
                roleView.dispose();
                new CoordinatorLoginController(clientModel, serverIP);
            }
        });

        roleView.volunteerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                roleModel.setSelectedRole("Volunteer");
                roleView.dispose();
                new VolunteerLoginController(clientModel, serverIP);
            }
        });
    }
}