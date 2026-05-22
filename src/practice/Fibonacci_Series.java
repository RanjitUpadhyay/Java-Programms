package practice;

public class Fibonacci_Series {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=1;
		int b=2;
		
		System.out.print(" "+a);// " "-> giving space to look output better
		System.out.print(" "+b);// " "-> giving space to look output better
		
		for(int i=2;i<10;i++)
		{
			int c=a + b;
			System.out.print(" "+c);// " "-> giving space to look output better
			
			a=b;
			b=c;
		}

	}

}
