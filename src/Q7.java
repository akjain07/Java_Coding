import java.util.Scanner;

public class Q7 {

//	7. Write a Java program to check if two strings are anagrams(having same alphabets).
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the first string :");
		String str1=sc.nextLine();
		System.out.println("enter the secondstring :");
		String str2=sc.nextLine();
		String newStr1=sortArr(str1);
		String newStr2=sortArr(str2);
		isAnagram(newStr1,newStr2);

	}
	
	public static void isAnagram(String str1, String str2) {
		if(str1.equalsIgnoreCase(str2)) {
			System.out.println("They are anagrams");
		}
		else {
			System.out.println("They are NOT anagrams");
		}
	}
	
	public static String sortArr(String str) {
		char[] ch = str.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			char temp = ch[i];
			for (int j = i + 1; j < ch.length; j++) {
				if (temp > ch[j]) {
					ch[i] = ch[j];
					ch[j] = temp;
					temp = ch[i];
				}
			}
		}
		return new String(ch);
	}

}
