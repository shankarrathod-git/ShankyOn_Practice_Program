package com.sha.array;

import java.util.List;
import java.util.stream.Collectors;

public class CountAndprintAlphabet {

	public static String compressed(String str) {

		// Input : AAABBBBCCA
		// output: 3A4B2C1A
		// need to append
        //Using StringBuilder avoids creating multiple immutable String objects.
		StringBuilder sb = new StringBuilder();
		int count = 1;

		for (int i = 1; i < str.length(); i++) {

			if (i == str.length() || str.charAt(i) != str.charAt(i - 1)) {

				sb.append(count).append(str.charAt(i - 1));

				count = 1;
			} else {
				count++;
			}
		}

		// for last condition
		sb.append(count).append(str.charAt(str.length() - 1));
		return sb.toString();
	}

	
	public static String compressedStream(String str) {
		
		List<Character> charlist =	str.chars().mapToObj(c ->(char) c).collect(Collectors.toList());
		 
	       int i = 0;
	       
	        StringBuilder sb = new StringBuilder()
	;       while(i < charlist.size()) {
	    	   
	    	char current = charlist.get(i);
	    	
	    	int count = 1;
	    	
			/*
			 * Inner loop: checks the next characters (i + count) as long as they are the same as current.
	           Increments count for each consecutive match.
			 */    	  
	    	while(i+count < charlist.size() && charlist.get(i+count) == current) {
	    		  
	    		  count++;
	    	  }
	    	
	    	 sb.append(count).append(current);
	    	 i += count;
	       }

	      return sb.toString();
	}
	
	public static void main(String[] args) {

		String str = "AAABBBBCCA";

		System.out.println(compressed(str));
		
		//With Java-8 stream
		// Input : AAABBBBCCA
	    // output: 3A4B2C1A
		System.out.println("\n");
		System.out.println(compressedStream(str));
		
	}
	
}
