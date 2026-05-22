package programms;

import java.util.Arrays;

public class Anagram {      //anagram means two strings have the same character

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="abcd";
		String s2="cdb";
		
		char[] a1=s1.toCharArray();// converts string into character array
		char[] a2=s2.toCharArray();
		
		Arrays.sort(a1);// sort the arrays
		Arrays.sort(a2);

		if(Arrays.equals(a1, a2))
		{
			System.out.println("anagram");
		}
		else {
			System.out.println("Not anagram");
		}
	}

}
