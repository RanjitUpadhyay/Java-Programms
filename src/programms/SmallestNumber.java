package programms;

public class SmallestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,12,16,22};
		
		int min=arr[0]; // initially @ index 0, min value is assigned i.e 10
		
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println("Smallest number is:" +min);

	}

}
