package alphabet;

import java.util.Scanner;

public class NumberProgram {

	private static int GCD(int number1, int number2) {

		int gcd = 0;

		for (int i = 1; i <= number1 && i <= number2; i++) {
			if (number1 % i == 0 && number2 % i == 0) {
				gcd = i;
			}
		}
		System.out.println("The GCD is" + gcd);
		return gcd;
	}

	static void GCDWithEuclideanAlgorithm(int number1, int number2) {
		int temp = 0;
		while (number2 != 0) {
			temp = number2;
			number2 = number1 % number2;
			number1 = temp;
		}

		int GCD = temp;
		System.out.print("The Gcd is" + temp);

	}

	static void LargestOfTwoNumber(int number1, int number2) {
		if (number1 > number2) {
			System.out.println("The Largest Number is" + number1);
		} else if (number2 > number1) {
			System.out.println("The Largest Number is" + number2);
		} else {
			System.out.println("Both are equal");
		}

	}

	static void LargestOfTwoNumberUsingTernaryOp(int number1, int number2) {
		if (number1 == number2) {
			System.out.println("Both are equal");
		} else {
			int largest = (number1 > number2) ? number1 : number2;
			System.out.println("The Largest Number is" + largest);
		}

	}

	static void LargestOfThreeNumber(int number1, int number2) {
		int number3 = 40;
		if (number1 > number2 && number1 > number3) {
			System.out.println("The Largest number is first no : " + number1);
		} else if (number2 > number1 && number2 > number3) {
			System.out.println("The Largest Number is second no : " + number2);
		} else if (number3 > number1 && number3 > number2) {
			System.out.println("The Largest Number is third no : " + number3);
		}

	}

	static void LargestOfThreeNumberUsingTernaryOp(int number1, int number2) {
		int number3 = 40;
		int largest = (number1 > number2 && number1 > number3) ? number1
				: (number2 > number1 && number2 > number3) ? number2 : number3;
		System.out.println("The Largest Number is : " + largest);

	}

	static void SmallestOfThreeNumberUsingTernaryOp(int number1, int number2) {
		int number3 = 40;
		int largest = (number1 < number2 && number1 < number3) ? number1
				: (number2 < number1 && number2 < number3) ? number2 : number3;
		System.out.println("The Largest Number is : " + largest);

	}

	static void LCM(int number1, int number2) {
		int value = GCD(number1, number2);
		int lcm = number1 * number2 / value;
		System.out.println("The LCM is" + lcm);

	}

	static void ProfitOrLoss(int number1, int number2) {
		int actualPrice = number1;
		int sellingPrice = number2;
		if (sellingPrice > actualPrice) {
			int profit = sellingPrice - actualPrice;
			System.out.println("The Profit is" + profit);
		} else if (sellingPrice < actualPrice) {
			int loss = actualPrice - sellingPrice;
			System.out.println("The Loss is" + loss);
		} else {

			System.out.println("No Profit Or Loss");
		}

	}

	static void PrintNumberFromOneTo100WithoutUsingLoops(int number1) {
//		if (number1 <= 100) {
//			System.out.print(number1 + " ");
//			PrintNumberFromOneTo100WithoutUsingLoops(number1 + 1);
//		}
		if (number1 > 0) {
			System.out.print(number1 + " ");
			PrintNumberFromOneTo100WithoutUsingLoops(number1 - 1);
		}

	}

//=====================================================================================================================
	double real, imaginary;

	public NumberProgram(double r, double i) {
		this.real = r;
		this.imaginary = i;
	}

	public void showC() {
		System.out.print(this.real + " +i" + this.imaginary);
	}

	static void AddTwoComplexNumber() {

		NumberProgram bLetter = new NumberProgram(10.4, 36.6);
		NumberProgram bLetter2 = new NumberProgram(30.6, 20);

		System.out.print("first Complex number: ");
		bLetter.showC();

		System.out.print("\nSecond Complex number: ");
		bLetter2.showC();
		NumberProgram sum = sum(bLetter, bLetter2);
		System.out.println("\nAddition is :");
		sum.showC();
	}

	private static NumberProgram sum(NumberProgram bLetter, NumberProgram bLetter2) {
		// TODO Auto-generated method stub
		NumberProgram bLetter3 = new NumberProgram(0, 0);
		bLetter3.real = bLetter.real + bLetter2.real;
		bLetter3.imaginary = bLetter.imaginary + bLetter2.imaginary;

		return bLetter3;
	}

	// =====================================================================================================================
	static int FindCube(int number1) {
		int cubeNumber;

		cubeNumber = number1 * number1 * number1;
		System.out.println("\n The Cube of a Given Number  " + number1 + "  =  " + cubeNumber);
		return cubeNumber;

	}

	static void CompoundInterest() {

		Scanner sc = new Scanner(System.in);
		double PAmount, ROI, TimePeriod, FutureCI, CI;
		sc = new Scanner(System.in);

		System.out.print(" Please Enter the Principal Amount : ");
		PAmount = sc.nextDouble();

		System.out.print(" Please Enter the Rate Of Interest : ");
		ROI = sc.nextDouble();

		System.out.print(" Please Enter the Time Period in Years : ");
		TimePeriod = sc.nextDouble();

		FutureCI = PAmount * (Math.pow((1 + ROI / 100), TimePeriod));
		CI = FutureCI - PAmount;

		System.out.println("\n The Future for Principal Amount " + PAmount + " is = " + FutureCI);
		System.out.println(" The Actual for Principal Amount " + PAmount + " is = " + CI);
	}

	public static void main(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//
//		// Ask user for the size of the array
//		System.out.print("Enter the number");
//
//		int number1 = scanner.nextInt();
//		System.out.println("The number one is" + number1);

//		int number2 = scanner.nextInt();
//		System.out.println("The number two is" + number2);

//		GCD(number1, number2);
//		GCDWithEuclideanAlgorithm(number1, number2);
//		LargestOfTwoNumber(number1, number2);
//		LargestOfTwoNumberUsingTernaryOp(number1, number2);
//		LargestOfThreeNumber(number1, number2);
//		LargestOfThreeNumberUsingTernaryOp(number1, number2);
//		SmallestOfThreeNumberUsingTernaryOp(number1, number2);
//		LCM(number1, number2);
//		ProfitOrLoss(number1, number2);
//		PrintNumberFromOneTo100WithoutUsingLoops(number1);
//		AddTwoComplexNumber();
//		FindCube(number1);
		CompoundInterest();
	}
}
