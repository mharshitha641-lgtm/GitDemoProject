

public class CountOddEvenNum {

	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4,5,6,7,8,9};
		
		int even=0;
		int odd=0;
		
		System.out.print("The even numbers are:");
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
				System.out.print(arr[i]+" ");
				even++;
			}
		}
		System.out.println("\nThe even count:"+even);
		
		System.out.print("The odd numbers are:");
		for(int i=0;i<arr.length;i++)
		{
			if(!(arr[i]%2==0))
			{
				System.out.print(arr[i]+" ");
				odd++;
			}
		}
		System.out.println("\nThe odd count:"+odd);
		
		

	}

}
