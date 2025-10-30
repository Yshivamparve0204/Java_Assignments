import java.util.Scanner;

public class TestOneDArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int size =sc.nextInt();
		OneDArray ob = new OneDArray(size);
		int choice =0;
		
		do {
		
			System.out.println("1. add at the end");
			System.out.println("2. add at given position ");
			System.out.println("3. search by value");
			System.out.println("4. delete by position");
			System.out.println("5. display array elements");
			System.out.println("choice : ");
		    choice = sc.nextInt();
			switch(choice) {
			case 1:{                                       
				System.out.println("enter element to add at end");
				int num = sc.nextInt();
				boolean status = ob.addAtEnd(num);
				if(status) {
					System.out.println("added at end of array");
				}else {
					System.out.println("not added");
				}
				break;
			}
			case 2:{
				System.out.println("enter element to add");
				int num= sc.nextInt();
				System.out.println("enter position");
				int pos = sc.nextInt();
				boolean status = ob.addAtPos(num,pos);
				if(status) {
					System.out.println("added");
				}else {
					System.out.println("not added");
				}
				break;
			}
			case 3:{
				System.out.println("enter value to serach");
				int value = sc.nextInt();
				int index = ob.findByValue(value);
				System.out.println("element is found at index" +index);
				
				break;
			}
			case 4:{
				System.out.println("enter index to delete");
				int idx = sc.nextInt();
				boolean status = ob.deleteByPos(idx);
				if(status) {
					System.out.println("deleted");
				}else {
					System.out.println("not deleted");
				}
				break;
			}
			case 5:{
				int[]temp = ob.displayArray();
		        for(int i=0;i<temp.length;i++){
		        	System.out.print(temp[i]+"\t");
		        }
		        break;
			}
		}
		}while(choice!=6);
			

	}

}
