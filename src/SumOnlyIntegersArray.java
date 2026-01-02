

public class SumOnlyIntegersArray {

	public static void main(String[] args) {
		
		String[] array = {"5", "2", "9", "a", "1", "6", "#", "3"}; 
		int sum=0;
		
		for(int i=0;i<array.length;i++)
		{
			String val= array[i];
			if(Character.isDigit(val.charAt(0)))
				
				
			{
				int num=Integer.parseInt(val);
				sum=sum+num;
			}
		}
		
		System.out.println("Sum of integers in array: " + sum);

	}

}
