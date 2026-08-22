package com.neyar.step.week2;
import java.util.Scanner;

public class WordReversal {

	public static String reverseEachWord(String sentence) {
		String[] words = sentence.split(" ");
		
		StringBuilder reversedWords = new StringBuilder();
		for(int i=0;i<words.length;i++) {
			StringBuilder sb = new StringBuilder(words[i]);
			sb.reverse();
			reversedWords.append(sb + " ");
		}
		return reversedWords.toString();
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a sentence: ");
		String sentence = sc.nextLine();
		System.out.println(reverseEachWord(sentence));
		sc.close();

	}

}
