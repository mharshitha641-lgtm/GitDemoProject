

public class FindLargestAndSmallestArray {

	public static void main(String[] args) {
		int[] array = {10, 25, 3, 99, 56};
		
		for(int i=0;i<array.length;i++)
		{
			for(int j=i+1;j<array.length;j++)
			{
				if(array[i]>array[j])
				{
					int temp=array[i];
					array[i]=array[j];
					array[j]=temp;
				}
			}
		}
		System.out.println("The sorted array is:");
		for(int ref:array)
		{
			System.out.print(ref+" ");
		}

		System.out.println();
		System.out.println("The Largest Element is:"+array[array.length-1]);
		System.out.println("The Smallest Element is:"+array[0]);
		
		
	}

	}


