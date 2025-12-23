import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class EmergencyAlert {
    static HashMap<String, String> contacts = new HashMap<>();
    static String profilePhoto = "default.jpg";
    static String capturedPhoto = null;
    static int incorrectAttempts = 0;
    static String password = "safeguard123";
    static ArrayList<String> usageLogs = new ArrayList<>();
    static boolean sensitiveContentWarning = true;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("🛡️ SafeGuard");
        System.out.print("Enter password: ");
        String input = scanner.nextLine();

        if (checkPassword(input)) {
            System.out.println("Access granted!");
            if (capturedPhoto != null) {
                System.out.println("🔍 Photo captured during last login attempt:");
                System.out.println(capturedPhoto);
            }
            logUsage("Login successful");
            mainMenu();
        } else {
            System.out.println("Access denied!");
            logUsage("Login failed");
        }
    }

    static boolean checkPassword(String input) {
        if (input.equals(password)) {
            return true;
        } else {
            incorrectAttempts++;
            if (incorrectAttempts >= 2) {
                capturedPhoto = capturePhoto();
                System.out.println("📸 Photo captured!");
            }
            return false;
        }
    }

    static String capturePhoto() {
        // Mock photo capture (replace with actual camera logic)
        return "photo_123.jpg";
    }

    static void mainMenu() {
        while (true) {
            System.out.println("\n1. Send SOS Alert");
            System.out.println("2. Add Contact");
            System.out.println("3. View Contacts");
            System.out.println("4. Data Vault");
            System.out.println("5. Set Profile Photo");
            System.out.println("6. View Logs");
            System.out.println("7. Share File");
            System.out.println("8. Toggle Sensitive Content Warning");
            System.out.println("9. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> sendAlert();
                case 2 -> addContact();
                case 3 -> viewContacts();
                case 4 -> dataVault();
                case 5 -> setProfilePhoto();
                case 6 -> viewLogs();
                case 7 -> shareFile("sensitive_document.pdf");
                case 8 -> toggleSensitiveWarning();
                case 9 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void sendAlert() {
        System.out.println("🚨 SOS Alert Sent!");
        System.out.println("Location: 12.3456, 78.9101");
        logUsage("SOS Alert sent");
    }

    static void addContact() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        contacts.put(name, phone);
        System.out.println("Contact added!");
        logUsage("Contact added: " + name);
    }

    static void viewContacts() {
        System.out.println("Contacts:");
        contacts.forEach((name, phone) -> System.out.println(name + ": " + phone));
    }

    static void dataVault() {
        System.out.println("1. Store Data");
        System.out.println("2. View Data");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice == 1) {
            System.out.print("Data: ");
            String data = scanner.nextLine();
            String encrypted = encrypt(data);
            System.out.println("Stored (encrypted): " + encrypted);
            logUsage("Data stored");
        } else {
            System.out.print("Enter encrypted data: ");
            String encrypted = scanner.nextLine();
            System.out.println("Decrypted: " + decrypt(encrypted));
            logUsage("Data viewed");
        }
    }

    static String encrypt(String data) {
        StringBuilder sb = new StringBuilder();
        for (char c : data.toCharArray()) {
            sb.append((char) (c ^ 123));
        }
        return sb.toString();
    }

    static String decrypt(String data) {
        StringBuilder sb = new StringBuilder();
        for (char c : data.toCharArray()) {
            sb.append((char) (c ^ 123));
        }
        return sb.toString();
    }

    static void setProfilePhoto() {
        System.out.print("Enter photo path (or URL): ");
        profilePhoto = scanner.nextLine();
        System.out.println("Profile photo set to: " + profilePhoto);
        logUsage("Profile photo updated");
    }

    static void logUsage(String action) {
        usageLogs.add(action);
        System.out.println("📝 Log: " + action);
    }

    static void viewLogs() {
        System.out.println("Usage Logs:");
        for (String log : usageLogs) {
            System.out.println("- " + log);
        }
    }

    static void shareFile(String filePath) {
        if (sensitiveContentWarning && isSensitive(filePath)) {
            System.out.print("⚠️ Share sensitive file? (y/n): ");
            String confirm = scanner.nextLine();
            if (!confirm.equalsIgnoreCase("y")) {
                System.out.println("Sharing cancelled.");
                return;
            }
        }
        System.out.println("File shared: " + filePath);
        logUsage("File shared: " + filePath);
    }

    static boolean isSensitive(String filePath) {
        return filePath.toLowerCase().contains("sensitive");
    }

    static void toggleSensitiveWarning() {
        sensitiveContentWarning = !sensitiveContentWarning;
        System.out.println("Sensitive content warning: " + (sensitiveContentWarning ? "ON" : "OFF"));
        logUsage("Sensitive warning toggled");
    }
}
