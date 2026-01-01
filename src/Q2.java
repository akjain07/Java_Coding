import java.util.Scanner;

public class Q2 {

//	2. Write a Java program to check if a string is a palindrome.
	public static void main(String[] args) {
		
		System.out.println("Enter the string");
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		
		if(isPalindrome(str)) {
			System.out.println("It's a palindrome");
		}
		else {
			System.out.println("It's NOT a palindrome");
		}

	}
	
	public static boolean isPalindrome(String str) {
		boolean isPal=true;
		char[] ch=str.toCharArray();
		int j=ch.length-1;
		for(int i=0;i<ch.length;i++) {
			if(ch[i]!=ch[j]) {
				isPal=false;
				break;
			}
			j--;
		}
		
		
		return isPal;
	}

}
