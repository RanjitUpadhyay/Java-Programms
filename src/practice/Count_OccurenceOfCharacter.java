package practice;

public class Count_OccurenceOfCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="automation";
		
		int count=0;
		
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)=='m') {   // here according to which character occurrence you want to see, just change character.
				count++;               // if(str.charAt(i)=='a')-> for 'a' character
			}
		}
            System.out.println("Number of charcter occuring: " +count);
	}

}
