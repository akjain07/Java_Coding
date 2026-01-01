import java.util.Scanner;

public class Q10 {

//	Write a Java program to find the longest substring without repeating characters.
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the string");
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		String result = longSubString(str);
		System.out.println(result);
	}

	public static String longSubString(String str) {
		String updated = new String();
//		aabbcdfhjj [1,5,6,2]
		int[] freq=new int[26];
		
		return updated;
	}

}
