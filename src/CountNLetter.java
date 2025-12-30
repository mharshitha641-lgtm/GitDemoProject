

public class CountNLetter {

	public static void main(String[] args) {
		String s="harshitha";
		int count=0;
		
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='h')
			{
				count++;
			}
		}
            System.out.println("The total count of a is:"+count);
	}

}
