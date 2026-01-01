import java.util.Scanner;

public class Trial {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string");
		String str = sc.nextLine();
		String newStr = sortArr(str);
		System.out.println(newStr);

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
