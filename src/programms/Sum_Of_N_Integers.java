package programms;

import java.util.Scanner;

public class Sum_Of_N_Integers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number: ");   
		
		int n=sc.nextInt();
		/*int → Data type for integers.
		n → Variable name to store the number.
		sc → Scanner object used for input.
		nextInt() → Reads an integer entered by the user.*/
		
		int sum=0;
		
		for(int i=1;i<=n;i++)  // you can start i=0 but adding 0 is unnecessary because sum is same
		{
			sum=sum+i;
		}
		
	    System.out.println("sum of integers from 1 to " +n+ " is: " +sum);
	}

}
