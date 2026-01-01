import java.util.Scanner;

public class Q1 {

//	Write a Java program to reverse a string.
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string");
		String str=sc.nextLine();
		
		String str2="";
		char[] ch=str.toCharArray();
		for(int i=ch.length-1;i>=0;i--) {
			str2+=ch[i];
		}
		
		System.out.println(str2);

		

	}

}
