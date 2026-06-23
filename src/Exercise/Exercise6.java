package Exercise;
import java.util.Scanner;
public class Exercise6 {
	public static void main(String[] args) {
		System.out.println("Enter email:");
		Scanner sc=new Scanner(System.in);
		String email=sc.next();
		if(email.endsWith("@company.com")) {
			System.out.println("Valid company email");
		}
		else {
			System.out.println("InValid company email");
		}
	}

}
