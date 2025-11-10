import java.util.Arrays;

public class OneDArray {
	private int[]arr;
	private int count;
	
	public OneDArray() {
		arr = new int[10];
		count=0;
	}
	public OneDArray(int size) {
		arr= new int[size];
		count=0;
	}
	public OneDArray(int[]arr) {
		this.arr = arr;
		count=0;
	}
	
	
	@Override
	public String toString() {
		return "OneDArray [arr=" + Arrays.toString(arr) + "]";
	}
	
	public boolean addAtEnd(int num) {
		if(count<arr.length) {
			arr[count]=num;
			count++;
			return true;
			
		}
       return false;
	}
	public int[] displayArray() {
		
		return arr;
	}
	public boolean addAtPos(int num, int pos) {
      if(count<arr.length&&pos<count) {
    	  for(int i=count;i>pos;i--) {
    		  arr[i]=arr[i-1];
    	  }
    	  arr[pos]=num;
    	  count++;
    	  return true;
      }
		return false;
	}
	public int findByValue(int value) {
		for(int i=0;i<count;i++) {
			if(value==arr[i]) {
				return i;
			}
		}
		return -1;
	}
	public boolean deleteByPos(int idx) {
		if(idx<count) {
			for(int i=idx;i<=count-1;i++) {
				arr[i]=arr[i+1];
			}
			arr[count]=0;
				count--;
				return true;
		}
		return false;		
	}
	
	public boolean deleteByValue(int value) {
		int index = findByValue(value);
		if(index!=-1) {
			return deleteByPos(index);
		}
		return false;
	}
	public int[] rotateArray(boolean b, int num) {
		// TODO Auto-generated method stub
		int temp[]= new int [arr.length];
		for(int i=0;i<arr.length;i++) {
			temp[i]=arr[i];
		}
		// flag true then rotate right otherise left
		if(b==true) {
			for(int cnt =0;cnt<num;cnt++ ) {
				int temp1 = temp[count-1];
				for(int i=count-1;i>0;i--) {
					temp[i]=temp[i-1];
				}
				temp[0]=temp1;
			}
		}else {
			for(int cnt =0;cnt<num;cnt++) {
				int temp1=temp[0];
				for(int i=0;i<count-1;i++) {
					temp[i]=temp[i+1];
				}
				temp[count-1]=temp1;
			}
		}
		
		return temp;
	}
	public int[] reverseArray() {
	  for(int i=0,j=count-1;i<j;i++,j--) {
		int temp = arr[i];
		  arr[i]=arr[j];
		  arr[j]=temp;
	  }
		return arr;
	}
	public int sumOfArray() {
		int sum =0;
		for(int i=0;i<arr.length;i++) {
			sum = sum+arr[i];
		}
		return sum;
	}
}
