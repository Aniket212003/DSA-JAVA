package com.aniket.sort;

public class MySort 
{
	
	/*
	 * Time Complexity of Simple Bubble Sort is O(n^2)
	 * This is the Worst Case Bcoz if the Array is Sorted then also it will
	 * take same time complexity as O(n^2)
	 */
	public static void bubbleSort(int arr[])
	{
		int n = arr.length;
		int i;
		for(i=n-1;i>0;i--)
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
		System.out.println("Value of i : " + i);
	}
	
	
	/*
	 * This is Improved Bubble Sort Best Case Time Complexity is O(n)
	 * and Worst Case Time Complexity is O(n^2)
	 */
	public static void improvedBubbleSort(int arr[])
	{
		int n = arr.length;
		int i;
		for(i=n-1;i>0;i--)
		{
			boolean sorted = true;
			for(int j=0;j<i;j++)
			{
				if(arr[j]>arr[j+1])
				{
					sorted = false;
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
			
			if(sorted==true)
				break;
		}
		System.out.println("Value of i : " + i);
	}
	
	//arr=[33,22,11,44,55]
	/*
	 * This is Insertion Sort, Works on Shift Operations
	 * Time Complexity :
	 * - Best Case  : O(n)
	 * - Worst Case : O(n^2)
	 */
	public static void insertionSort(int arr[])
	{
		int n = arr.length;
		int j;
		for(int i=1;i<n;i++)
		{
			int temp = arr[i];
			for(j=i-1;j>=0;j--)
			{
				if(arr[j]>temp)
				{
					arr[j+1] = arr[j];
				}
				else
				{
					break;
				}
			}
			
			arr[j+1] = temp;
		}
	}
	
	
}
