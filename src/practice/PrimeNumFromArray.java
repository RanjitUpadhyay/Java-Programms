package practice;

public class PrimeNumFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {12,11,13,15,17,20};
		System.out.println("Prime Numbers are : ");
		
		for(int i=0;i<arr.length;i++)
		{
			int num=arr[i];
			boolean isPrime=true;
			
			if(num<=1) {
				isPrime=false;
			}
			else {
				for(int j=2;j<arr.length;j++)
				{
					if(num%j==0)
					{
						isPrime=false;
						break;
					}
				}
			}
			if(isPrime) {
				System.out.print(" "+num);
			}
		}
	}

}
