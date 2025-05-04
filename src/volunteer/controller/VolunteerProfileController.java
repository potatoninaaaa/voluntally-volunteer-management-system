package volunteer.controller;

import volunteer.interfaces.VolunteerLogin;
    import volunteer.interfaces.Volunteers;
    import connection.ClientModel;
    import volunteer.model.Volunteer;
    import volunteer.view.VolunteerProfileView;

    import javax.swing.*;
    import java.rmi.RemoteException;
    public class VolunteerProfileController {
        private ClientModel clientModel;
        private VolunteerLogin loginModel;
        private String serverIP, email;
        private Volunteer currentVolunteer;
        private Volunteers volunteerModel;
        private VolunteerProfileView volunteerProfileView;

        public VolunteerProfileController(ClientModel clientModel, String serverIP) {
            this.clientModel = clientModel;
            this.serverIP = serverIP;
            this.loginModel = clientModel.getLoginStub();
            this.volunteerModel = clientModel.getVolunteersStub();
        }

        public void initialize() {
            try {
                currentVolunteer = loginModel.getVolunteerByEmail(email);
                System.out.println("Loading profile of " + currentVolunteer.getVolunteerName()); //pang test to remove pag ok na
                if (currentVolunteer == null) {
                    JOptionPane.showMessageDialog(null, "Volunteer not found.");
                    return;
                }

                volunteerProfileView = new VolunteerProfileView(currentVolunteer);
                registerEventHandlers();

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error loading volunteer data.");
            }
        }

        private void registerEventHandlers() {
            volunteerProfileView.getBtnSaveChanges().addActionListener(e -> {
                try {
                    //age validation
                    int age = Integer.parseInt(volunteerProfileView.getAge());
                    if (age < 18) {
                        JOptionPane.showMessageDialog(volunteerProfileView, "Age must be 18 above.");
                        return;
                    }
                    if (age > 60) {
                        JOptionPane.showMessageDialog(volunteerProfileView, "Age must be 60 below.");
                        return;
                    }

                    // gender validation
                    String gender = volunteerProfileView.getGender();
                    if (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other")) {
                        JOptionPane.showMessageDialog(volunteerProfileView, "Invalid gender. Please enter Male, Female, or Other.");
                        return;
                    }

                    // Compare new values with currentVolunteer
                    boolean hasChanges = false;

                    if (currentVolunteer.getAge() != age) hasChanges = true;
                    if (!currentVolunteer.getGender().equals(gender)) hasChanges = true;
                    if (!currentVolunteer.getContactInfo().equals(volunteerProfileView.getEmail())) hasChanges = true;
                    if (!currentVolunteer.getAddress().equals(volunteerProfileView.getAddress())) hasChanges = true;
                    if (!currentVolunteer.getPassword().equals(volunteerProfileView.getPassword())) hasChanges = true;

                    if (!hasChanges) {
                        JOptionPane.showMessageDialog(volunteerProfileView, "No changes detected.");
                        return;
                    }

                    // If there are changes, update the currentVolunteer
                    currentVolunteer.setAge(age);
                    currentVolunteer.setGender(gender);
                    currentVolunteer.setContactInfo(volunteerProfileView.getEmail());
                    currentVolunteer.setAddress(volunteerProfileView.getAddress());
                    currentVolunteer.setPassword(volunteerProfileView.getPassword());

                    boolean success = volunteerModel.updateVolunteer(currentVolunteer);
                    if (success) {
                        JOptionPane.showMessageDialog(volunteerProfileView, "Changes saved successfully.");
                    } else {
                        JOptionPane.showMessageDialog(volunteerProfileView, "Failed to save changes.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(volunteerProfileView, "Invalid age input.");
                } catch (Exception ex2) {
                    ex2.printStackTrace();
                    JOptionPane.showMessageDialog(volunteerProfileView, "Error updating data.");
                }
            });
            volunteerProfileView.getBtnDeleteAccount().addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(volunteerProfileView, "Are you sure you want to delete your account?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        boolean canDelete = volunteerModel.canDeleteVolunteer(currentVolunteer.getVolunteerID());
                        if (!canDelete) {
                            JOptionPane.showMessageDialog(volunteerProfileView, "This account cannot be deleted.\n You are still assigned to a service.");
                            return;
                        }

                        boolean deleted = volunteerModel.deleteVolunteer(currentVolunteer.getVolunteerID());
                        if (deleted) {
                            JOptionPane.showMessageDialog(volunteerProfileView, "Account deleted successfully.");
                            volunteerProfileView.dispose();
                            new VolunteerLoginController(clientModel, serverIP);
                        } else {
                            JOptionPane.showMessageDialog(volunteerProfileView, "Failed to delete account.");
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(volunteerProfileView, "Error deleting account.");
                    }
                }
            });

            volunteerProfileView.getBtnServices().addActionListener(e -> {
                volunteerProfileView.dispose();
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

            volunteerProfileView.getBtnManage().addActionListener(e -> {
                volunteerProfileView.dispose();
                VolunteerManageController manageController = new VolunteerManageController(clientModel, serverIP);
                manageController.setEmail(email);
                try {
                    manageController.initialize();
                } catch (RemoteException ex) {
                    throw new RuntimeException(ex);
                }
            });

            volunteerProfileView.getBtnProfile().addActionListener(e -> {
                JOptionPane.showMessageDialog(volunteerProfileView, "You're already on your Profile.");
            });

            volunteerProfileView.getToggleButton().addActionListener(e -> {
                if (volunteerProfileView.getPasswordField().getEchoChar() == '\u2022') {
                    volunteerProfileView.getPasswordField().setEchoChar((char) 0); // Show password
                    volunteerProfileView.getToggleButton().setIcon(volunteerProfileView.getHideIcon());
                } else {
                    volunteerProfileView.getPasswordField().setEchoChar('\u2022'); // Hide password
                    volunteerProfileView.getToggleButton().setIcon(volunteerProfileView.getShowIcon());
                }
            });

            volunteerProfileView.getBottomLogoutButton().addActionListener( e -> {
                int choice = JOptionPane.showConfirmDialog(
                        volunteerProfileView,
                        "Are you sure you want to log out?",
                        "Confirm Logout",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (choice == JOptionPane.YES_OPTION) {
                    volunteerProfileView.dispose();
                    new VolunteerLoginController(clientModel, serverIP);
                }
            });
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }