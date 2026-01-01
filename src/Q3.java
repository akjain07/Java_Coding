import java.util.Scanner;

public class Q3 {

//	3. Write a Java program to count vowels in a string.
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String str=sc.nextLine();
		int count=countVowel(str);
		System.out.println(count);

	}
	
	public static int countVowel(String str) {
		int count=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch== 'a'|| ch== 'i'|| ch=='o'|| ch=='e'|| ch=='u') {
				count++;
			}
		}
		
		
		return count;
	}

}
