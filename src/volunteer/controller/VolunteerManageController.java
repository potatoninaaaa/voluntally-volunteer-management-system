    package volunteer.controller;

    import volunteer.interfaces.VolunteerLogin;
    import volunteer.interfaces.Volunteers;
    import connection.ClientModel;
    import volunteer.model.Volunteer;
    import volunteer.view.VolunteerManageView;

    import javax.swing.*;
    import java.rmi.RemoteException;

    public class VolunteerManageController {
        private ClientModel clientModel;
        private VolunteerLogin loginModel;
        private String serverIP;
        private Volunteer currentVolunteer;
        private Volunteers volunteerModel;
        private VolunteerManageView volunteerManageView;
        private String email;
        private int volunteerID;

        public VolunteerManageController(ClientModel clientModel, String serverIP) {
            this.clientModel = clientModel;
            this.serverIP = serverIP;
            this.loginModel = clientModel.getLoginStub();
            this.volunteerModel = clientModel.getVolunteersStub();
        }

        public void initialize() {
            try {
                currentVolunteer = loginModel.getVolunteerByEmail(email);
                System.out.println("sumakses kay " + currentVolunteer.getVolunteerName()); //pang test to remove pag ok na
                if (currentVolunteer == null) {
                    JOptionPane.showMessageDialog(null, "Volunteer not found.");
                    return;
                }

                volunteerManageView = new VolunteerManageView(currentVolunteer);
                registerEventHandlers();

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error loading volunteer data.");
            }
        }


        private void registerEventHandlers() {
            volunteerManageView.getBtnSaveChanges().addActionListener(e -> {
                try {
                    currentVolunteer.setAge(Integer.parseInt(volunteerManageView.getAge()));
                    currentVolunteer.setGender(volunteerManageView.getGender());
                    currentVolunteer.setContactInfo(volunteerManageView.getEmail());
                    currentVolunteer.setAddress(volunteerManageView.getAddress());
                    currentVolunteer.setPassword(volunteerManageView.getPassword());

                    boolean success = volunteerModel.updateVolunteer(currentVolunteer);
                    if (success) {
                        JOptionPane.showMessageDialog(volunteerManageView, "Changes saved successfully.");
                    } else {
                        JOptionPane.showMessageDialog(volunteerManageView, "Failed to save changes.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(volunteerManageView, "Invalid age input.");
                } catch (Exception ex2) {
                    ex2.printStackTrace();
                    JOptionPane.showMessageDialog(volunteerManageView, "Error updating data.");
                }
            });

            volunteerManageView.getBtnDeleteAccount().addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(volunteerManageView, "Are you sure you want to delete your account?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        boolean canDelete = volunteerModel.canDeleteVolunteer(currentVolunteer.getVolunteerID());
                        if (!canDelete) {
                            JOptionPane.showMessageDialog(volunteerManageView, "This account cannot be deleted.");
                            return;
                        }

                        boolean deleted = volunteerModel.deleteVolunteer(currentVolunteer.getVolunteerID());
                        if (deleted) {
                            JOptionPane.showMessageDialog(volunteerManageView, "Account deleted successfully.");
                            volunteerManageView.dispose();
                            new VolunteerLoginController(clientModel, serverIP);
                        } else {
                            JOptionPane.showMessageDialog(volunteerManageView, "Failed to delete account.");
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(volunteerManageView, "Error deleting account.");
                    }
                }
            });

            volunteerManageView.getBtnServices().addActionListener(e -> {
                volunteerManageView.dispose();
                try {
                    VolunteerDashboardController dashboardController = new VolunteerDashboardController(clientModel, serverIP);
                    dashboardController.setEmail(email);
                    dashboardController.setCurrentVolunteer(currentVolunteer);
                    dashboardController.setVolunteerID(currentVolunteer.getVolunteerID());
                    //dashboardController.initialize();
                } catch (RemoteException ex) {
                    throw new RuntimeException(ex);
                }
            });

            volunteerManageView.getBtnManage().addActionListener(e -> {
                JOptionPane.showMessageDialog(volunteerManageView, "You're already on Manage.");
            });

            volunteerManageView.getBtnLogout().addActionListener(e -> {
                int choice = JOptionPane.showConfirmDialog(
                        volunteerManageView,
                        "Are you sure you want to log out?",
                        "Confirm Logout",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (choice == JOptionPane.YES_OPTION) {
                    volunteerManageView.dispose();
                    new VolunteerLoginController(clientModel, serverIP);
                }
            });

            volunteerManageView.getToggleButton().addActionListener(e -> {
                if (volunteerManageView.getPasswordField().getEchoChar() == '\u2022') {
                    volunteerManageView.getPasswordField().setEchoChar((char) 0); // Show password
                    volunteerManageView.getToggleButton().setIcon(volunteerManageView.getHideIcon());
                } else {
                    volunteerManageView.getPasswordField().setEchoChar('\u2022'); // Hide password
                    volunteerManageView.getToggleButton().setIcon(volunteerManageView.getShowIcon());
                }
            });
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }

