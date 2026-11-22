package com.sha.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOfOccurerenceOfWords_And_Character {

	public static void main(String[] args) {
		
		//Finding and counting the occurrence of words by java8
		List<String> list = Arrays.asList("java","C++","python","java","C++","python","java");
		
  Map<String, Long>	map =	list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
  
	
	  Set<Map.Entry<String, Long>> entrySet = map.entrySet();
	  
	  for(Map.Entry<String, Long> entry : entrySet) {
	  
	  System.out.println(entry.getKey() + ": " + entry.getValue()); }
	 
	  System.out.println("\n"); 
        System.out.println(map);   // Directly you can also get counts
        System.out.println("\n");
        
      //By using java 7
        
       String[] arr = {"java","C++","java","C++","python","java"};
       
         Map<String, Integer> mapp = new HashMap<>();
         
         for(String words : arr) {
        	 
        	 if(mapp.get(words) == null) {
        		 
        		 mapp.put(words, 1);
        		 
        	 }else {
        		 mapp.put(words, mapp.get(words)+1);
        	 }
         }
         
        Set<Map.Entry<String,Integer>> entrySet1= mapp.entrySet();
        
        for(Map.Entry<String,Integer> entry : entrySet1) {
        	
        	System.out.println(entry.getKey()+": " + entry.getValue());
        }
        
        
        
        // WITH REFERENCE TO THE SAME QUESTION, PLEASE FIND THE COUNT OF DUPLICATE ELEMENTS
       Map<String, Long> duplicateWords= list.stream().filter(word -> Collections.frequency(list, word)>1) //keep in your mind 
                     .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
       
       System.out.println("\n");
       System.out.println(duplicateWords);
       System.out.println("\n");
       
       
       // NOW COUNT THE OCCURRENCE OF CHARACTER FROM GIVEN WORDS
       // By Stream java8 function 
       String str = "shankar";
       
     Map<Character, Long> charCounnt = str.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(s->s , LinkedHashMap::new ,Collectors.counting()));
     
     System.out.println("CharCount: "+ charCounnt);
     System.out.println("\n");
     
     //// JAVA 7 
     
     char[] c = str.toCharArray();
     
      Map<Character, Integer> map1 = new LinkedHashMap<>();
      
      for(char cc : c) {
    	  
    	  if(map1.get(cc) == null) {
    		  
    		  map1.put(cc, 1); 
    		  
    	  }else {
    		  map1.put(cc, map1.get(cc)+1);
    	  }
      }
      
      for(Map.Entry<Character, Integer> entry : map1.entrySet()) {
    	  
    	  System.out.println(entry.getKey()+": "+ entry.getValue());
      }
	}
	
}
