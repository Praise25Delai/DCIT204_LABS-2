import java.util.Scanner;

public class PairSum {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int size = input.nextInt();

        int[] arr = new int[size];

        for (int i = 0; i < size; i++){
            System.out.print("Enter each element of the array: ");
            arr[i] = input.nextInt();
        }

        System.out.print("Enter the Target Sum: ");
        int targetSum = input.nextInt();

        for (int i = 0; i < arr.length; i++){
            for (int j = i + 1; j < arr.length; j++){
                if (arr[i] + arr[j] == targetSum){
                    System.out.println("Both indices are: " + i + "and " + j);
                    System.out.println("i: " + arr[i] + " and " + "j: " + arr[j]);
                    System.out.println("The equation: " + (arr[i] + arr[j]) + " = " + targetSum);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No pair exists");
        }

        input.close();
    }
}