package programms;

import java.util.Scanner;

public class Rev_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the number :");
		int num=sc.nextInt();
		
		int original=num;
		int rev=0;
		
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
	
		}
		
		System.out.println("Reverse number is :" +rev );
		
		if(original==rev)
		{
			System.out.println("Number is panlindrom");
		}
		else {
			System.out.println("Number is not palindrom");
		}
	}
	

}
