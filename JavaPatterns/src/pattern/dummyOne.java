package pattern;

import java.util.Scanner;

public class dummyOne {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();

//		for (int i = 0; i < len; i++) {
//			for (int j = 0; j <= i; j++) {
//				System.out.print(nameget.charAt(i));
//			}
//			System.out.println("");
//		}

		for (int row = 1; row <=len; row++) {
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {
				int value = 0;
				System.out.print(nameget.charAt(row-1));

			}

			
			System.out.println("");
		}
	}

}
