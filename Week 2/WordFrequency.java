package com.neyar.step.week2;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordFrequency {

	public static void printFilteredWordFrequency(String feedback) {
		String[] filler = {"the", "was", "and", "a", "is", "an", "of", "in"};
		
		String sentence = feedback.toLowerCase();
		sentence = sentence.replace(",","");
		sentence = sentence.replace(".","");
		String[] words = sentence.split("\\s+");
		 
		ArrayList<String> filteredWords = new ArrayList<>();
		HashMap<String, Integer> frequency = new HashMap<>();
		
		for(String word:words) {
			boolean isFiller = false;
			for(String f:filler) {
				if(word.equals(f)) {
					isFiller = true;
					break;
				}
			}
			if(!isFiller) {
				filteredWords.add(word);
			}
		}
		
		for(String word:filteredWords) {
			if(frequency.containsKey(word)) {
				frequency.put(word,frequency.get(word)+1);
			}
			else {
				frequency.put(word, 1);
			}
		}
		
		
		List<Map.Entry<String, Integer>> entryList = new ArrayList<>(frequency.entrySet());
		entryList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
		for (Map.Entry<String, Integer> entry : entryList) {
		    System.out.println(entry.getKey() + ": " + entry.getValue());
		}
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a sentence: ");
		String sentence = sc.nextLine();
		printFilteredWordFrequency(sentence);
		sc.close();
	}

}
