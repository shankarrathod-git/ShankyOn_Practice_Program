package com.sha.array;

//Move all zeros in array at last of the array.
public class Move_Zeroes {

	// using swap element concepts
	/*
	 * public static void zerosMove(int[] arr) {
	 * 
	 * int lastNonZeroFoundAt = 0;
	 * 
	 * for (int i = 0; i < arr.length; i++) { if (arr[i] != 0) {
	 * 
	 * int temp = arr[lastNonZeroFoundAt]; arr[lastNonZeroFoundAt] = arr[i]; arr[i]
	 * = temp;
	 * 
	 * lastNonZeroFoundAt++;
	 * 
	 * } } }
	 * 
	 * public static void main(String[] args) {
	 * 
	 * int[] arr = {5,0,2,0,7};
	 * 
	 * zerosMove(arr);
	 * 
	 * System.out.print("Result : "); for(int num : arr) {
	 * 
	 * System.out.print(num + " "); } }
	 */
	
	public static void zeros(int[] arr) {
		
		int lastNonZeroFoundAt = 0;
		
		for( int i = 0; i< arr.length; i++) {
			
			if( arr[i] != 0) {
				
				int temp = arr[lastNonZeroFoundAt];
				arr[lastNonZeroFoundAt] = arr[i];
				arr[i] = temp;
				
				lastNonZeroFoundAt++;
				
			}
		}
	  }
	
	public static void main(String[] args) {
		
	  int[] arr = {7,0,5,0,2};
	  
	    zeros(arr);
	    
	    for(int num : arr) {
	    	
	    	System.out.print(num + " ");
	    }
	  }
	}
