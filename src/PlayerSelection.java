import java.util.Scanner;

public class PlayerSelection {
    public static void main(String[] args) {

        String name;
        int age;
        float height;
        float weight;
        short jersey_number;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = input.nextLine();

        System.out.print("Enter your age: ");
        age = input.nextInt();

        System.out.print("Enter your height (in meters): ");
        height = input.nextFloat();

        System.out.print("Enter your weight (in pounds): ");
        weight = input.nextFloat();

        System.out.print("Enter your jersey number: ");
        jersey_number = input.nextShort();

        final double pound = 0.45359237;
        final short meter = 100;

        double newWeight = weight * pound;
        float newHeight = height * meter;
        int newWeights = (int) newWeight;


        String category;
        if (age < 20) {
            category = "Rising Star";
        } else if (age <= 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }

        String position;
        switch (jersey_number) {
            case 1:
                position = "Goalkeeper";
                break;
            case 2, 5:
                position = "Defender";
                break;
            case 6, 8:
                position = "Midfielder";
                break;
            case 7, 11:
                position = "Winger";
                break;
            case 9:
                position = "Striker";
                break;
            case 10:
                position = "Playmaker";
                break;
            default:
                position = "Unknown";
        }

        boolean isAttacker = position.equals("Striker") ||
                position.equals("Winger") ||
                position.equals("Playmaker");


        boolean eligible = (age > 18 && age < 35 && newWeight < 90);


        String lineup;
        if (age >= 20 && age <= 30) {
            if (newWeight < 80) {
                lineup = "Starting Lineup";
            } else {
                lineup = "Bench";
            }
        } else {
            lineup = "Bench";
        }


        String final_decision = eligible ? "Play" : "Rest";


        System.out.println("\n--- Player Report ---");
        System.out.println("Player: " + name);
        System.out.println("Age: " + age + " (" + category + ")");
        System.out.println("Height: " + newHeight + "cm");
        System.out.println("Weight: " + newWeights + "kg");
        System.out.println("Jersey: " + jersey_number);
        System.out.println("Position: " + position);
        System.out.println("Attacker jersey: " + (isAttacker ? "Yes" : "No"));
        System.out.println("Eligibility: " + (eligible ? "Eligible" : "Not Eligible"));
        System.out.println("Lineup Decision: " + lineup);
        System.out.println("Final Decision: " + final_decision);

        System.out.println("Unwanted Fall-through Demo");
        switch (jersey_number) {
            case 2:
                System.out.println("Defender");
            case 6:
                System.out.println("Midfielder");
            case 7:
                System.out.println("Winger");
                break;
            default:
                System.out.println("Other");
        }
    }

}
