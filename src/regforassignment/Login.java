/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package regforassignment;

/**
 *
 * @author RC_Student_lab
 */
class Login {
    
    private String storedUsername;
    private String storedPassword;
    private String storedCellphone;
    private boolean isLoggedIn = false;

    // Register user (assumes data already validated)
    public String registerUser(String username, String password, String cellphone) {
        this.storedUsername = username;
        this.storedPassword = password;
        this.storedCellphone = cellphone;
        return "User registered successfully.";
    }

    // Login user
    public boolean loginUser(String username, String password) {
        isLoggedIn = username.equals(this.storedUsername) && password.equals(this.storedPassword);
        return isLoggedIn;
    }

    // Return login status
    public String returnLoginStatus() {
        return isLoggedIn
                ? "Login successful. Welcome, " + storedUsername + "!"
                : "Login failed. Please check your username and password.";
    }
}
