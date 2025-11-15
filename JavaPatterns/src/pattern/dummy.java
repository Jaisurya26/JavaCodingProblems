package pattern;

import java.util.Scanner;

public class dummy {

	static void Dummy(int n) {
		
		
		
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the size of the array: ");
		int size = scanner.nextInt();
		String nameget=scanner.nextLine();
		// Declare the array
		int[] numbers = new int[size];

		// Input array elements from user
		System.out.println("Enter " + size + " elements:");
		for (int i = 0; i < size; i++) {
			numbers[i] = scanner.nextInt();
		}

		// Print the array elements
		System.out.println("Array elements:");

		for (int num : numbers) {
			System.out.println("The num will do a patterns for it " + num + " ");
			Dummy(num);
		}

		// Calling the method

	}
}
