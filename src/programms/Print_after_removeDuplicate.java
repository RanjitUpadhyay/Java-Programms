package programms;

public class Print_after_removeDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] nums= {1,2,3,1,3,4};
		System.out.println("After removing duplicate :");
		
		for(int i=0;i<nums.length;i++)
		{
			boolean isDuplicate=false;
			
			for(int j=0;j<i;j++)
			{
				if(nums[i]==nums[j])
				{
					isDuplicate=true;
					break;
				}
					
			}
			if(!isDuplicate)
			{
				System.out.print(nums[i] +" ");
			}
		}
	}

}
