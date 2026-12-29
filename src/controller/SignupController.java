
package controller;

import model.UserManager;

public class SignupController {

    private UserManager userManager = new UserManager();

    public String signup(String name, String username, String email,
                         String password, String confirmPassword) {

        // Check empty fields
        if (name.trim().isEmpty() || username.trim().isEmpty()
                || email.trim().isEmpty() || password.isEmpty()
                || confirmPassword.isEmpty()) {

            return "Please fill in all fields.";
        }

        // Check whether passwords match
        if (!password.equals(confirmPassword)) {
            return "Passwords do not match.";
        }

        // Register the user
        boolean registered = userManager.registerUser(
            name, username, email, password
        );

        if (registered) {
            return "SUCCESS";
        }

        return "Username already exists or account could not be saved.";
    }
}
