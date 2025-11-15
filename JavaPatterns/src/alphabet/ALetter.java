package alphabet;

import java.util.Scanner;

public class ALetter {

	static void patternA() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {
				if (row == 1 && col != 1 && col != 5 || col == 1 && row != 1 || row == 4 || col == 5 && row != 1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternB() {
		for (int row = 0; row < 7; row++) {
			for (int col = 0; col < 5; col++) {

				if (col == 0 || row == 0 && col != 4 || col == 4 && row != 0 && row != 3 && row != 6
						|| row == 3 && col != 4 || row == 6 && col != 4) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternC() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 && row != 1 && row != 7 || row == 1 && col != 1 || row == 7 && col != 1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternD() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (row == 1 && col != 5 || col == 1 || col == 5 && row != 1 && row != 7 || row == 7 && col != 5) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternE() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (row == 1 || row == 7 || row == 4 || col == 1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternF() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (row == 1 || row == 4 || col == 1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternG() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (row == 1 || col == 1 || row == 7 || row == 4 && col != 2 || col == 5 && row != 2 && row != 3) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternH() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 || row == 4 || col == 5) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternI() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (row == 1 || row == 7 || col == 3) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternJ() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (row == 1 || row == 7 && col != 4 && col != 5 || col == 3
						|| row == 6 && col != 2 && col != 4 && col != 5) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternK() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 || row + col == 6 || col - row == -2) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternM() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 || col == 5 || row + col == 6 && row <= 3 || col - row == 0 && row <= 3) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternN() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 7; col++) {

				if (col == 1 || col == 7 || row == col) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternO() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 && row != 1 && row != 7 || col == 5 && row != 1 && row != 7
						|| row == 1 && col != 1 && col != 5 || row == 7 && col != 1 && col != 5) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternP() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 && row != 1 || col == 5 && row != 1 && row != 4 && row != 5 && row != 6 && row != 7
						|| row == 1 && col != 1 && col != 5 || row == 4 && col != 5) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternQ() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 && row != 1 && row != 6 && row != 7 || col == 5 && row != 1 && row != 6
						|| row == 1 && col != 1 && col != 5 || row == 6 && col != 1 && col != 5
						|| row == 5 && col != 2 && col != 4) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternR() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 && row != 1 || col == 5 && row != 1 && row != 4 && row != 5 && row != 6 && row != 7
						|| row == 1 && col != 1 && col != 5 || row == 4 && col != 5 || row - col == 2) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternS() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (row == 1 || row == 7 || row == 4 || col == 1 && row <= 3 || col == 5 && row >= 4) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternT() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 7; col++) {

				if (row == 1 || col == 4) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternU() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 5; col++) {

				if (col == 1 && row != 7 || col == 5 && row != 7 || row == 7 && col != 1 && col != 5) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternV() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col < 14; col++) {

				if (row == col || row + col == 14) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternW() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 7; col++) {

				if (col == 1 || col == 7 || row + col == 8 && col <= 4 || col > 4 && row == col) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternX() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 7; col++) {

				if (row == col || row + col == 8) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternY() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 7; col++) {

				if (row == col && col <= 4 || row + col == 8 && col > 4 || col == 4 && row > 3) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	static void patternZ() {
		for (int row = 1; row <= 7; row++) {
			for (int col = 1; col <= 7; col++) {

				if (row == 1 || row == 7 | row + col == 8) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	public static void main(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//
////		 Ask user for the size of the array
//		System.out.print("Enter the number");
//
//		int n = scanner.nextInt();
//		System.out.println("The name is" + n);
//
//		int half;
//		patternA();
		patternB();
//		patternC();
//		patternD();
//		patternE();
//		patternF();
//		patternG();
//		patternH();
//		patternI();
//		patternJ();
//		patternK();
//		patternM();
//		patternN();
//		patternO();
//		patternP();
//		patternQ();
//		patternR();
//		patternS();
//		patternT();
//		patternU();
//		patternV();
//		patternW();
//		patternX();
//		patternY();
//		patternZ();

	}
}
