import java.util.Scanner;

public class Q5 {

//	5. Write a Java program to remove duplicate characters from a string.
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string:");
		String str=sc.nextLine();
		String str2=removeChar(str);
		System.out.println("updated string is "+str2);
	}
	
	public static String removeChar(String str) {
		String emp="";
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			
			for(int j=i+1;j<ch.length;j++) {
				if(ch[j]==ch[i]) {
					
					ch[j]='0';
				}
				
			}
			if(ch[i]!='0') {
				emp+=ch[i];
			}
		}
		return emp;
		
	}

}
