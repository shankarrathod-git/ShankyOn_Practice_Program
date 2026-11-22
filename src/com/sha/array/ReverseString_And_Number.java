package com.sha.array;

public class ReverseString_And_Number {

	public static void main(String[] args) {
		
      String reversed = "";
	  String str = "shankar";	
      
		String orgStr = str;
		
		char[] arr = str.toCharArray();
		
		for( int i = arr.length-1; i>=0; i--) {
			
			reversed = reversed + str.charAt(i);
			
			}
		
			/*
			 * if(orgStr.equals(reversed)) {
			 * 
			 * System.out.println("Palindrome String "+ reversed); }else {
			 * 
			 * System.out.println("Not Palindrome String "+ reversed);
			 * 
			 * }
			 */
		
		System.out.println(reversed);
		System.out.println("\n");
		
		
		//String builder
		StringBuilder sb = new StringBuilder(str);

		StringBuilder rev = sb.reverse();

		System.out.println(rev);
	}

}
