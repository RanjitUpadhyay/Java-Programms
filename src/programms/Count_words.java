package programms;

public class Count_words {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="my name is ranjit upadhyay";
		System.out.println("sentence is :" +str);
		
		String words[]=str.split(" ");
		System.out.println("Number of words :" +words.length);
	}

}
