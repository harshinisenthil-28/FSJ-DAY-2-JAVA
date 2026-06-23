package Exercise;
import java.util.*;
public class exercise1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the length of an array:");
		int n=sc.nextInt();
		System.out.println("Enter the elements of an array:");
		int[] salary=new int[n];
		for(int i=0;i<n;i++) {
			salary[i]=sc.nextInt();
		}
		System.out.println("To find max salary:");
		int max=salary[0];
		int min=salary[0];
		for(int j=1;j<salary.length;j++) {
			if(salary[j]>max) {
				max=salary[j];
			}
		}
		System.out.println(max);
		System.out.println("To find min salary:");
		for(int j=1;j<salary.length;j++) {
			if(salary[j]<min) {
				min=salary[j];
			}
		}
		System.out.println(min);
		System.out.println("Sum of an array :salary:");
		int sum=0;
		for(int k=0;k<salary.length;k++) {
			sum+=salary[k];
		}
		System.out.println(sum);
	}

}
