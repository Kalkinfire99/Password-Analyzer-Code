import java.util.*;
import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a password to analyze: ");
        String password = scanner.nextLine();

        // Strength
        System.out.println("Strength: " + analyzePassword(password));

        // Dictionary
        if (dictionaryAttack(password, "common_passwords.csv")) {
            System.out.println("Found in dictionary (WEAK)");
        } else {
            System.out.println("Not in dictionary");
        }

        // Brute force
        if (password.matches("\\d{4}|\\d{6}")) {
            bruteForceSimulation(password);
        }

        // Hash
        System.out.println("SHA-256: " + hashPassword(password));

        scanner.close();
    }

    // ===== METHODS BELOW =====

    public static String analyzePassword(String password) {
        int score = 0;

        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*\\d.*")) score++;
        if (password.matches(".*[!@#$%^&*()].*")) score++;

        if (score <= 2) return "Weak";
        else if (score <= 4) return "Moderate";
        else return "Strong";
    }

    public static boolean dictionaryAttack(String password, String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (password.equalsIgnoreCase(line.trim())) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
        return false;
    }
/*
 * 
 * NExt I have this method that also cracks passwords and tells the speed
 */
    
    
    public static void bruteForceSimulation(String password) {
        long start = System.currentTimeMillis();
        int max = (int) Math.pow(10, password.length());

        for (int i = 0; i < max; i++) {
            String guess = String.format("%0" + password.length() + "d", i);

            if (guess.equals(password)) {
                long end = System.currentTimeMillis();
                System.out.println("Cracked: " + guess);
                System.out.println("Time: " + (end - start) + " ms");
                return;
            }
        }
    }

    
    /* 
     * Finally, we have the hashing. Why? well as we know being able to hash passwords 
     * and message is one of the most importants things we do in the security field.
     * Im using SHA-256  
     * 
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes());

            StringBuilder hex = new StringBuilder();
            for (byte b : bytes) {
                hex.append(String.format("%02x", b));
            }

            return hex.toString();

        } catch (NoSuchAlgorithmException e) {
            return "Hash error";
        }
    }
}