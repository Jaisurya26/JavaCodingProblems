package pattern;

import java.util.Scanner;

public class Characters {
	private static void patternA(int n) {
//	---------------------------------------------------------------------------------
//	@@@@Pattern 1 

//		AAAAA 
//		BBBBB 
//		CCCCC 
//		DDDDD 
//		EEEEE 

		for (int row = 0, p = 'A'; row < n; row++, p++) {
			for (int col = 0; col < n; col++) {
				System.out.print((char) p);
			}
			System.out.println(" ");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void patternAOtherMethod(int n) {

//		@@@@Pattern 1 
//			
//	    AAAAA 
//		BBBBB 
//		CCCCC 
//		DDDDD 
//		EEEEE 

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col < n; col++) {
				System.out.print((char) (character + row));

			}
			System.out.println(" ");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern2(int n) {

//		@@@@Pattern 2 

//		ABCDE 
//		ABCDE 
//		ABCDE 
//		ABCDE 
//		ABCDE 

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col < n; col++) {
				System.out.print((char) (character + col));

			}
			System.out.println(" ");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern3(int n) {

//		@@@@Pattern 3

//		        65=A 66=B 67=C 68=D 69=E 70=F 71=G 72=H 73=I 74=J  
//				75=K 76=L 77=M 78=N 79=O 80=P 81=Q 82=R 83=S 84=T  
//				85=U 86=V 87=W 88=X 89=Y 90=Z 91=[ 92=\ 93=] 94=^  
//				95=_ 96=` 97=a 98=b 99=c 100=d 101=e 102=f 103=g 104=h  
//				105=i 106=j 107=k 108=l 109=m 110=n 111=o 112=p 113=q 114=r  
//				115=s 116=t 117=u 118=v 119=w 120=x 121=y 122=z 123={ 124=|  
//				125=} 126=~ 127= 128= 129= 130= 131= 132= 133= 134=  
//				135= 136= 137= 138= 139= 140= 141= 142= 143= 144=  
//				145= 146= 147= 148= 149= 150= 151= 152= 153= 154=  
//				155= 156= 157= 158= 159= 160=  161=¡ 162=¢ 163=£ 164=¤  

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col < n; col++) {

				System.out.print(character + "=" + (char) (character++) + " ");

			}
			System.out.println(" ");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern4(int n) {

//		@@@@Pattern 4

//		ABCDEFGHIJ 
//		KLMNOPQRST 
//		UVWXYZ**** 
//		********** 
//		********** 
//		********** 
//		********** 
//		********** 
//		********** 
//		********** 

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col < n; col++) {

				if ((char) character >= 91) {
					System.out.print("*");
				} else {
					System.out.print((char) character++);
				}
			}
			System.out.println(" ");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern5(int n) {

//		@@@@Pattern 5

//		A
//		BC
//		DEF
//		GHIJ
//		KLMNO

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col <= row; col++) {

				System.out.print((char) character++);

			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern6(int n) {

//		@@@@Pattern 6

//		A
//		BB
//		CCC
//		DDDD
//		EEEEE

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col <= row; col++) {

				System.out.print((char) (character + row));

			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern7(int n) {

//		@@@@Pattern 7
//		A
//		AB
//		ABC
//		ABCD
//		ABCDE

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col <= row; col++) {

				System.out.print((char) (character + col));

			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern8(int n) {

//		@@@@Pattern 8
//		    A
//		   AB
//		  ABC
//		 ABCD
//		ABCDE

		int character = 65;
		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {

				System.out.print((char) (character + col));

			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern9(int n) {

//		@@@@Pattern 9
//	     A
//	    BBB
//	   CCCCC
//	  DDDDDDD
//	 EEEEEEEEE

		int character = 65;
		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
			}
			character++;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern10(int n) {

//		@@@@Pattern 10

//		    A
//		   BCD
//		  EFGHI
//		 JKLMNOP
//		QRSTUVWXY

		int character = 65;
		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
				character++;
			}

			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern11(int n) {

//		@@@@Pattern 11

//		    A
//		   ABA
//		  ABCBA
//		 ABCDCBA
//		ABCDEDCBA

		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col <= row) {
					System.out.print((char) ++character);

				} else {
					System.out.print((char) --character);
				}
			}

			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern12(int n) {

//		@@@@Pattern 12

//		ABCDEDCBA
//		 ABCDCBA
//		  ABCBA
//		   ABA
//		    A
//		
		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col <= row) {
					System.out.print((char) ++character);

				} else {
					System.out.print((char) --character);
				}
			}

			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern13(int n) {

//		@@@@Pattern 12

//		    A
//		   ABA
//		  ABCBA
//		 ABCDCBA
//		ABCDEDCBA
//		 ABCDCBA
//		  ABCBA
//		   ABA
//		    A
		for (int row = 1; row < n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col <= row) {
					System.out.print((char) ++character);

				} else {
					System.out.print((char) --character);
				}
			}

			System.out.println("");
		}
		for (

				int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col <= row) {
					System.out.print((char) ++character);

				} else {
					System.out.print((char) --character);
				}
			}

			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern14(int n) {

//		@@@@Pattern 14
//	     A
//	    B C
//	   D   E
//	  F     G
//	 H       I
//	  J     K
//	   L   M
//	    N O
//	     P
		int character = 65;
		for (int row = 1; row <= 2 * n - 1; row++) {
			int rowchange = row > n ? n * 2 - row : row;
			for (int space = 1; space <= n - rowchange; space++) {
				System.out.print(" ");
			}
			for (int star = 1; star <= 2 * rowchange - 1; star++) {
				if (star == 1 || star == 2 * rowchange - 1) {
					System.out.print((char) character++);
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern15(int n) {

//		@@@@Pattern 15
//		    A
//		   A A
//		  A   A
//		 A     A
//		A       A
//		 A     A
//		  A   A
//		   A A
//		    A
		int character = 65;
		for (int row = 1; row <= 2 * n - 1; row++) {
			int rowchange = row > n ? n * 2 - row : row;
			for (int space = 1; space <= n - rowchange; space++) {
				System.out.print(" ");
			}
			for (int star = 1; star <= 2 * rowchange - 1; star++) {
				if (star == 1 || star == 2 * rowchange - 1) {
					System.out.print("A");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern16(int n) {

//		@@@@Pattern 16

//	     A
//	    ABC
//	   ABCDE
//	  ABCDEFG
//	 ABCDEFGHI

		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col <= 2 * row - 1) {
					System.out.print((char) ++character);

				}
			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern17(int n) {

//		@@@@Pattern 17

//		ABCDEFGHI
//		 ABCDEFG
//		  ABCDE
//		   ABC
//		    A

		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col <= 2 * row - 1) {
					System.out.print((char) ++character);

				}
			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern18(int n) {

//		@@@@Pattern 18

//		A       A
//		 A     A
//		  A   A
//		   A A
//		    A
//		   A A
//		  A   A
//		 A     A
//		A       A
		for (

				int row = n; row > 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col == 2 * row - 1) {
					System.out.print("A");

				} else {
					System.out.print(" ");
				}
			}

			System.out.println("");
		}
		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col == 2 * row - 1) {
					System.out.print("A");

				} else {
					System.out.print(" ");
				}
			}

			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern19(int n) {

//		@@@@Pattern 19

//		AAAAAAAAA
//		 A     A
//		  A   A
//		   A A
//		    A
//		   A A
//		  A   A
//		 A     A
//		AAAAAAAAA
		for (

				int row = n; row > 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col == 2 * row - 1 || row == n) {
					System.out.print("A");

				} else {
					System.out.print(" ");
				}
			}

			System.out.println("");
		}
		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col == 2 * row - 1 || row == n) {
					System.out.print("A");

				} else {
					System.out.print(" ");
				}
			}

			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern20(int n) {

//		@@@@Pattern 20

//		AAAAA
//		 BBBB
//		  CCC
//		   DD
//		    E
		int character = 65;
		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {

				System.out.print((char) (character));

			}
			character++;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern21(int n) {

//		@@@@Pattern 21
//		AAAAAAAAA
//		 BBBBBBB
//		  CCCCC
//		   DDD
//		    E

		int character = 65;
		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
			}
			character++;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern22(int n) {

//		@@@@Pattern 22
//		E
//		DD
//		CCC
//		BBBB
//		AAAAA
		int character = 69;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col <= row; col++) {

				System.out.print((char) (character - row));

			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern23(int n) {

//		@@@@Pattern 23
//	      E
//	     DD
//	    CCC
//	   BBBB
//	  AAAAA
		int character = 69;
		for (int row = 0; row < n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col <= row; col++) {

				System.out.print((char) (character - row));

			}
			System.out.println("");
		}
	}

	// ------------------------------------------------------------------------------------------------
	private static void pattern24(int n) {
		// @@@@Pattern 24

//		EEEEE
//		 DDDD
//		  CCC
//		   BB
//		    A
		int character = 70;
		for (int row = 1; row <= n; row++) {
			int colTimes = n - row + 1;
			for (int space = 1; space <= n - colTimes; space++) {
				System.out.print(" ");
			}
			for (int star = 1; star <= colTimes; star++) {
				System.out.print((char) (character - row));

			}
			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------
	private static void pattern25(int n) {

//		@@@@Pattern 25

//		    E
//		   DDD
//		  CCCCC
//		 BBBBBBB
//		AAAAAAAAA

		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 70;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col <= 2 * row - 1) {
					System.out.print((char) (character - row));

				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern26(int n) {

//		@@@@Pattern 26

//		EEEEEEEEE
//		 DDDDDDD
//		  CCCCC
//		   BBB
//		    A
		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col <= 2 * row - 1) {
					System.out.print((char) (character + row));

				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern27(int n) {

//		@@@@Pattern 27

//		AAAAAAAAA
//		 BBBBBBB
//		  CCCCC
//		   DDD
//		    E	
		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 65;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col <= 2 * row - 1) {
					System.out.print((char) (character + n - row));

				} else {
					System.out.print(" ");
				}

			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern28(int n) {

//		@@@@Pattern 28
//		A
//		CC
//		EEE
//		GGGG
//		IIIII

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col <= row; col++) {

				System.out.print((char) (character));

			}
			character += 2;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern29(int n) {

//		@@@@Pattern 28
//		A
//		BB
//		AAA
//		BBBB
//		AAAAA
//		BBBBBB
		int character = 65;
		for (int row = 0; row <= n; row++) {
			for (int col = 0; col <= row; col++) {
				if (row % 2 == 0) {
					System.out.print((char) (character));
				} else {
					System.out.print((char) (character + 1));
				}

			}

			System.out.println("");
		}
	}

	// ------------------------------------------------------------------------------------------------
	private static void pattern30(int n) {
		// @@@@Pattern 24

//		ZZZZZ
//		 OOOO
//		  ZZZ
//		   OO
//		    Z
		int character = 90;
		for (int row = 1; row <= n; row++) {
			int colTimes = n - row + 1;
			for (int space = 1; space <= n - colTimes; space++) {
				System.out.print(" ");
			}
			for (int star = 1; star <= colTimes; star++) {
				if (row % 2 == 0) {
					System.out.print("O");
				} else {
					System.out.print((char) (character));
				}

			}
			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------
	private static void pattern31(int n) {

//		@@@@Pattern 12

//		    A
//		   BBB
//		  CCCCC
//		 DDDDDDD
//		EEEEEEEEE
//		    F
//		   GGG
//		  HHHHH
//		 IIIIIII
//		JJJJJJJJJ
//		    K
//		   LLL
//		  MMMMM
//		 NNNNNNN
//		OOOOOOOOO
		int character = 65;
		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
			}
			character++;
			System.out.println("");
		}
		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
			}
			character++;
			System.out.println("");
		}
		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
			}
			character++;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern32(int n) {

//		@@@@Pattern 12

//	     A
//	    BBB
//	   CCCCC
//	  DDDDDDD
//	 EEEEEEEEE
//	  FFFFFFF
//	   GGGGG
//	    HHH
//	     I

		int character = 65;
		for (int row = 1; row < n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
			}
			character++;
			System.out.println("");
		}
		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}

			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
			}
			character++;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern33(int n) {

//		@@@@Pattern 33

//		    A
//		   BBB
//		  CCCCC
//		 DDDDDDD
//		EEEEEEEEE
//		 DDDDDDD
//		  CCCCC
//		   BBB
//		    A
//		
		int character = 65;
		for (int row = 1; row < n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character));
			}
			character++;
			System.out.println("");
		}
		int character1 = 69;
		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}

			for (int col = 0; col < 2 * row - 1; col++) {

				System.out.print((char) (character1));
			}
			character1--;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern34(int n) {

//		@@@@Pattern 28
//		A
//		AB
//		ABC
//		ABCD
//		ABCDE

		int character = 65;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col <= row; col++) {

				System.out.print((char) (character + col));

			}

			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern35(int n) {

//		@@@@Pattern 28
//		ABCDE
//		 ABCD
//		  ABC
//		   AB
//		    A
		int character = 65;
		for (int row = n; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {

				System.out.print((char) (character + col));

			}

			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------
	private static void pattern36(int n) {

//		@@@@Pattern 36

//		    A
//		   ABC
//		  ABCDE
//		 ABCDEFG
//		ABCDEFGHI
//		 ABCDEFG
//		  ABCDE
//		   ABC
//		    A

		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col <= 2 * row - 1) {
					System.out.print((char) ++character);

				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
		for (int row = n - 1; row >= 1; row--) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 64;
			for (int col = 1; col <= 2 * row - 1; col++) {
				if (col == 1 || col <= 2 * row - 1) {
					System.out.print((char) ++character);

				} else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}

	}

	// ------------------------------------------------------------------------------------------------
	private static void pattern37(int n) {

//		A        A
//		AB      AB
//		ABC    ABC
//		ABCD  ABCD
//		ABCDEABCDE
//		ABCD  ABCD
//		ABC    ABC
//		AB      AB
//		A        A

		for (int row = 1; row <= 2 * n - 1; row++) {
			int rowChange = row > n ? 2 * n - row : row;
			int character = 65;
			int character1 = 65;
			for (int col = 1; col <= 2 * n; col++) {
				if (col <= rowChange) {
					System.out.print((char) character);

				} else if (col > (2 * n) - (rowChange)) {

					System.out.print((char) (character1++));

				} else {
					System.out.print(" ");
				}
				character++;

			}

			System.out.println("");
		}

	}

	// ------------------------------------------------------------------------------------------------
	private static void pattern38(int n) {

//		A        J
//		AB      IJ
//		ABC    HIJ
//		ABCD  GHIJ
//		ABCDEFGHIJ
//		ABCD  GHIJ
//		ABC    HIJ
//		AB      IJ
//		A        J

		for (int row = 1; row <= 2 * n - 1; row++) {
			int rowChange = row > n ? 2 * n - row : row;
			int character = 65;
			int character1 = 65;
			for (int col = 1; col <= 2 * n; col++) {
				if (col <= rowChange) {
					System.out.print((char) character);

				} else if (col > (2 * n) - (rowChange)) {

					System.out.print((char) (character1));

				} else {
					System.out.print(" ");
				}
				character++;
				character1++;
			}

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------
	private static void pattern39(int n) {

//		@@@@Pattern 28
//		E
//		ED
//		EDC
//		EDCB
//		EDCBA

		int character = 69;
		for (int row = 0; row < n; row++) {
			for (int col = 0; col <= row; col++) {

				System.out.print((char) (character - col));

			}

			System.out.println("");
		}
	}
//	----------------------------------------------------------------------------------------

	private static void pattern40(int n) {
		// @@@@Pattern 24

//		EDCBA
//		 EDCB
//		  EDC
//		   ED
//		    E
		int character = 70;
		for (int row = 1; row <= n; row++) {
			int colTimes = n - row + 1;
			for (int space = 1; space <= n - colTimes; space++) {
				System.out.print(" ");
			}
			for (int star = 1; star <= colTimes; star++) {
				System.out.print((char) (character - star));

			}

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------

	private static void pattern41(int n) {
		// @@@@Pattern 24

//		EDCBA
//		 DCBA
//		  CBA
//		   BA
//		    A
		int character = 69;
		int character1 = 69;
		for (int row = 1; row <= n; row++) {
			int colTimes = n - row + 1;
			for (int space = 1; space <= n - colTimes; space++) {
				System.out.print(" ");
			}
			for (int star = 0; star < colTimes; star++) {
				System.out.print((char) (character--));

			}
			character1--;
			character = character1;
			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------
	private static void pattern42(int n) {

//		@@@@Pattern 16

//	     A
//	    ABA
//	   ABCBA
//	  ABCDCBA
//	 ABCDEDCBA

		for (int row = 1; row <= n; row++) {
			for (int space = 1; space <= n - row; space++) {
				System.out.print(" ");
			}
			int character = 65;
			for (int col = 1; col <= row; col++) {

				System.out.print((char) character++);

			}
			int character1 = 65;
			for (int col = row; col > 1; col--) {
				System.out.print((char) (character1 + col - 2));

			}
			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------
	private static void pattern43(int n) {

//		s
//		uu
//		rrr
//		yyyy
//		aaaaa

		Scanner scanner = new Scanner(System.in);

		// Ask user for the name
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
		for (int i = 0; i < len; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print(nameget.charAt(i));
			}
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------

	private static void pattern44(int n) {
		// @@@@Pattern 24

//	     s
//	    su
//	   sur
//	  sury
//	 surya

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
//		int n=5;

		for (int row = 1; row <= len; row++) {
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {

				System.out.print(nameget.charAt(col));

			}

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------

	private static void pattern45(int n) {
		// @@@@Pattern 24

//		surya
//		 sury
//		  sur
//		   su
//		    s

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
//		int n=5;

		for (int row = len; row >= 1; row--) {
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {

				System.out.print(nameget.charAt(col));

			}

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------	

	private static void pattern46(int n) {
		// @@@@Pattern 24

//	     s
//	    uu
//	   rrr
//	  yyyy
//	 aaaaa

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
//		int n=5;
		for (int row = 1; row <= len; row++) {
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {
				int value = 0;
				System.out.print(nameget.charAt(row - 1));

			}

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------	

	private static void pattern47(int n) {
		// @@@@Pattern 24
//		aaaaa
//		 yyyy
//		  rrr
//		   uu
//		    s

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
//		int n=5;
		for (int row = len; row >= 0; row--) {
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {
				int value = 0;
				System.out.print(nameget.charAt(row - 1));

			}

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------	

	private static void pattern48(int n) {
		// @@@@Pattern 24
//		sssss
//		 uuuu
//		  rrr
//		   yy
//		    a

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
		int value = 0;
//		int n=5;
		for (int row = len; row >= 0; row--) {
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {

				System.out.print(nameget.charAt(value));

			}
			value += 1;

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------	
	private static void pattern49(int n) {
		// @@@@Pattern 21

//	     s
//	    uuu
//	   rrrrr
//	  yyyyyyy
//	 aaaaaaaaa

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
		int value = 0;
		for (int row = 1; row <= len; row++) {
//		    int colTimes = n-1;
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int star = 1; star <= 2 * row - 1; star++) {
				System.out.print(nameget.charAt(value));

			}
			value += 1;
			System.out.println("");
		}
	}

//----------------------------------------------------------------------------------------	
	private static void pattern50(int n) {

		// @@@@Pattern 24

//		a
//		yy
//		rrr
//		uuuu
//		sssss

		Scanner scanner = new Scanner(System.in);

		// Ask user for the name
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
		int value = len;
		for (int i = 0; i < len; i++) {
			for (int j = 0; j <= i; j++) {

				System.out.print(nameget.charAt(value - 1));
			}
			value--;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------	
	private static void pattern51(int n) {
		// @@@@Pattern 21

//	     a
//	    yyy
//	   rrrrr
//	  uuuuuuu
//	 sssssssss

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
		int value = len;
		for (int row = 1; row <= len; row++) {
//		    int colTimes = n-1;
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int star = 1; star <= 2 * row - 1; star++) {
				System.out.print(nameget.charAt(value - 1));

			}
			value--;
			System.out.println("");
		}
	}

	// ----------------------------------------------------------------------------------------
	private static void pattern52(int n) {

		// @@@@Pattern 24

//		s
//		su
//		sur
//		sury
//		surya

		Scanner scanner = new Scanner(System.in);

		// Ask user for the name
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
		int value = len;
		for (int i = 0; i < len; i++) {
			for (int j = 0; j <= i; j++) {

				System.out.print(nameget.charAt(j));
			}
			value--;
			System.out.println("");
		}
	}

//	----------------------------------------------------------------------------------------	

	private static void pattern53(int n) {
		// @@@@Pattern 24

//	     s
//	    su
//	   sur
//	  sury
//	 surya

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
//		int n=5;
		for (int row = 1; row <= len; row++) {
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {
				int value = 0;
				System.out.print(nameget.charAt(col));

			}

			System.out.println("");
		}

	}

	// ----------------------------------------------------------------------------------------
	private static void pattern54(int n) {

		// @@@@Pattern 24

//		a
//		ay
//		ayr
//		ayru
//		ayrus

		Scanner scanner = new Scanner(System.in);

		// Ask user for the name
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();

		for (int i = 0; i < len; i++) {
			int value = len - 1;
			for (int j = 0; j <= i; j++) {

				System.out.print(nameget.charAt(value--));

			}

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------	

	private static void pattern55(int n) {
		// @@@@Pattern 24
//		ayrus
//		 ayru
//		  ayr
//		   ay
//		    a

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
		for (int row = len; row >= 0; row--) {
			int value = len - 1;
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 0; col < row; col++) {

				System.out.print(nameget.charAt(value));
				value--;

			}

			System.out.println("");
		}

	}

//	----------------------------------------------------------------------------------------	

	private static void pattern56(int n) {
		// @@@@Pattern 24
//		ayrus
//		 yrus
//		  rus
//		   us
//		    s

		Scanner scanner = new Scanner(System.in);

		// Ask user for the size of the array
		System.out.print("Enter the name");

		String nameget = scanner.nextLine();
		System.out.println("The name is" + nameget);

		int len = nameget.length();
		
		for (int row = len; row >= 0; row--) {
			int value = len - 1;
			for (int space = 1; space <= len - row; space++) {
				System.out.print(" ");
			}
			for (int col = 1; col <= row; col++) {

				System.out.print(nameget.charAt(row-col));

			}
			System.out.println("");
		}

	}

	// ----------------------------------------------------------------------------------------
	public static void main(String[] args) {

		int array[] = { 5 };

		for (int number : array) {
			System.out.println("Test case n -----------------" + number);
			pattern56(number);
		}
	}

}
