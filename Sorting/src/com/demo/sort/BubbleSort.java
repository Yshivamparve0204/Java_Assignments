package com.demo.sort;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {

	public int[] acceptData(int[] arr) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array element: ");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		return arr;
	}

	public int[] bubbleSortNormal(int[] arr) {
		// TODO Auto-generated method stub
		for(int i=0;i<arr.length;i++)
		{
			for(int j=1;j<arr.length-i;j++)
			{
				if(arr[j-1]>arr[j])
				{
					int temp=arr[j-1];
					arr[j-1]=arr[j];
					arr[j]=temp;
				}
			}
		}
		return arr;
	}

	public int [] bubbleSortImproved(int[] arr) {
		// TODO Auto-generated method stub
		
		for(int i=0;i<arr.length;i++)
		{
			boolean flag=false;
			for(int j=1;j<arr.length-i;j++)
			{
				if(arr[j-1]>arr[j])
				{
					flag=true;
					int temp=arr[j-1];
					arr[j-1]=arr[j];
					arr[j]=temp;
				}
			}
			System.out.println(Arrays.toString(arr));
			if(!flag){
				break;
			}
		}
		
		return arr;
		
	}

	public int[] bubbleSortImprovedDesc(int[] arr) {
		// TODO Auto-generated method stub
		for(int i=0;i<arr.length;i++)
		{
			boolean flag=false;
			for(int j=1;j<arr.length-i;j++)
			{
				if(arr[j-1]<arr[j])
						{
					flag=true;
					int temp=arr[j-1];
					arr[j-1]=arr[j];
					arr[j]=temp;
						}
			}
			if(!flag)
			{
				break;
			}
			System.out.println("iteration is:"+i);
		}
		return arr;
	}

}
