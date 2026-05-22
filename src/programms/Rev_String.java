package programms;

import java.util.Scanner;

public class Rev_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="ranjit";
		String rev=" ";
		
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		System.out.println(rev);
		
		
		if(s.equals(rev)) {    //panlindrom
			System.out.println("Palindrome");
			}
			else {
				System.out.println("Not palindrom");
			}
		
		
		
		//USER GIVES THE DATA
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string :");
		String str1=sc.nextLine();
		
		String rev1="";
		
		for(int i=str1.length()-1;i>=0;i--)
		{
			rev1=rev1+str1.charAt(i);
		}
		System.out.println("reverse string is : "+rev1);
		sc.close();
	}

}
