import java.util.Scanner;

class SimpleNumbers {
    public static void main(String[] args) {

        int[] scores = {10, 20, 30, 40, 50};

        // Print elements
        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }

        // Calculate sum
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        System.out.println("The sum of all the elements is: " + sum);

        // Calculate average
        System.out.println("Average = " + (sum / scores.length));

        // Find highest and lowest
        int highest = scores[0];
        int lowest  = scores[0];

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        }

        System.out.println("The highest element is: " + highest);
        System.out.println("The lowest element is: " + lowest);
    }
}
