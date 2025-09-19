package guvi;

public class single_dimensional_array {

    public static void main(String[] args) {
        int[] numbers = {5, 2, 9, 11, 7};
        int greatest = numbers[0];
        for (int a=0;a<=4;a++)
        {
        	if(numbers[a]>greatest)
        		greatest = numbers[a];
        }
        System.out.println("greatest: " + greatest);
    }
}
