import java.util.Scanner;

public class Array2D {
	private int arr[][];
	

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

	//sum of element  rowwise  in array
	public void sumRowwise(int[][] arr) {
		// TODO Auto-generated method stub
		int temp[]=new int[arr.length];
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
				temp[i]+=arr[i][j];
			}
		}
		System.out.println("sum of rows:");
		for(int i=0;i<temp.length;i++)
		{
			System.out.println(temp[i]);
		}
		
	}
//sum of array element columnwise
	public void sumColwise(int[][] arr) {
		// TODO Auto-generated method stub
		int temp[]=new int[arr[0].length];
		for(int i=0;i<arr[0].length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				temp[i]+=arr[j][i];
			}
		}
		System.out.println("sum of col:");
		for(int i=0;i<temp.length;i++)
		{
			System.out.println(temp[i]);
		}
	}

	//addition of two matrics
	public void addTwoMatric(int arr[][],int arr1[][]) {

		int temp[][]=new int[arr.length][arr[0].length];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++)
			{
				temp[i][j]=arr[i][j]+arr1[i][j];
			}
			
		}
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
	    	System.out.print(temp[i][j]+"\t");
	}System.out.println();
		}
	}

	//substraction of two matrics
	public void subTwoMatric(int[][] arr, int[][] arr1) {
		// TODO Auto-generated method stub
		int temp[][]=new int[arr.length][arr[0].length];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++)
			{
				temp[i][j]=arr[i][j]-arr1[i][j];
			}
			
		}
		System.out.println("substraction is:");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
	    	System.out.print(temp[i][j]+"\t");
	}
			System.out.println();
		}
	}

	public void transposeMatric(int[][] arr) {
		// TODO Auto-generated method stub
		int temp[][]=new int[arr.length][arr[0].length];
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
				temp[i][j]=arr[j][i];
			}
		}
		System.out.println("transpose matrix is:");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
				System.out.print(temp[i][j]+"\t");
			}
			System.out.println();
		}
		
		
	}

	public void rotateRow(int no, int[][] arr) {
		// TODO Auto-generated method stub
		int[] temp=arr[0];
		for(int cnt=0;cnt<no;cnt++) {
		for(int i=0;i<arr.length-1;i++)
		{
			arr[i]=arr[i+1];
		}
		arr[arr.length-1]=temp;
	}
	
	
	
}

	public void rotateCol(int n, int[][] arr1) {
		// TODO Auto-generated method stub
		int temp[]=new int[arr1.length];
		for(int cnt=0;cnt<n;cnt++)
		{
			for(int i=0;i<arr1.length;i++)
			{
				temp[i]=arr1[i][arr1[0].length-1];
			}
			for(int i=0;i<arr1.length;i++)
			{
				for(int j=arr1[0].length-2;j>=0;j--)
				{
					arr1[i][j+1]=arr1[i][j];
					
				}
			}
			for(int i=0;i<arr1.length;i++)
			{
				arr1[i][0]=temp[i];
			}
		}
	}
	
}
	
