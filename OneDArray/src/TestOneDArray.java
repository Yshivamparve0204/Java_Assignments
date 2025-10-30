import java.util.Scanner;

public class TestOneDArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter the array size:");
int size=sc.nextInt();
int arr[]=new int[size];
OneDArray obj=new OneDArray();
obj.addElement(arr);
obj.displayElement(arr);

	}

}
