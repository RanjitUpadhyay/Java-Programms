package programms;

public class FindDuplicateCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="automation";
		System.out.println("Original String :" +str);
		
		System.out.println("Duplicate Character: ");
		for(int i=0;i<str.length();i++)
		{
			for(int j=i+1;j<str.length();j++)
			{
				if(str.charAt(i)==str.charAt(j)) {
					System.out.print(str.charAt(i));
				}	
			}
		}
		
	}

}
