package programms;

public class Second_Highest_NUmber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {5,2,7,3,4,9};
		int temp;
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]<a[j])
				{
					temp=a[i];  //sorting logic
					a[i]=a[j];
					a[j]=temp;
					
				}
			}
		}
		for(int i=0;i<a.length;i++) // printing in descending order
		{
			System.out.println(a[i]+" ");
		}
		System.out.println("second highest number is:" +a[1]);
		
	}

}
