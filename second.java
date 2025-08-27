import java.util.Scanner;

public class second {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // List of questions
        String[] quizQuestions = {
            "1. Nigeria's capital city?\nA. Lagos\nB. Abuja\nC. Kano\nD. Ibadan",
            "2. Main language for Android development?\nA. Python\nB. Java\nC. HTML\nD. PHP",
            "3. Solve: 2 + 3 * 4 = ?\nA. 20\nB. 14\nC. 12\nD. 8",
            "4. Output of 10 % 3?\nA. 3\nB. 1\nC. 2\nD. 0",
            "5. Founder of Facebook?\nA. Bill Gates\nB. Elon Musk\nC. Mark Zuckerberg\nD. Jeff Bezos"
        };

        // Correct options
        char[] correctOptions = {'B', 'B', 'B', 'B', 'C'};

        int totalScore = 0;

        // Loop through questions
        for (int index = 0; index < quizQuestions.length; index++) {
            System.out.println(quizQuestions[index]);
            System.out.print("Choose option (A/B/C/D): ");
            char chosenOption = scanner.next().toUpperCase().charAt(0);

            if (chosenOption == correctOptions[index]) {
                System.out.println("✔️ You got it right!\n");
                totalScore++;
            } else {
                System.out.println("❌ Wrong. Correct option: " + correctOptions[index] + "\n");
            }
        }

        // Display result
        System.out.println("===== QUIZ ENDED =====");
        System.out.println("Your Final Score: " + totalScore + " out of " + quizQuestions.length);

        scanner.close();
    }
}
