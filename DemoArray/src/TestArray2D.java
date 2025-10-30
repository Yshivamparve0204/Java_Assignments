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
Array2D obj=new Array2D();
obj.acceptData(arr);
obj.displayData(arr);
System.out.println("enter the element to add at the end:");
int val=sc.nextInt();
obj.addElementAtEnd(arr,val);
obj.displayData(arr);
	}

}
