import java.util.Random;

public class BonusQuestion {
    public static void main(String[] args) {
        int students = 5, quizzes = 4;
        int[][] scores = new int[students][quizzes];
        Random r = new Random();

        int maxVal = -1, maxRow = 0, maxCol = 0;

        for (int i = 0; i < students; i++) {
            for (int j = 0; j < quizzes; j++) {
                int val = r.nextInt(101);
                scores[i][j] = val;
                if (val > maxVal || (val == maxVal && (i < maxRow || (i == maxRow && j < maxCol)))) {
                    maxVal = val; maxRow = i; maxCol = j;
                }
            }
        }

        System.out.println("Scores:");
        for (int i = 0; i < students; i++) {
            for (int j = 0; j < quizzes; j++) {
                System.out.printf("%4d", scores[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nStudent averages:");
        for (int i = 0; i < students; i++) {
            int sum = 0;
            for (int j = 0; j < quizzes; j++) sum += scores[i][j];
            System.out.printf("Student %d: %.2f%n", i, sum / (quizzes * 1.0));
        }

        System.out.println("\nQuiz averages:");
        for (int j = 0; j < quizzes; j++) {
            int sum = 0;
            for (int i = 0; i < students; i++) sum += scores[i][j];
            System.out.printf("Quiz %d: %.2f%n", j, sum / (students * 1.0));
        }

        System.out.printf("%nHighest score: %d at (%d, %d)%n", maxVal, maxRow, maxCol);
    }
}
