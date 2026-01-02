

import java.util.Scanner;

public class SumandAverageArray {

	public static void main(String[] args) {


		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the size of the array:");
		int size=sc.nextInt();
		System.out.println("Enter array elements:");
		int[] arr=new int[size];
		//loop to accept the data into array
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.nextInt();
		}

		//loop to print the data into array
		for(int ref:arr)
		{
			System.out.print(ref+" ");
		}
		
		//sum of array
		int sum=0;
		for(int ref2: arr)
		{
			sum=sum+ref2;
		}
			
		System.out.println("The sum of array is:"+sum);
		System.out.println("The average of array is:"+sum/arr.length);
	}

}
