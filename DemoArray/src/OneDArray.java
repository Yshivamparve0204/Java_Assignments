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
}
