package programms;

import java.util.Scanner;

public class Divisibilty_By_3and5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number: ");
		int num=sc.nextInt();
		
		if(num%3==0 && num%5==0)
		{
			System.out.println("divisible by 3 and 5");
		}
		
		else if(num%3==0)
		{
			System.out.println("divisible by 3");	
		}
		else if(num%5==0)
		{
			System.out.println("divisible by 5");
		}
		else {
			System.out.println("Not divisible by 3 and 5");
		}
	}

}
