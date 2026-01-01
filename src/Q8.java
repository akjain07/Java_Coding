import java.util.Scanner;

public class Q8 {

//	8. Write a Java program to count the number of words in a string.
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the string");
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String[] list=str.split(" ");
		int count=list.length;
		System.out.println(count);

	}

}
