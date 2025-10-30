import java.util.Scanner;

public class Array2D {

	public void acceptData(int[][] arr) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("array elements are:");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				arr[i][j]=sc.nextInt();
				
			}
			
		}
		
	}

	public void displayData(int[][] arr) {
		// TODO Auto-generated method stub
		
		System.out.println("array elements are:");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
			System.out.print(arr[i][j]+"\t");
				
			}
			System.out.println();
			
		}
	}

	public void addElementAtEnd(int[][] arr, int val) {
		// TODO Auto-generated method stub
		int size=arr.length;
		System.out.println(size);
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]==size)
				{
				arr[i][j]=val;
				System.out.println(arr[i][j]);
			}
		}
		
		
		
	}

	}
}
	
