import java.util.Scanner;

public class FindMax {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++){
            System.out.print("Enter each array element one at a time: ");
            arr[i] = input.nextInt();
        }

        int maxValue = arr[0];
        int maxValueIndex = 0;
        for (int i = 1; i < n; i++){
            if (arr[i] > maxValue){
                maxValue = arr[i];
                maxValueIndex = i;
            }
        }

        System.out.println("Maximum value is " + maxValue);
        System.out.println("Index at which the maximum values occurs at is " + maxValueIndex);

        input.close();
    }
}