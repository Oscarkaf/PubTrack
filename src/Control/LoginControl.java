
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

    public void authenticate(String username, String password) {
        //using trim to handle accidental spaces 
        if (username == null || username.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                loginPage,
                "Username cannot be empty.",
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (password == null || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                loginPage,
                "Password cannot be empty.",
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        //ignoring case sensitivity for username but the password is case sensitive 
        if (username.trim().equalsIgnoreCase("admin") && password.equals("admin123")) {
            User admin = new User(username, "ADMIN");
            openAdminPage();
        } 
        else if (username.trim().equalsIgnoreCase("employee") && password.equals("employee123")) {
            User employee = new User(username, "EMPLOYEE");
            openEmployeePage();
        } 
        else {
            JOptionPane.showMessageDialog(
                loginPage,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void openAdminPage() {
         JOptionPane.showMessageDialog(
        loginPage,
        "Login successful – Admin",
        "Success",
        JOptionPane.INFORMATION_MESSAGE
    );
        new Admin_page().setVisible(true);
        loginPage.dispose();
    }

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
