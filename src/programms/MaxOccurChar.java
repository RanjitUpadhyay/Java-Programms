package programms;

public class MaxOccurChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="apple";
		char maxChar= ' ';
		int maxCount=0;
		
		for(int i=0;i<str.length();i++)
		{
			char currentChar=str.charAt(i);
			int count=0;
		
		for(int j=0;j<str.length();j++)// // count occurrences of currentChar
		{
			if(str.charAt(j)==currentChar)
			{
				count++;
			}
		}
		
		
		if(count>maxCount)
		{
			maxCount=count;
			maxChar=currentChar;
			
		}
	}
		
		System.out.println("String :" +str);
		System.out.println("Max Occuring character:" +maxChar);
		System.out.println("Frequecy of charcter :" +maxCount);
	}
	
}
	


