

import java.util.Scanner;

public class ArrayPracticeProgram {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the size of the array:");
		int size=sc.nextInt();
		
		System.out.println("Enter " +size+ " elements of array");
		int[] arr = new int[size];
		
		//loop to accept data into array
		for(int i=0;i<size;i++)
		arr[i]=sc.nextInt();
		
		//loop to print the data of array
		for(int data: arr)
			System.out.print(data+ " ");
		
		System.out.println("**********************");
		//Reverse array
		
		System.out.println("Reverse the array:");
		
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.println(arr[i]+ " ");
		}
		
		sc.close();
		}

}
