
package model;

import java.io.*;
import java.util.Scanner;
public class UserManager {

    private File userFile = new File("LibraryManagementSystem\\src\\Credentials\\users.txt");

    public boolean registerUser(String name, String username,
                                String email, String password) {

        try {
            // Check whether the username already exists
            if (userFile.exists()) {
                Scanner scanner = new Scanner(userFile);

                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    String[] parts = line.split("\\|");

                    if (parts.length >= 2 && parts[1].equals(username)) {
                        scanner.close();
                        return false;
                    }
                }

                scanner.close();
            }

            // Hash the password
            String hashedPassword = PasswordManager.hashPassword(password);

            // Save user information
            BufferedWriter writer = new BufferedWriter(
                new FileWriter(userFile, true)
            );

            writer.write(name + "|" + username + "|" + email
                         + "|" + hashedPassword);

            writer.newLine();
            writer.close();

            return true;

        } catch (Exception e) {
            System.out.println("Error registering user: " + e.getMessage());
            return false;
        }
    }

        public boolean loginUser(String username, String password) {

        try {
            if (!userFile.exists()) {
                return false;
            }

            Scanner scanner = new Scanner(userFile);

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();
                String[] parts = line.split("\\|");

                // Check whether the username matches
                if (parts.length == 4 && parts[1].equals(username)) {

                    // Verify the entered password
                    boolean passwordCorrect =
                        PasswordManager.verifyPassword(password, parts[3]);

                    scanner.close();
                    return passwordCorrect;
                }
            }

            scanner.close();
            return false;

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }
}
