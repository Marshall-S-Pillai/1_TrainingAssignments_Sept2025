package guvi;

import java.util.Scanner;

public class greatest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[3];
        System.out.println("Enter three numbers:");
        for (int i = 0; i < 3; i++) {
            numbers[i] = scanner.nextInt();
        }
        scanner.close();

        int greatest = numbers[0];
        for (int i = 1; i < 3; i++) {
            if (numbers[i] > greatest) {
                greatest = numbers[i];
            }
        }

        System.out.println("Greatest number is: " + greatest);
    }
}
