package com.neyar.step.week2;
import java.util.Scanner;

public class BookCodeValidator {

	public static String normalizeCode(String raw) {
		raw = raw.trim();
		String normalize = raw.substring(0,3).toUpperCase() + raw.substring(3);
		return normalize;
	}
	public static String validateAndFormat(String code) {
		if(code.length() != 13) {
			return "Invalid: Wrong Length";
		}
		boolean isChar = true;
		boolean isDigit = true;
		for(int i=0;i<3;i++) {
			if(!Character.isLetter(code.charAt(i))) {
				isChar = false;
				break;
			}
		}
		for(int i=3;i<13;i++) {
			if(!Character.isDigit(code.charAt(i))) {
				isDigit = false;
				break;
			}
		}
		if(!isChar) {
			return "Invalid: publisher code must be 3 letters";
		}
		if(!isDigit) {
			return "Invalid: non-digit body";
		}
		StringBuilder sb = new StringBuilder();
		sb.append("[");
		sb.append(code.substring(0,3));
		sb.append("] ");
		sb.append("YEAR: ");
		sb.append(code.substring(3,7));
		sb.append(" | CATALOG: ");
		sb.append(code.substring(7));
		return sb.toString();
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter ISBN Code: ");
		String code = sc.nextLine();
		System.out.println(validateAndFormat((normalizeCode(code))));
		sc.close();

	}

}
