package programms;

public class LargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {10,20,12,16,22};
		
		int max=arr[0];//initially @ index 0, max value is assigned i.e 10
		
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		System.out.println("Largest number is:" +max);
	}

}
