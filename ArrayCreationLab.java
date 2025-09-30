import java.util.Scanner;

public class ArrayCreationLab {
    
    public static void main(String[] args) {
        
        // Declare First, Initialise Later
        int[] scores;
        scores = new int[5];
        System.out.println(scores.length);

        // Declare and Initialize in One Line
        String[] colors = {"Red", "Green", "Blue"};
        for (String color : colors) {
            System.out.println(color);
        }

        // Fill Array by Index
        double[] prices = new double[3];
        prices[0] = 9.99;
        prices[1] = 14.5;
        prices[2] = 20.0;

        for (double price : prices) {
            System.out.print(price + " ");
        }

        // User Input for Size and Items
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nHow many favorite foods?");
        int size = scanner.nextInt();
        String[] foods = new String[size];

        scanner.nextLine();
        for (int i = 0; i < size; i++) {
            System.out.println("Enter food " + (i + 1) + ": ");
            String prompt = scanner.nextLine();
            foods[i] = prompt;
            
        }

        System.out.print("Your favorite foods are: ");
        for(int i = 0; i < foods.length; i++) {
            if ((i + 1) == foods.length) {
                System.out.print(foods[i]);
            } else {
                System.out.print(foods[i] + ", ");
            }
        }


    }

}
