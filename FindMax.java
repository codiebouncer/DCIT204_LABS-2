import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            numbers[i] = input.nextInt();
        }

        int largest = numbers[0];
        int index = 0;

        for (int i = 0; i < size; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
                index = i;
            }
        }

        System.out.println();
        System.out.println("The largest value is: " + largest);
        System.out.println("The index of the largest value is: " + index);

        input.close();
    }
}