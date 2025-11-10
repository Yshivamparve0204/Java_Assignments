package com.demo.sort;

import java.util.Arrays;

public class QuickSort {
	public void quickSort(int[] arr, int first, int last) {
		int pivot, i, j;
		if(first<last) {
			pivot = first;
			i=first;
			j=last;
			while(i<j) {
				while(arr[i]<=arr[pivot]&&i<last) {
					i++;
				}
				while(j>pivot&&arr[j]>arr[pivot]) {
					j--;
				}
				if(i<j) {
					int temp = arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			int temp = arr[pivot];
			arr[pivot]=arr[j];
			arr[j]=temp;
			quickSort(arr,first,j-1);
			quickSort(arr,i,last);
		}
		System.out.println(Arrays.toString(arr));
	}

}
