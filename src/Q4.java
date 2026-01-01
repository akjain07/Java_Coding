import java.util.Scanner;

public class Q4 {

//	4. Write a Java program to convert a string to uppercase.
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String str=sc.nextLine();
		
		String str2=convertUpper(str);
		System.out.println(str2);

	}
	
	public static String convertUpper(String str) {
		
		char[] ch=str.toCharArray();
		int len=ch.length;
		for(int i=0;i<len;i++) {
			if(ch[i]>='a' && ch[i]<='z') {
				ch[i]=(char)(ch[i]-32);
			}
			else if(ch[i]>='A' && ch[i]<='Z') {
				ch[i]=(char)(ch[i]+32);
			}
		}
		
		return new String(ch);
	}

}
