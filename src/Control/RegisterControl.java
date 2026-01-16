/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Model.User;
import Model.UserRepository;
import View.Loginpage;
import View.RegisterPage;

import javax.swing.JOptionPane;
/**
 *
 * @author oscarkafle
 */
public class RegisterControl {
    private RegisterPage view;
    public RegisterControl(RegisterPage view) {
        this.view = view;
    }

    /**
     * Logic to handle new user registration.
     * This method implements strict "Full Validation",
     * ensuring data integrity before saving to the Model.
     */
    public void register() {

        // Retrieving user input from the Swing View components
        String username = view.getUsername();
        String password = view.getPassword();
        String confirm = view.getConfirmPassword();

        // 1. Presence Check: Ensures no field is left empty to prevent null entries in our data structure.
        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "All fields are required");
            return;
        }

        // 2. Consistency Check: Verifies that the password and confirmation match to avoid user entry errors.
        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(view,
                    "Passwords do not match");
            return;
        }

        // 3. Uniqueness Check: Interacts with the Model (UserRepository) to ensure no duplicate usernames.
        if (UserRepository.usernameExists(username)) {
            JOptionPane.showMessageDialog(view,
                    "Username already exists");
            return;
        }

        // Creating a new User object with the 'EMPLOYEE' role by default.
        // This follows Object-Oriented Principles by encapsulating user data.
        User user = new User(username, password, "EMPLOYEE");
        
        // Passing the object to the Repository (Model) to be stored in the ArrayList
        UserRepository.addUser(user);

        JOptionPane.showMessageDialog(view,
                "Registration successful");

        // Transitioning from the Register View back to the Login View.
        new View.Loginpage().setVisible(true);
        view.dispose();
    }
}
