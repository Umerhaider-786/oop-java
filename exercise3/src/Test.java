import javax.swing.JOptionPane;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;

public class Test {

    private String[][] questionsBank = {
            {"Which of the following typically groups related classes so that they could be imported into programs and reused?", "IDE", "Method", "Package", "Function", "3"},
            {"Method arguments may be______________________________.", "only constants.", "only variables", "only strings.", "constants, variables, or expressions.", "4"},
            {"There are variables for which each object of a class does not need its own separate copy. They are called_______________.", "constants", "local variables", "instance variables", "class variables", "4"},
            {"Class variables must be declared as___________.", "static", "var", "const", "final", "1"},
            {"Converting an argument’s value, if possible, to the type that the method expects to receive in its corresponding parameter is called ____________________.", "argument truncation", "argument promotion", "argument conversion", "type casting", "2"},
            {"If a series of method calls occurs, the successive return addresses are pushed onto the method stack in____________________.", "random orders", "last-in, first-out order", "first-in, last-out out order", "first-in, first-out order", "3"},
            {"What is the main function of a Java compiler?", "It places the program in memory to execute it", "It examines the bytecodes to ensure they are valid and do not violate Java’s security restrictions.", "It translates the Java source code into bytecodes that represent the tasks to execute.", "It executes the bytecodes", "3"},
            {"Which one of the following symbols indicates a single line comment in Java application source code:", "#!", "##", "\\", "//", "4"},
            {"Which one of the following symbols indicates a multi-line comment in Java application source code?", "##", "//", "\\", "/*           */", "4"},
            {"Which of the following components does a Java application need to have at least one of?", "Class", "Instance variable", "Local variable", "Non-static Method", "1"}
    };

    private int correctAnswers = 0;
    private int incorrectAnswers = 0;

    // Method to generate random questions from the question bank
    public void generateQuestion() {
        ArrayList<Integer> selectedQuestions = new ArrayList<>();
        for (int i = 0; i < questionsBank.length; i++) {
            selectedQuestions.add(i);
        }

        // Randomly shuffle the questions
        Collections.shuffle(selectedQuestions);

        for (int i = 0; i < 5; i++) {
            int qIndex = selectedQuestions.get(i);
            inputAnswer(qIndex);
        }

        // Display results at the end of the test
        displayResults();
    }

    // Method to ask user for input and check the answer
    private void inputAnswer(int qIndex) {
        String[] question = questionsBank[qIndex];
        String message = question[0] + "\n1. " + question[1] + "\n2. " + question[2] + "\n3. " + question[3] + "\n4. " + question[4];

        String userAnswer = null;
        boolean validInput = false;

        // Loop until valid input is entered (between 1 and 4)
        while (!validInput) {
            userAnswer = JOptionPane.showInputDialog(message);

            // Validate input: it must be a number between 1 and 4
            if (userAnswer != null && userAnswer.matches("[1-4]")) {
                validInput = true; // Valid input found
            } else {
                JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number between 1 and 4.");
            }
        }

        checkAnswer(qIndex, userAnswer);
    }

    // Method to check if the answer is correct or not
    private void checkAnswer(int qIndex, String userAnswer) {
        String correctAnswer = questionsBank[qIndex][5];
        if (userAnswer.equals(correctAnswer)) {
            correctAnswers++;
            JOptionPane.showMessageDialog(null, generateMessage(true));
        } else {
            incorrectAnswers++;
            JOptionPane.showMessageDialog(null, generateMessage(false) + " The correct answer is: " + correctAnswer);
        }
    }

    // Method to generate a random message depending on whether the answer is correct or not
    private String generateMessage(boolean isCorrect) {
        Random random = new Random();
        String message = "";
        int choice = random.nextInt(4);
        switch (choice) {
            case 0:
                message = isCorrect ? "Excellent!" : "No. Please try again.";
                break;
            case 1:
                message = isCorrect ? "Good!" : "Wrong. Try once more.";
                break;
            case 2:
                message = isCorrect ? "Keep up the good work!" : "Don't give up!";
                break;
            case 3:
                message = isCorrect ? "Nice work!" : "No. Keep trying.";
                break;
        }
        return message;
    }

    // Method to display the final results
    private void displayResults() {
        int totalQuestions = correctAnswers + incorrectAnswers;
        double percentage = (correctAnswers / (double) totalQuestions) * 100;
        JOptionPane.showMessageDialog(null, "Test complete!\nCorrect answers: " + correctAnswers + "\nIncorrect answers: " + incorrectAnswers + "\nYour score: " + percentage + "%");
    }

    // Main method to start the test
    public static void main(String[] args) {
        Test test = new Test();
        test.generateQuestion();
    }
}
