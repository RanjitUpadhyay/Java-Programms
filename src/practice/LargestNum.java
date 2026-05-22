package practice;

public class LargestNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {10,45,12,15,19,21};
		
		int max=arr[0];
		
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]> max)
			{
				max=arr[i];
			}
		}

		System.out.println("Largest number is :"+max);
	}

}
