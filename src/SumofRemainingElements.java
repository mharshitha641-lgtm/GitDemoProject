

public class SumofRemainingElements {

	public static void main(String[] args) {
		int arr[]= {3, 4, 6, 10};
		
		int sum=0;
		
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}
		System.out.println("The sum of array is:"+sum);
		
		System.out.println("The sum of remaining element is:");
		for(int i=0;i<arr.length;i++)
		{
			int remele=sum-arr[i];
			System.out.print(remele+" ");
		}
	}

}
