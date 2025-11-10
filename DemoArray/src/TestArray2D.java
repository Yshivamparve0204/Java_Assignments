import java.util.Scanner;

public class TestArray2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);

System.out.println("enter the no of rows in array:");
int row=sc.nextInt();
System.out.println("enter the no of col in array:");
int col=sc.nextInt();
int arr[][]=new int[row][col];
int arr1[][]= new int[2][2];
Array2D obj=new Array2D();
obj.acceptData(arr);
obj.displayData(arr);
obj.sumRowwise(arr);
obj.sumColwise(arr);
Array2D obj1=new Array2D();
obj1.acceptData(arr1);
obj1.addTwoMatric(arr,arr1);
obj1.subTwoMatric(arr,arr1);
obj1.transposeMatric(arr);
System.out.println("enter the no of rotation:");
int no=sc.nextInt();
obj1.rotateRow(no,arr);
obj1.displayData(arr);
System.out.println("enter the no of rotation:");
int n=sc.nextInt();
obj1.rotateCol(n,arr1);
obj1.displayData(arr1);
	}

}
