package practice;

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {1,2,3,2,1,6};
		
		for(int i=0;i<arr.length;i++)
		{
			boolean isDuplicate=false;
			
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate) {
			System.out.print(" "+arr[i]);
		   }
		}
	}

}
