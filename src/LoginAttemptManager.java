import java.util.Scanner;

class AccountLockedException extends Exception {
    AccountLockedException(String message) {
        super(message);
    }
}

class InvalidCredentialsException extends Exception {
    InvalidCredentialsException(String message) {
        super(message);
    }
}

class SessionLog {
    private int entries = 0;

    SessionLog() {
        System.out.println("[LOG] Session log opened.");
    }

    void write(String message) {
        System.out.println("[LOG] #" + (++entries) + " " + message);
    }

    void close() {
        System.out.println("[LOG] Session log closed (" + entries + " entries).");
    }
}

class LoginManager {
    private static final int MAX_ATTEMPTS = 3;
    private int failedAttempts = 0;

    int getFailedAttempts() {
        return failedAttempts;
    }

    void login(String user, String pass)
            throws InvalidCredentialsException, AccountLockedException {
        if (user.equals("admin") && pass.equals("java123")) {
            return;
        }
        if (++failedAttempts >= MAX_ATTEMPTS) {
            throw new AccountLockedException(
                    "Too many failed attempts (" + MAX_ATTEMPTS + "). Account locked.");
        }
        throw new InvalidCredentialsException(
                "Wrong username or password. Attempts left: "
                + (MAX_ATTEMPTS - failedAttempts));
    }
}

public class LoginAttemptManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginManager manager = new LoginManager();
        SessionLog log = new SessionLog();

        try { // outer try: protects the session log
            while (true) {
                try { // inner try: one login attempt
                    System.out.print("\nUsername: ");
                    String user = sc.nextLine().trim();
                    System.out.print("Password: ");
                    String pass = sc.nextLine().trim();

                    manager.login(user, pass);

                    log.write("Login successful for user " + user);
                    System.out.println("Login successful. Welcome, " + user + "!");
                    break;
                } catch (InvalidCredentialsException e) {
                    log.write("Failed attempt " + manager.getFailedAttempts());
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (AccountLockedException e) {
            log.write("Account locked");
            System.out.println("LOCKED: " + e.getMessage());
        } finally {
            log.close();
            sc.close();
        }
    }
}
