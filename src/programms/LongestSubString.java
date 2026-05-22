/**
 * Outer loop
for (int i = 0; i < str.length(); i++)
Picks starting position of substring.

Example:

i = 0 → start from "a"
i = 1 → start from "b"

String current = "";
Builds substring starting from index i.

Inner loop
for (int j = i; j < str.length(); j++)
Expands substring from position i.
Get character
char ch = str.charAt(j);
Takes character at position j.

Check duplicate
if (current.indexOf(ch) != -1)
Checks if character already exists in current.
If yes → duplicate found.

Break loop
break;
Stops building substring.

Add character
current = current + ch;
Adds character to substring.

Compare lengths
if (current.length() > longest.length())
Checks if current substring is longest so far.

Update longest
longest = current;
Saves new longest substring.
 */
package programms;
public class LongestSubString {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="abcdabcbb";
		String longest=" ";
		
		for(int i=0;i<str.length();i++)//Picks starting position of substring.
		{
			String current=" ";
			for(int j=i;j<str.length();j++)//Expands substring from position i.
			{
				char ch=str.charAt(j);
				if(current.indexOf(ch)!=-1)
				{
					break;
				}
				else {
					current=current+ch;
					
				}
			}
			if(current.length()>longest.length())
			{
				longest=current;
				System.out.println("Longest substring is :" +longest);
			}
		}
	}

}
