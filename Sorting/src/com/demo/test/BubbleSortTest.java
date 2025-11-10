package com.demo.test;

import java.util.Arrays;
import java.util.Scanner;

import com.demo.sort.BubbleSort;

public class BubbleSortTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size : ");
		int no=sc.nextInt();
int arr[]=new int[no];
BubbleSort bs=new BubbleSort();
bs.acceptData(arr);
//int ans[]=bs.bubbleSortNormal(arr);
//System.out.println(Arrays.toString(ans));
//int ans1[]=bs.bubbleSortImproved(arr);
//System.out.println(Arrays.toString(ans1));
int res[]=bs.bubbleSortImprovedDesc(arr);
System.out.println(Arrays.toString(res));
	}

}
