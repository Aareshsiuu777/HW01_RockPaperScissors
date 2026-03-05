import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Player A, enter your move (R, P, or S): ");
        String playerA = scanner.nextLine();

        System.out.print("Player B, enter your move (R, P, or S): ");
        String playerB = scanner.nextLine();

        scanner.close();

        if (playerA.equalsIgnoreCase("R") && playerB.equalsIgnoreCase("R")) {
            System.out.println("Rock vs Rock it's a Tie!");
        } else if (playerA.equalsIgnoreCase("P") && playerB.equalsIgnoreCase("P")) {
            System.out.println("Paper vs Paper it's a Tie!");
        } else if (playerA.equalsIgnoreCase("S") && playerB.equalsIgnoreCase("S")) {
            System.out.println("Scissors vs Scissors it's a Tie!");
        } else if (playerA.equalsIgnoreCase("R") && playerB.equalsIgnoreCase("S")) {
            System.out.println("Rock breaks scissors - Player A wins!");
        } else if (playerA.equalsIgnoreCase("S") && playerB.equalsIgnoreCase("R")) {
            System.out.println("Rock breaks scissors - Player B wins!");
        } else if (playerA.equalsIgnoreCase("P") && playerB.equalsIgnoreCase("R")) {
            System.out.println("Paper covers Rock - Player A wins!");
        } else if (playerA.equalsIgnoreCase("R") && playerB.equalsIgnoreCase("P")) {
            System.out.println("Paper covers Rock - Player B wins!");
        } else if (playerA.equalsIgnoreCase("S") && playerB.equalsIgnoreCase("P")) {
            System.out.println("Scissors cuts Paper - Player A wins!");
        } else if (playerA.equalsIgnoreCase("P") && playerB.equalsIgnoreCase("S")) {
            System.out.println("Scissors cuts Paper - Player B wins!");
        }
    }
}