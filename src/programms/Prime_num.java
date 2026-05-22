package programms;

import java.util.Scanner;

public class Prime_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number: ");
		int num=sc.nextInt();
		
		if(num<=1)
		{
			System.out.println("Not prime");
			return;
		}
		boolean isPrime=true;
		
		for(int i=2;i<num;i++)
		{
			if(num%i==0) {
			isPrime=false;
			break;
		}
	}

		 if (isPrime) {
	            System.out.println("Prime Number");
	        } else {
	            System.out.println("Not Prime Number");
	        }
	
}
}
