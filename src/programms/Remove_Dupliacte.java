package programms;

public class Remove_Dupliacte {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str= "aabbbcccccd";
		char[] arr=str.toCharArray();
		
		for(int i=0;i<arr.length;i++)
		{
			boolean duplicate=false;
			
			for(int j=0;j<i;j++)
			{
				if(arr[i]==arr[j])
				{
					duplicate=true;
				}
			}
			if(!duplicate)
			{
				System.out.print(arr[i]);
			}
		}

	}

}
