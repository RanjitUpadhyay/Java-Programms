package programms;

public class Duplicate_word_remove {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "Java is easy and Java is powerful";
		
		String[] words=str.toLowerCase().split(" ");
		
		String result="";
		
		for(int i=0;i<words.length;i++)
		{
			boolean isDuplicate=false;
			
			for(int j=i+1;j<words.length;j++)   //checks previous words
			{
				if(words[i].equals(words[j]))
				{
					isDuplicate=true;
					break;
					
				}
			}
			if(!isDuplicate)// add only unique words
			{
				result=result + words[i] + " ";
			}
		}
		System.out.println("Sentence after removing duplicate: ");
		System.out.println(result);
	}

}
