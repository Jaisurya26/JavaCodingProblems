package pattern;

public class Patterns {
	public static void patternA(int n) {

//	------------------------------------------------------------------------------------
//	@@@@Pattern 1 

//	  *****
//    *****
//    *****
//    *****
//    *****
//	for(int row=1; row<=n; row++) {
//		for(int col=1;col<=n;col++) {
//			System.out.print("*");
//		}
//		System.out.println(" ");
//	}
//	}

//	----------------------------------------------------------------------------------------

//	@@@@Pattern 2

//	  1 1 1 1
//    2 2 2 2
//    3 3 3 3
//    4 4 4 4

//	for(int row=1; row<=n; row++) {
//		for(int col=1;col<=n;col++) {
//			System.out.print("  "+row);
//		}
//		System.out.println(" ");
//	}
//}

//--------------------------------------------------------------------------------------------

//	@@@@Pattern 3

//	  *
//    **
//    ***
//    ****
//    *****

//	for(int row=1; row<=n; row++) {
//	for(int col=1;col<=row;col++) {
//		System.out.print("*");
//	}
//	System.out.println(" ");
//}
//}

//	------------------------------------------------------------------------------------------

//	@@@@Pattern 4

//	  1 
//	  2  2 
//	  3  3  3 
//	  4  4  4  4 
//	  5  5  5  5  5

//	for(int row=1; row<=n; row++) {
//	for(int col=1;col<=row;col++) {
//		System.out.print("  "+row);
//	}
//	System.out.println(" ");
//}
//}

		// ------------------------------------------------------------------------------------------

//	@@@@Pattern 5

//	  1
//    1 2
//    1 2 3
//    1 2 3 4
//    1 2 3 4 5 

//		for(int row=1; row<=n; row++) {
//		for(int col=1;col<=row;col++) {
//			System.out.print(""+col);
//		}
//		System.out.println("");
//	}
//	}

//-----------------------------------------------------------------------------------------------------

//	@@@@Pattern 6

//	 1
//	 0 0
//	 1 1 1
//	 0 0 0 0
//	 1 1 1 1 1

//	    int printValue;
//		for(int row=1; row<=n; row++) {
//			printValue=row%2==0?0:1;
//		for(int col=1;col<=row;col++) {
//			
//			System.out.print(" "+printValue);
//
//		}
//		System.out.println("");
//	}
//	}

//-----------------------------------------------------------------------------------------------------

//@@@@Pattern 7  

//0
//1 1
//0 0 0
//1 1 1 1
//0 0 0 0 0

//	int printValue;
//	for(int row=1; row<=n; row++) {
//		printValue=row%2==0?1:0;
//	for(int col=1;col<=row;col++) {
//		
//		System.out.print(" "+printValue);
//
//	}
//	System.out.println("");
//}
//}

//---------------------------------------------------------------------------------------------------------

//@@@@Pattern 8  

//	 0
//	 1 0
//	 0 1 0
//	 1 0 1 0
//	 0 1 0 1 0

//int printValue;
//for(int row=1; row<=n; row++) {
//	printValue=row%2==0?1:0;
//for(int col=1;col<=row;col++) {
//	
//	System.out.print(" "+printValue);
//	printValue=printValue== 0 ? 1 : 0;
//}
//System.out.println("");
//}
//}

//---------------------------------------------------------------------------------------------------------

//@@@@Pattern 9  

//1
//0 1
//1 0 1
//0 1 0 1
//1 0 1 0 1
//int printValue;
//for(int row=1; row<=n; row++) {
//	printValue=row%2==0?0:1;
//for(int col=1;col<=row;col++) {
//	
//	System.out.print(" "+printValue);
//	printValue=printValue== 0 ? 1 : 0;
//}
//System.out.println("");
//}
//}

//---------------------------------------------------------------------------------------------------------

//@@@@Pattern 10

//1 0 1 0 1
//0 1 0 1 0
//1 0 1 0 1
//0 1 0 1 0
//1 0 1 0 1

//int printValue;
//for(int row=1; row<=n; row++) {
//	printValue=row%2==0?0:1;
//for(int col=1;col<=n;col++) {
//	
//	System.out.print(" "+printValue);
//	printValue=printValue== 0 ? 1 : 0;
//}
//System.out.println("");
//}
//}

//------------------------------------------------------------------------------------------------
//@@@@Pattern 10

//	 0 1 0 1 0
//	 1 0 1 0 1
//	 0 1 0 1 0
//	 1 0 1 0 1
//	 0 1 0 1 0

//int printValue;
//for(int row=1; row<=n; row++) {
//	printValue=row%2==0?1:0;
//for(int col=1;col<=n;col++) {
//	
//	System.out.print(" "+printValue);
//	printValue=printValue== 0 ? 1 : 0;
//}
//System.out.println("");
//}
//}

//------------------------------------------------------------------------------------------------
//@@@@Pattern 11

//1
//2  3
//4  5  6
//7  8  9  10
//11 12 13 14 15

//int printValue = 1;
//for(int row=1; row<=n; row++) {
////	printValue=row%2==0?1:0;
//for(int col=1;col<=row;col++) {
//	
//	System.out.print(" "+printValue++);
////	printValue=printValue== 0 ? 1 : 0;
//}
//System.out.println("");
//}
//}

//------------------------------------------------------------------------------------------------
//@@@@Pattern 12

//	*****
//	****
//	***
//	**
//	*

//First method

//for(int row=1; row<=n; row++) {
//	
//for(int col=n;col>=row;col--) {
//	
//	System.out.print("*");
//
//}
//System.out.println("");
//}
//}

//	Second method

//for(int row=1; row<=n; row++) {
//for(int col=1;col<=n-row+1;col++) {
//	
//	System.out.print("*");
//
//}
//System.out.println("");
//}
//}

//------------------------------------------------------------------------------------------------
//@@@@Pattern 13

//	  5 5 5 5 5
//    4 4 4 4
//    3 3 3
//    2 2
//    1 

//	for(int row=1; row<=n; row++) {
//	for(int col=1;col<=n-row+1;col++) {
//		
//		System.out.print(n-row+1);
//	
//	}
//	System.out.println("");
//	}
//	}

		// ------------------------------------------------------------------------------------------------
		// @@@@Pattern 14
//	 5
//	 5 4
//	 5 4 3
//	 5 4 3 2
//	 5 4 3 2 1

//	for(int row=1; row<=n; row++) {
//		for(int col=1;col<=row;col++) {
//			
//			System.out.print(" " +(n-col+1));
//		
//		}
//		System.out.println("");
//		}
//		}

//------------------------------------------------------------------------------------------------
//@@@@Pattern 15

//	 1 2 3 4 5
//	 1 2 3 4
//	 1 2 3
//	 1 2
//	 1
//	
//	for(int row=1; row<=n; row++) {
//	for(int col=1;col<=n-row+1;col++) {
//		
//		System.out.print(" "+col);
//	
//	}
//	System.out.println("");
//	}
//	}

		// ------------------------------------------------------------------------------------------------
		// @@@@Pattern 16

//	*
//	**
//	***
//	****
//	*****
//	****
//	***
//	**
//	*

//	for (int row = 1; row <= (2 * n) - 1; row++)
//	  {
//	    int colTimes = row > n ? (2 * n) - row : row;
//	    for (int col = 1; col <= colTimes; col++)
//	    {
//	    	System.out.print("*");
//	    	
//	    	}
//	    	System.out.println("");
//	    	}
//	    	}

//------------------------------------------------------------------------------------------------

//------------------------------------------------------------------------------------------------
		// @@@@Pattern 17

//	 1
//	 1 2
//	 1 2 3
//	 1 2 3 4
//	 1 2 3 4 5
//	 1 2 3 4
//	 1 2 3
//	 1 2
//	 1

//	for (int row = 1; row <= (2 * n) - 1; row++)
//	  {
//	    int colTimes = row > n ? (2 * n) - row : row;
//	    for (int col = 1; col <= colTimes; col++)
//	    {
//	    	System.out.print(" "+col);
//	    	
//	    	}
//	    	System.out.println("");
//	    	}
//	    	}

//------------------------------------------------------------------------------------------------
		// @@@@Pattern 18

//1
//2 2
//3 3 3
//4 4 4 4
//5 5 5 5 5
//6 6 6 6
//7 7 7
//8 8
//9

//	for (int row = 1; row <= (2 * n) - 1; row++)
//	  {
//	    int colTimes = row > n ? (2 * n) - row : row;
//	    for (int col = 1; col <= colTimes; col++)
//	    {
//	    	System.out.print(" "+row);
//	    	
//	    	}
//	    	System.out.println("");
//	    	}
//	    	}

//------------------------------------------------------------------------------------------------

		// @@@@Pattern 19

//    *
//   **
//  ***
// ****
//*****

//	for (int row = 1; row <= n; row++)
//	  {
//	    int colTimes = row;
//	    for (int space=1; space<= n-colTimes;space++) {
//	    	System.out.print(" ");
//	    }
//	    for (int star = 1; star <= colTimes; star++)
//	    {
//	    	System.out.print("*");
//	    	
//	    	}
//	    	System.out.println("");
//	    	}
//	    	}

//------------------------------------------------------------------------------------------------

		// @@@@Pattern 20

//	*****
//	 ****
//	  ***
//	   **
//	    *

//	for (int row = 1; row <= n; row++)
//	  {
//	    int colTimes = n-row+1;
//	    for (int space=1; space<= n-colTimes;space++) {
//	    	System.out.print(" ");
//	    }
//	    for (int star = 1; star <= colTimes; star++)
//	    {
//	    	System.out.print("*");
//	    	
//	    	}
//	    	System.out.println("");
//	    	}
//	    	}

//------------------------------------------------------------------------------------------------

		// @@@@Pattern 21

//	   *
//    ***
//   *****
//  *******
// *********

//	for (int row = 1; row <= n; row++)
//	  {
////	    int colTimes = n-1;
//	    for (int space=1; space<= n-row;space++) {
//	    	System.out.print(" ");
//	    }
//	    for (int star = 1; star <= 2*row-1; star++)
//	    {
//	    	System.out.print("*");
//	    	
//	    	}
//	    	System.out.println("");
//	    	}
//	    	}
//	

//------------------------------------------------------------------------------------------------
//@@@@Pattern 22

//	*********
//	 *******
//	  *****
//	   ***
//	    *
//for (int row = n; row >= 1; row--)
//{
// for (int space=1; space<=n-row;space++) {
// 	System.out.print(" ");
// }
// for (int star = 1; star <= row*2-1; star++)
// {
// 	System.out.print("*");
// 	
// 	}
// 	System.out.println("");
// 	}
// 	}

//------------------------------------------------------------------------------------------------
//@@@@Pattern 23

//	      *
//       ***
//      *****
//     *******
//    ********* 
//     *******
//      *****
//       ***
//        *  

//	First method

//for (int row = 1; row <= n; row++)
//{
//for (int space=1; space<= n-row;space++) {
//	System.out.print(" ");
//}
//for (int star = 1; star <= 2*row-1; star++)
//{
//	System.out.print("*");
//	
//	}
//	System.out.println("");
//	}
//for (int row = n-1; row >= 1; row--)
//	{
//	 for (int space=1; space<=n-row;space++) {
//	 	System.out.print(" ");
//	 }
//	 for (int star = 1; star <= row*2-1; star++)
//	 {
//	 	System.out.print("*");
//	 	
//	 	}
//	 	System.out.println("");
//	}

//----------------------Second Method

//		for (int row = 1; row <= n * 2 - 1; row++)
//
//		{
//			int rowchange = row > n ? (n * 2) - row : row;
//			for (int space = 1; space <= n - rowchange; space++) {
//				System.out.print(" ");
//			}
//			for (int star = 1; star <= 2 * rowchange - 1; star++) {
//				System.out.print("*");
//
//			}
//			System.out.println("");
//		}
//
//	}

//------------------------------------------------------------------------------------------------

//@@@@Pattern 24

//		* * * * *
//	     * * * *
//	      * * *
//	       * *
//	        *
//	        *
//	       * *
//	      * * *
//	     * * * *
//	    * * * * *

//		for (int row = 1; row <= (n * 2) - 1; row++) {
//            int rowChange = row > n ? (n * 2) - row : row;
//            for (int space = 1; space <= rowChange - 1; space++) {
//                System.out.print(" ");
//            }
//            for (int col = 1; col <= n - rowChange + 1; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }}

		// ------------------------------------------------------------------------------------------------

		// @@@@Pattern 25

//		    *
//		   * *
//		  *   *
//		 *     *
//		*********

//		for (int row = 1; row <= n; row++) {
//
//			for (int space = 1; space <= n - row; space++) {
//				System.out.print(" ");
//			}
//			for (int star = 1; star <= 2 * row - 1; star++) {
//				if (row == 1 || star == 1 || row == n || star == 2 * row - 1) {
//					System.out.print("*");
//				} else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println("");
//		}
//	}

		// ------------------------------------------------------------------------------------------------

		// @@@@Pattern 26

//		*********
//		 *     *
//		  *   *
//		   * *
//		    *

//for (int row = n; row >=1 ; row--) {
//
//	for (int space = 1; space <= n - row; space++) {
//		System.out.print(" ");
//	}
//	for (int star = 1; star <= 2 * row - 1; star++) {
//		if ( star == 1 || row == n || star == 2 * row - 1) {
//			System.out.print("*");
//		} else {
//			System.out.print(" ");
//		}
//	}
//	System.out.println("");
//}
//}

// ------------------------------------------------------------------------------------------------

		// @@@@Pattern 27

//		    *
//		   * *
//		  *   *
//		 *     *
//		*       *
//		 *     *
//		  *   *
//		   * *
//		    *

//		for (int row = 1; row <= 2 * n - 1; row++) {
//			int rowchange = row > n ? n * 2 - row : row;
//			for (int space = 1; space <= n - rowchange; space++) {
//				System.out.print(" ");
//			}
//			for (int star = 1; star <= 2 * rowchange - 1; star++) {
//				if (star == 1 || star == 2 * rowchange - 1) {
//					System.out.print("*");
//				} else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println("");
//		}
//	}

// ------------------------------------------------------------------------------------------------

		// @@@@Pattern 27

//		****
//		*  *
//		*  *
//		*  *
//		****

		/*
		 * for (int row = 1; row <= n; row++) {
		 * 
		 * for (int star = 1; star <= n - 1; star++) { if (star == 1 || star == n - 1 ||
		 * row == 1 || row == n) { System.out.print("*"); } else {
		 * System.out.print(" "); } } System.out.println(""); } }
		 */

//------------------------------------------------------------------------------------------------

		// @@@@Pattern 28

//		    *****
//		   *   *
//		  *   *
//		 *   *
//		*****

//	for (int row = 1; row <= n; row++) {
//		for (int space = 1; space <= n - row; space++) {
//			System.out.print(" ");
//		}
//		for (int star = 1; star <= n-1; star++) {
//			if (star == 1 || star == n-1  || row == 1 || row == n) {
//				System.out.print("*");
//			} else {
//				System.out.print(" ");
//			}
//		}
//		System.out.println("");
//	}
//}

		// ------------------------------------------------------------------------------------------------

		// @@@@Pattern 29

//		**********
//		****  ****
//		***    ***
//		**      **
//		*        *
//		*        *
//		**      **
//		***    ***
//		****  ****
//		**********

//	 for (int row = 1; row <= 2 * n; row++)
//	  {
//	    int rowChange = row > n ? 2 * n - (row - 1) : row;
//	    for (int col = 1; col <= 2 * n; col++)
//	    {
//	      if (col <= n - rowChange + 1 || col > n + rowChange - 1) {
//	    	  
//	    		System.out.print("*");
//				} else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println("");
//		}
//	}

		// ------------------------------------------------------------------------------------------------
		// @@@@Pattern 30

//		    *
//		   **
//		  ***
//		 ****
//		*****
//		 ****
//		  ***
//		   **
//		    *

//		for (int row = 1; row <= (2 * n) - 1; row++) {
//			int colTimes = row > n ? (2 * n) - row : row;
//				for (int space = 1; space <=n-colTimes; space++) {
//				System.out.print(" ");
//			}
//			for (int col = 1; col <= colTimes; col++) {
//				System.out.print("*");
//
//			}
//			System.out.println("");
//		}
//	}

//------------------------------------------------------------------------------------------------

		// @@@@Pattern 31

//		*        *
//		**      **
//		***    ***
//		****  ****
//		**********
//		****  ****
//		***    ***
//		**      **
//		*        *

//		for (int row = 1; row <= 2 * n - 1; row++) {
//			int rowChange = row > n ? 2 * n - row : row;
//			for (int col = 1; col <= 2 * n; col++) {
//				if (col <= rowChange || col > (2 * n) - (rowChange)) {
//					System.out.print("*");
//
//				} else {
//					System.out.print(" ");
//				}
//
//			}
//			System.out.println("");
//		}
//	}

		// ------------------------------------------------------------------------------------------------

		// @@@@Pattern 32

//	         1
//         2 1 2
//       3 2 1 2 3
//     4 3 2 1 2 3 4
//   5 4 3 2 1 2 3 4 5

//			for (int row = 1; row <= n; row++) {
//				for (int space = 1; space <=n-row; space++) {
//					System.out.print(" ");
//				}
//				for (int col = row; col >= 1; col--)
//			    {
//				
//						System.out.print(""+col);
//
//				}
//				 for (int col = 2; col <= row; col++)
//				    {
//					 System.out.print(""+col);
//				    }
//				System.out.println("");
//			}
//		}
//------------------------------------------------------------------------------------------------
		// @@@@Pattern 33

//		1        1
//		12      21
//		123    321
//		1234  4321
//		1234554321

//		for (int row = 1; row <= n; row++) {
////		int rowChange = row > n ? 2 * n - row : row;
//			for (int col = 1; col <= row; col++) {
//
//				System.out.print(col);
//
//			}
//			for (int space = 1; space <= (n*2)-(2*row); space++) {
//				System.out.print(" ");
//			}
//
//			for (int col = row; col >= 1; col--) {
//				System.out.print(col);
//			}
//			System.out.println("");
//		}
//	}

//------------------------------------------------------------------------------------------------
		// @@@@Pattern 34

//		5 5 5 5 5 5 5 5 5 
//		5 4 4 4 4 4 4 4 5 
//		5 4 3 3 3 3 3 4 5 
//		5 4 3 2 2 2 3 4 5 
//		5 4 3 2 1 2 3 4 5 
//		5 4 3 2 2 2 3 4 5 
//		5 4 3 3 3 3 3 4 5 
//		5 4 4 4 4 4 4 4 5 
//		5 5 5 5 5 5 5 5 5 

//	 for (int row = 1; row <= 2 * n - 1; row++) {
//         for (int col = 1; col <= 2 * n - 1; col++) {
//             int minDist = Math.min(Math.min(row, col), Math.min(2 * n - row, 2 * n - col));
//             
//             System.out.print((n - minDist + 1) + " ");
//         }
//         System.out.println();
//     }
//	}

		// ------------------------------------------------------------------------------------------------
		// @@@@Pattern 35

//		1 1 1 1 1 1 1 1 1 
//		1 2 2 2 2 2 2 2 1 
//		1 2 3 3 3 3 3 2 1 
//		1 2 3 4 4 4 3 2 1 
//		1 2 3 4 5 4 3 2 1 
//		1 2 3 4 4 4 3 2 1 
//		1 2 3 3 3 3 3 2 1 
//		1 2 2 2 2 2 2 2 1 
//		1 1 1 1 1 1 1 1 1

//		for (int row = 1; row <= 2 * n - 1; row++) {
//			for (int col = 1; col <= 2 * n - 1; col++) {
//				int minDist = Math.min(Math.min(row, col), Math.min(2 * n - row, 2 * n - col));
//
//				System.out.print((minDist) + " ");
//			}
//			System.out.println();
//		}
//	}

		// ------------------------------------------------------------------------------------------------
		// @@@@Pattern 36

//		9 8 7 6 5 4 3 2 1 
//		8 8 7 6 5 4 3 2 2 
//		7 7 7 6 5 4 3 3 3 
//		6 6 6 6 5 4 4 4 4 
//		5 5 5 5 5 5 5 5 5 
//		4 4 4 4 5 6 6 6 6 
//		3 3 3 4 5 6 7 7 7 
//		2 2 3 4 5 6 7 8 8 
//		1 2 3 4 5 6 7 8 9	

		for (int row = 1; row <= 2 * n - 1; row++) {
			for (int col = 1; col <= 2 * n - 1; col++) {
				int maxDist = Math.max(Math.min(row, col), Math.min(2 * n - row, 2 * n - col));

				System.out.print(maxDist + " ");
//        
			}
			System.out.println();
		}
	}

	// ------------------------------------------------------------------------------------------------
	public static void main(String[] args) {

		int array[] = { 3, 4, 5, 10 };
		for (int number : array) {
			System.out.println("Test case n -----------------" + number);
			patternA(number);
		}
	}

}
