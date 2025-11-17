package com.aniket.sort;

public class BubbleSort 
{
	
	/*
	 * Time Complexity of Simple Bubble Sort is O(n^2)
	 * This is the Worst Case Bcoz if the Array is Sorted then also it will
	 * take same time complexity as O(n^2)
	 */
	public static void bubbleSort(int arr[])
	{
		int n = arr.length;
		for(int i=n-1;i>0;i--)
		{
			for(int j=0;j<i;j++)
			{
				if(arr[j]>arr[j+1])
				{
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
	}
}
