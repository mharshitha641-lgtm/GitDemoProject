

import java.util.Scanner;

public class SearchElementArray {

	public static void main(String[] args) {
 
		int[] array = {10, 25, 3, 99, 56};
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter target Element:");
		int search=sc.nextInt();
		
		int count=0;
		for(int i=0;i<array.length;i++)
		{
			if(array[i]==search)
			{
				System.out.println("The search Element "+search+" found in index "+i);
				count++;
				break;
			}
		}
		if(count==0)
		{
			System.out.println("The saerch element not found");
		}
		

	}

}
