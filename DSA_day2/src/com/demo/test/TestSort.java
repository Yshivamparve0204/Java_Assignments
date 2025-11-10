package com.demo.test;
import java.util.Arrays;

import com.demo.sort.*;
public class TestSort {	
	public static void main(String []args) {
		int []arr = {53,10,12,7,55,10,20};
		BubbleSort ob = new BubbleSort();
		QuickSort ob1 = new QuickSort();
		
//		int [] res=ob.normalBubbleSort(arr);
//		System.out.println(Arrays.toString(res));
		
		
//		 ob.improvedBubbleSortAsc(arr);
//		 ob.improvedBubbleSortDesc(arr);
		 
		 int first =0;
		 int last =arr.length-1;
		 ob1.quickSort(arr,first,last);
		 
	
	}
	
}

