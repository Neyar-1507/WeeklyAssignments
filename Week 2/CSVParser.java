package com.neyar.step.week2;
import java.util.Scanner;

public class CSVParser {

	public static void parseInventoryRecord(String csvLine) {
		String[] words = csvLine.split(",");
		if(words.length == 3) {
			System.out.printf("Product: %-20s | SKU: %s | Qty: %s\n",words[0],words[1],words[2]);
		}
		else {
			System.out.println("Invalid Record");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter no of records: ");
		int n = sc.nextInt();
		sc.nextLine();
		String[] csvLines = new String[n];
		for(int i=0;i<csvLines.length;i++) {
			System.out.print("Enter the csv Line: ");
			String csv = sc.nextLine();
			csvLines[i] = csv;
		}
		for(String csv: csvLines) {
			parseInventoryRecord(csv);
		}
		sc.close();

	}

}
