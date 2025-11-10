// This is the main java file for the application
public class Main { 
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}

//login feature
class Login {   
    public boolean authenticate(String username, String password) {
        // Simple authentication logic (for demonstration purposes)
        return "user".equals(username) && "pass".equals(password);
    }
} 

//logout feature
class Logout {   
    public void logoutUser() {
        System.out.println("User logged out successfully.");
    }
}