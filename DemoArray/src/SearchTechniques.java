import java.util.Scanner;

public class SearchTechniques {
	public static int binarySearchNonRecursive(int []arr,int search) {
		int low=0;
		int high = arr.length-1;
		int cnt =0;
		while(low<=high) {
		int mid = (low+high)/2;
		cnt++;
		for(int i=0;i<arr.length;i++) {
			if(arr[mid]==search) {
				System.out.println("comparison found : "+cnt);
				return mid;
			}else if(search<arr[mid]) {
				high=mid-1;
			}else {
				low=mid+1;
			}
		}
		
		}
		System.out.println("comparison found : "+cnt);
		return -1;
	}

	private static int binarySearchRecursive(int[] arr, int search, int low, int high) {

		while(low<=high) {
			int mid = (low+high)/2;
	
			if(search == arr[mid]) {	

				return mid;
			}
			if(search<arr[mid]) {
				
				return binarySearchRecursive( arr,search,low,mid-1);
			}else {
				
				return binarySearchRecursive( arr,search,mid+1,high);
			}
		}

		return -1;
	}
	
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int arr[]= {12,34,56,67,78,89,101,234};
		
		System.out.println("enter number to serach");
		int search = sc.nextInt();
		int res =binarySearchNonRecursive(arr,search);
		if(res!=-1) {
			System.out.println("element is found at index : "+res);
		}else {
			System.out.println("element not found!!");
		}
		
		int low=0,high=arr.length-1;	
		int ans = binarySearchRecursive(arr,search,low,high);
		if(ans!=-1) {
			System.out.println("element is found at index : "+ans);
		}else {
			System.out.println("element not found!!");
		}

	}
}
