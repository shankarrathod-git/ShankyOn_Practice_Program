package com.sha.array;

public class FindHighest_And_SecondHighestNo {

	public static void main(String[] args) {
		
		int[] arr = {5,2,7,3,1,0,12,11};
		
		int LargestNo = arr[0];
		
		//Finding the largestNo in given array
		
		for(int i = 0; i < arr.length; i++) {
			
			if(LargestNo < arr[i]) {
				
				LargestNo = arr[i];
			}
		}
		
		System.out.println("LargestNo: " + LargestNo);
		
		//Finding the second Largest no by using two for loop
		/*In this approach if there is two for loop means time complexity will be n^2 time quadraTICALLY grow
		 * space complexity will be 0(n)
		 *  n = arr.lenght(outer loop)
		*/
		
		int temp;
		
		for( int i = 0; i < arr.length; i++) {
			
			for(int j = i+1; j< arr.length; j++) {
				
				if(arr[i] > arr[j]) {
					
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		System.out.println("SecondlargestNo: "+ arr[arr.length-2]);
		System.out.println("\n");
		System.out.println("SecondlargestNo: "+ arr[arr.length-1]);
		
		//So to reduced time complexity we may go with this following approach
		int largestt  =0 ;
		int secndLargestt =0;
		
		for(int num : arr) {
			
			if(num > largestt) {
				
				secndLargestt = largestt;
			
			}else if(num > secndLargestt && num != largestt) {
				
				secndLargestt = num;
			}
				
		}
		
		//
		System.out.println("New Approach Largest : "+ largestt);
		System.out.println("New Approach SecondLargest : "+ secndLargestt);
	}
}
