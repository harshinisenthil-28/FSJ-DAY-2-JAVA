package Exercise;
import java.util.Scanner;
public class Exercise8 {

	public static void main(String[] args) {
		System.out.print("Enter phone number: ");
		Scanner sc=new Scanner(System.in);
		String n=sc.next();
		StringBuilder num=new StringBuilder("******");
		for(int i=6;i<10;i++) {
			num.append(n.charAt(i));
		}
		System.out.println(num);
	}

}
