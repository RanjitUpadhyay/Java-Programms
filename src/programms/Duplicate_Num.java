package programms;

public class Duplicate_Num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] nums= {1,2,4,3,2,1,3};
		
		System.out.println("Duplicate number is : ");
		
		for(int i=0;i<nums.length;i++)
		{
			for(int j=i+1;j<nums.length;j++)
			{
				if(nums[i]==nums[j])
				{
					System.out.print(nums[i] + " ");
				}
			}
		}
	}

}
