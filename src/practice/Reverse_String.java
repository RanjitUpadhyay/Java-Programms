package practice;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="ranjit";
		String rev=" ";
		
		System.out.println("original String :"+str);
		
		for(int i=str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}		

		System.out.println("Reverse String :" +rev);
	}

}
