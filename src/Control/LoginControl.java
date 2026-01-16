
package Control;

import Model.User;
import View.Admin_page;
import View.Employee_page;
import View.Loginpage;
import javax.swing.JOptionPane;
/**
 *
 * @author oscarkafle
 */
public class LoginControl {
    private Loginpage loginPage;

    public LoginControl(Loginpage loginPage) {
        this.loginPage = loginPage;
    }

    /**
     * It validates credentials and enforces
     * security by checking roles before granting access to system resources.
     * This fulfills the requirement for proper system validation and UI navigation.
     */
    public void authenticate(String username, String password) {

        // Ensuring the username is not null or whitespace, providing clear feedback to the user.
    if (username == null || username.trim().isEmpty()) {
        JOptionPane.showMessageDialog(loginPage,
            "Username cannot be empty.",
            "Input Error",
            JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Validating that the password field is not empty before processing.
    if (password == null || password.isEmpty()) {
        JOptionPane.showMessageDialog(loginPage,
            "Password cannot be empty.",
            "Input Error",
            JOptionPane.ERROR_MESSAGE);
        return;
    }

    // ADMIN (hardcoded credentials )
    if (username.trim().equalsIgnoreCase("admin") && password.equals("admin123")) {
        openAdminPage();
        return;
    }

    // DEFAULT EMPLOYEE (hardcoded credentials)
    if (username.trim().equalsIgnoreCase("employee") && password.equals("employee123")) {
        openEmployeePage();
        return;
    }

    // REGISTERED EMPLOYEES 
    User user = Model.UserRepository.authenticate(username, password);

    if (user != null && user.getRole().equals("EMPLOYEE")) {
        openEmployeePage();
        return;
    }

    // Error message for invalid credentials, ensuring the user is notified of mistakes
    JOptionPane.showMessageDialog(loginPage,
        "Invalid username or password.",
        "Login Failed",
        JOptionPane.ERROR_MESSAGE);
}


    /**
     * Disposes  the login screen and initializes the Admin Dashboard.
     * This ensures only one major window remains open, maintaining system performance.
     */
    private void openAdminPage() {
         JOptionPane.showMessageDialog(
        loginPage,
        "Login successful – Admin",
        "Success",
        JOptionPane.INFORMATION_MESSAGE
    );
        new Admin_page().setVisible(true);
        loginPage.dispose(); // Closes the login frame to free up resources
    }

    /**
     * Navigation Logic: Disposes of the login screen and initializes the Employee Dashboard.
     */
    private void openEmployeePage() {
         JOptionPane.showMessageDialog(
        loginPage,
        "Login successful – Employee",
        "Success",
        JOptionPane.INFORMATION_MESSAGE
    );
        new Employee_page().setVisible(true);
        loginPage.dispose();
    }
}

