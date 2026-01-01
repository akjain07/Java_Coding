import java.util.Scanner;

public class Q9 {

//	9. Write a Java program to replace all spaces in a string with hyphens.
	public static void main(String[] args) {
		
		System.out.println("Enter the string");
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String result = manualReplace(str);
		System.out.println(result);
	}
	
	public static String manualReplace(String str) {
		char[] ch=str.toCharArray();
		String updated = new String();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]==' ') {
				ch[i]='-';
				updated+=ch[i];
			}
			else {
				updated+=ch[i];
			}
		}
		
		
		
		return updated;
	}

}
