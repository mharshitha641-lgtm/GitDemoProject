

public class ArrayConsecutivecount {

	public static void main(String[] args) {
		
		int arr[]= {2, 2, 2, 2, 3, 4, 5, 6, 3, 3, 6, 6, 8, 9};
		
		int count=1;
		for(int i=0;i<arr.length-1;i++)
		{
		
			if(arr[i]==arr[i+1])
			{
				count++;
			}
			else
			{
				if(count>1)
				{
					System.out.println(arr[i]+":"+count);
				}
				count=1;
			}
		}

	}

}
