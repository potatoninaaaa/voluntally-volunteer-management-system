package controller;

import model.ClientModel;
import model.RoleSelectionModel;
import view.RoleSelectionView;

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
                JOptionPane.showMessageDialog(roleView, "Admin Role Selected."); //pede rin to tanggalin para diretso na (pampaarte lang) HFFNUFBSAAHHAHAHAH
                // call yung admin login
                //roleView.dispose(); --> enable nlng pag meron na ung admin login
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
