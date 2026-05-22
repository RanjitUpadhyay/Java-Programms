package practice;

public class Prime_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num =9;
		boolean isPrime=false;
		
		for(int i=2;i<num;i++)
		{
			if(num%i==0) {
				isPrime=false;
				break;
			}
		}
		if(isPrime)
		{
			System.out.println("Prime");
			}
			else {
				System.out.println("Not prime");
			}
	}

}
