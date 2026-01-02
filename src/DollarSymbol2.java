

public class DollarSymbol2 {

	public static void main(String[] args) {
	
		String s="tomorrow";
		int temp=0;
		String s2="";
		String[] arr=s.split("");
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].equals("o"))
			{
				temp++;
			for(int j=0;j<temp;j++)
			{
				s2=s2+"$";
			}
			
		}
		else
		{
			s2=s2+arr[i];
		}

	}
System.out.println(s2);
	}
}