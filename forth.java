import java.util.*;

public class forth {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Ask number of students
        System.out.print("Enter number of students taking the CBT (max 10): ");
        int studentCount = input.nextInt();
        input.nextLine(); // consume leftover newline

        if (studentCount > 10) {
            studentCount = 10; // cap at 10
            System.out.println("Only 10 students can register. Others not allowed.");
        }

        // Step 2: Register student names
        String[] students = new String[studentCount];
        int[] scores = new int[studentCount];

        for (int i = 0; i < studentCount; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            students[i] = input.nextLine();
        }

        // Step 3: CBT Questions
        String[] questions = {
            "1. What is the capital of Nigeria?\nA. Lagos\nB. Abuja\nC. Kano\nD. Ibadan",
            "2. Which language is used for Android development?\nA. Python\nB. Java\nC. HTML\nD. PHP",
            "3. 2 + 3 * 4 = ?\nA. 20\nB. 14\nC. 12\nD. 8",
            "4. What is the result of 10 % 3?\nA. 3\nB. 1\nC. 2\nD. 0",
            "5. Who is the founder of Facebook?\nA. Bill Gates\nB. Elon Musk\nC. Mark Zuckerberg\nD. Jeff Bezos"
        };

        char[] answers = {'B', 'B', 'B', 'B', 'C'};

        // Step 4: Randomize student order
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < studentCount; i++) order.add(i);
        Collections.shuffle(order);

        // Step 5: Loop through students
        for (int idx : order) {
            String student = students[idx];
            int score = 0;

            System.out.println("\n=== " + student + ", it's your turn! Start your quiz ===");

            for (int i = 0; i < questions.length; i++) {
                System.out.println(questions[i]);
                System.out.print("Answer (A/B/C/D): ");
                char userAnswer = input.next().toUpperCase().charAt(0);

                if (userAnswer == answers[i]) {
                    System.out.println("✔️ Correct!\n");
                    score++;
                } else {
                    System.out.println("❌ Wrong! Correct answer: " + answers[i] + "\n");
                }
            }

            scores[idx] = score;
            System.out.println(student + ", you scored: " + score + "/" + questions.length);
        }

        // Step 6: Find highest scorer
        int maxScore = -1;
        String topStudent = "";
        for (int i = 0; i < studentCount; i++) {
            if (scores[i] > maxScore) {
                maxScore = scores[i];
                topStudent = students[i];
            }
        }

        // Step 7: Display winner
        System.out.println("\n🏆 Congratulations " + topStudent + "! You got the highest score: " + maxScore);
        System.out.println("🎉 Well done, keep it up!");

        input.close();
    }
}
