package programms;

public class Second_Smallest_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a= {23,21,12,7,34};
		int temp;
		
		for(int i=0; i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j])  // only this ">" sign changed Second_Highest_NUmber, rest is same 
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		
		System.out.println("second smallest number is :" +a[1]);
	}
}
