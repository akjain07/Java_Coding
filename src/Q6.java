import java.util.ArrayList;
import java.util.Scanner;

public class Q6 {

//	6. Write a Java program to find the first non-repeating character in a string.
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string: ");
		String str=sc.nextLine();
		char ch = nonRepeat(str);
		System.out.println(ch);

	}

	public static char nonRepeat(String str) {
		char[] ch=str.toCharArray();
		char rev='0';
//		ccfgh
		int[] arr=new int[ch.length];
		boolean repeat=false;
		for(int i=0;i<ch.length;i++) {
			int count=1;
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
					ch[j]='0';
				}
			}
			arr[i]=count;
		}
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==1) {
				if(ch[i]!='0') {
					rev=ch[i];
					break;
				}

			}
		}
		

		return rev;
		
	}
}
