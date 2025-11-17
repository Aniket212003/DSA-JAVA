package com.aniket;

import java.util.Arrays;

import com.aniket.sort.BubbleSort;

public class App 
{

	public static void main(String[] args) 
	{		
		int arr[] = {33,44,55,22,11};
		
		System.out.println("Array Before Sorting : " + Arrays.toString(arr));
		System.out.println("-----------------------------------------------");
		BubbleSort.bubbleSort(arr);
		System.out.println("After Sorting : " + Arrays.toString(arr));
		

	}

}
