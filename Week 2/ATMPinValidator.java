package com.neyar.step.week2;
import java.util.Scanner;

public class ATMPinValidator {

	public static void checkPinLength(String pin) {
		if(pin.length() == 4) {
			System.out.println("PIN Length OK");
		}
		else {
			System.out.println("Invalid Pin - must be exactly 4 digits");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter PIN: ");
		String pin = sc.nextLine();
		checkPinLength(pin);
		sc.close();

	}

}
