import java.util.Scanner;

public class Strong {
    public static void main(String[] args) {
        String[] practices = {
            "Spend a few minutes in quiet reflection.",
            "Take a mindful walk without your phone.",
            "Write down your thoughts and feelings.",
            "Try a hobby you enjoy on your own.",
            "Balance time alone with meaningful connection."
        };

        System.out.println("A simple plan for finding peace in solitude");
        for (int i = 0; i < practices.length; i++) {
            System.out.println((i + 1) + ". " + practices[i]);
        }

        System.out.print("Choose one to try today (1-" + practices.length + "): ");
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                if (choice >= 1 && choice <= practices.length) {
                    System.out.println("Start small: " + practices[choice - 1]);
                } else {
                    System.out.println("Please choose a number from 1 to " + practices.length + ".");
                }
            } else {
                System.out.println("Choose a practice whenever you're ready.");
            }
        }
    }
}