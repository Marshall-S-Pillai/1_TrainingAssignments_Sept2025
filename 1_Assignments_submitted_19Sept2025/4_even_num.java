package guvi;

public class even_num {

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void main(String[] args) {
        int[][] numbers = {
            {12, 7, 9},
            {4, 6, 15}
        };

        int evenSum = 0;

        System.out.println("All numbers in the 2D array:");
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                int num = numbers[i][j];
                System.out.print(num + " ");
                if (isEven(num)) {
                    System.out.println("-> Even");
                    evenSum += num;
                }
            }
            System.out.println();
        }

        System.out.println("Sum of even numbers: " + evenSum);
    }
}
