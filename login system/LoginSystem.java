import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/*
 * Task 6: Simple Login System
 * Stores dummy username/password pairs in a HashMap and
 * validates user login attempts using string comparison.
 */
public class LoginSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Dummy credentials stored in a map (username -> password)
        Map<String, String> credentials = new HashMap<>();
        credentials.put("admin", "admin123");
        credentials.put("vivek", "java2024");
        credentials.put("guest", "guest123");

        int maxAttempts = 3;
        int attempts = 0;
        boolean loggedIn = false;

        System.out.println("===== Login System =====");

        while (attempts < maxAttempts && !loggedIn) {
            System.out.print("\nEnter username: ");
            String username = scanner.next();

            System.out.print("Enter password: ");
            String password = scanner.next();

            if (credentials.containsKey(username) && credentials.get(username).equals(password)) {
                loggedIn = true;
                System.out.println("Login successful! Welcome, " + username + ".");
            } else {
                attempts++;
                int remaining = maxAttempts - attempts;
                System.out.println("Login failed: incorrect username or password.");
                if (remaining > 0) {
                    System.out.println("Attempts remaining: " + remaining);
                }
            }
        }

        if (!loggedIn) {
            System.out.println("\nToo many failed attempts. Account locked.");
        }

        scanner.close();
    }
}
