package programms;

public class Second_Highest_Num2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a= {2,6,3,1,9};
		
		int largest=Integer.MIN_VALUE;
		int second_largest=Integer.MIN_VALUE;
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>largest)
			{
				second_largest=largest;
				largest=a[i];
			}
			else if(a[i]>second_largest && a[i]!=largest)
			{
				second_largest=a[i];
			}
		}
		System.out.println("second largest number :" +second_largest);
	}

}
