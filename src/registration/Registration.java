package registration;

import java.util.Scanner;

public class Registration {

    // Stored user details
    private String username;
    private String password;
    private String cellPhone;

    // Saves the user's details
    public Registration(String username, String password, String cellPhone) {
        this.username  = username;
        this.password  = password;
        this.cellPhone = cellPhone;
    }

    // Checks username has underscore and is 5 chars or less
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Checks password meets complexity rules
    public boolean checkPasswordComplexity(String password) {
        boolean hasUpper   = false;
        boolean hasLower   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isLowerCase(c)) hasLower = true;
            if (Character.isDigit(c))     hasDigit = true;
            if ("!@#$%^&*()_+-=[]{}|;':\",./<>?".indexOf(c) >= 0) hasSpecial = true;
        }
        return password.length() >= 8 && hasUpper && hasLower
                                      && hasDigit && hasSpecial;
    }

    // Checks cell number is valid South African format
    public boolean checkCellPhoneNumber(String cellPhone) {
        return cellPhone.startsWith("+27") && cellPhone.length() == 12;
    }

    // Returns registration result message
    public String registerUser() {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that " +
                   "your username contains an underscore and is no more than " +
                   "five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that " +
                   "the password contains at least eight characters, a capital " +
                   "letter, a number and a special character.";
        }
        if (!checkCellPhoneNumber(cellPhone)) {
            return "Cell phone number is incorrectly formatted, please ensure " +
                   "the number is in +27 format and has 12 digits.";
        }
        return "Registration successful!";
    }

    // ════════════════════════════════════════════════
    // MAIN METHOD - this is where the program starts
    // ════════════════════════════════════════════════
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ── REGISTRATION ────────────────────────────
        System.out.println("=== Welcome to QuickChat ===");
        System.out.println("Please register to continue.");
        System.out.println();

        System.out.print("Enter username (must have _ and be 5 chars max): ");
        String regUsername = sc.nextLine().trim();

        System.out.print("Enter password (8+ chars, uppercase, number, special): ");
        String regPassword = sc.nextLine().trim();

        System.out.print("Enter cell phone number (e.g. +27831234567): ");
        String regCell = sc.nextLine().trim();

        Registration reg = new Registration(regUsername, regPassword, regCell);
        String regResult = reg.registerUser();
        System.out.println(regResult);

        // Stop if registration failed
        if (!regResult.equals("Registration successful!")) {
            System.out.println("Please restart and try again.");
            sc.close();
            return;
        }

        // ── LOGIN ────────────────────────────────────
        System.out.println();
        System.out.println("=== Please Log In ===");

        System.out.print("Username: ");
        String inputUser = sc.nextLine().trim();

        System.out.print("Password: ");
        String inputPass = sc.nextLine().trim();

        Login login = new Login(regUsername, regPassword);
        String loginStatus = login.returnLoginStatus(inputUser, inputPass);
        System.out.println(loginStatus);

        // Stop if login failed
        if (!login.loginUser(inputUser, inputPass)) {
            System.out.println("Access denied. Exiting.");
            sc.close();
            return;
        }

        // ── WELCOME & MESSAGE COUNT ──────────────────
        System.out.println();
        System.out.println("Welcome to QuickChat.");

        int maxMessages = 0;
        while (maxMessages <= 0) {
            System.out.print("How many messages do you want to send? ");
            try {
                maxMessages = Integer.parseInt(sc.nextLine().trim());
                if (maxMessages <= 0) {
                    System.out.println("Please enter a number greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }

        MessageManager manager = new MessageManager();
        boolean running = true;

        // ── MAIN MENU LOOP ───────────────────────────
        while (running) {

            System.out.println();
            System.out.println("--- Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {

                case "1":
                    // For loop counts exactly how many messages user wanted
                    for (int i = 1; i <= maxMessages; i++) {

                        System.out.println();
                        System.out.println("-- Message " + i + " of "
                                            + maxMessages + " --");

                        System.out.print("Enter recipient cell number "
                                        + "(e.g. +27831234567): ");
                        String recipient = sc.nextLine().trim();

                        System.out.print("Enter your message (max 250 characters): ");
                        String text = sc.nextLine();

                        Message msg = manager.composeMessage(i, recipient, text);

                        // If validation failed give user another chance
                        if (msg == null) {
                            i--;
                            continue;
                        }

                        // Sub menu
                        System.out.println();
                        System.out.println("What would you like to do?");
                        System.out.println("1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message to send later");
                        System.out.print("Choose: ");
                        String subChoice = sc.nextLine().trim();

                        switch (subChoice) {
                            case "1":
                                manager.sendMessage(msg);
                                break;
                            case "2":
                                manager.disregardMessage();
                                i--;
                                break;
                            case "3":
                                manager.storeMessage(msg);
                                break;
                            default:
                                System.out.println("Invalid option. Message discarded.");
                                i--;
                        }
                    }

                    // Show total after all messages done
                    manager.printTotalSent();
                    break;

                case "2":
                    manager.showRecentMessages();
                    break;

                case "3":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2 or 3.");
            }
        }

        sc.close();
        System.out.println("Goodbye!");
    }
}