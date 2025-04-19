package connection;

import admin.controller.AdminLoginController;
import volunteer.controller.VolunteerLoginController;

import javax.swing.*;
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
                new AdminLoginController(clientModel, serverIP);
                roleView.dispose();
            }
        });

        roleView.coordinatorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                roleModel.setSelectedRole("Coordinator");
                JOptionPane.showMessageDialog(roleView, "Coordinator Role Selected."); // pede tanggalin kayo kung ano mas better
                // call ung ano
                // roleView.dispose();
            }
        });

        roleView.volunteerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                roleModel.setSelectedRole("Volunteer");
                //JOptionPane.showMessageDialog(roleView, "Volunteer Role Selected");
                new VolunteerLoginController(clientModel, serverIP);
                roleView.dispose();
            }
        });
    }


}
