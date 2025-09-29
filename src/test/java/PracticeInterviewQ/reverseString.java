package PracticeInterviewQ;

import java.util.Scanner;

public class reverseString {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the string to reverse it : ");
		String str = scan.nextLine();
		String revString = "";
		for (int i = str.length() - 1; i >= 0; i--) {
				revString += str.charAt(i);
		}
		System.out.println("Reverse string is : " + revString);
		
		if(str.equals(revString)) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not a Palindrome");
		}
	}
}
