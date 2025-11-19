package com.aniket;

import java.util.Arrays;

import com.aniket.sort.MySort;

public class App 
{

	public static void main(String[] args) 
	{		
		int arr[] = {11,22,33,44,55};
		
		System.out.println("Array Before Sorting : " + Arrays.toString(arr));
		System.out.println("-----------------------------------------------");
		//MySort.bubbleSort(arr);
		MySort.improvedBubbleSort(arr);
		System.out.println("After Sorting : " + Arrays.toString(arr));
		

	}

}
