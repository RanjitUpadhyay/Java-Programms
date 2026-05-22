package practice;

public class Palindrom_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="madam";
		String rev="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}

		if(str.equals(rev))
		{
			System.out.println("palindrom");
		}
		else {
			System.out.println("Not Palindrom");
		}
	}

}
