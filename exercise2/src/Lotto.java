import javax.swing.JOptionPane;
import java.util.Random;

public class Lotto {

    private int[] numbers;

    // Constructor to populate the array with random numbers between 1 and 8
    public Lotto() {
        Random rand = new Random();
        numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(8) + 1; // Random numbers between 1 and 8
        }
    }

    // Method to return the array of lotto numbers
    public int[] getNumbers() {
        return numbers;
    }

    public static void main(String[] args) {
        Random random = new Random();
        int computerNumber = random.nextInt(36) + 5; // Random number between 5 and 40
        int maxAttempts = 5;
        boolean userWon = false;

        JOptionPane.showMessageDialog(null, "Welcome to the Lotto game!\nThe computer has selected a number between 5 and 40.\nTry to match it with the sum of your 5 numbers (each between 1 and 8).");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            // Prompt the user to enter 5 numbers
            int[] userNumbers = new int[5];
            int userSum = 0;
            for (int i = 0; i < 5; i++) {
                String input = JOptionPane.showInputDialog("Attempt " + attempt + ": Enter number " + (i + 1) + " (between 1 and 8):");
                userNumbers[i] = Integer.parseInt(input);

                // Validate the input
                if (userNumbers[i] < 1 || userNumbers[i] > 8) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter numbers between 1 and 8.");
                    i--; // Decrement to ask for the number again
                } else {
                    userSum += userNumbers[i];
                }
            }

            // Display the user's entered numbers and their sum
            JOptionPane.showMessageDialog(null, "Your numbers: " + arrayToString(userNumbers) + "\nSum: " + userSum);

            // Check if the user's sum matches the computer's number
            if (userSum == computerNumber) {
                JOptionPane.showMessageDialog(null, "Congratulations! You won! The computer's number was " + computerNumber + ".");
                userWon = true;
                break;
            } else {
                JOptionPane.showMessageDialog(null, "Your sum does not match the computer's number.\nTry again!");
            }
        }

        // If the user didn't win after max attempts, the computer wins
        if (!userWon) {
            JOptionPane.showMessageDialog(null, "Sorry, you didn't win. The computer's number was " + computerNumber + ".");
        }

        JOptionPane.showMessageDialog(null, "Game over. Thank you for playing!");
    }

    // Helper method to convert an array to a string for display
    private static String arrayToString(int[] array) {
        StringBuilder sb = new StringBuilder();
        for (int num : array) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }
}
