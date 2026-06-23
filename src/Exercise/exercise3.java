package Exercise;
import java.util.*;
public class exercise3 {

	public static void main(String[] args) {
		ArrayList <Integer> arr=new ArrayList <>();
		arr.add(0);
		arr.add(5);
		arr.add(0);
		arr.add(3);
		arr.add(8);
		arr.add(0);
		arr.add(2);
		arr.add(0);
		arr.add(9);
		arr.add(1);
		int count=0;
		int[] ans=new int[arr.size()];
		int j=0;
		for(int i=0;i<arr.size();i++) {
			if(arr.get(i)!=0) {
				ans[j]=arr.get(i);
				j++;
			}
		}
		while(j<ans.length) {
			ans[j]=0;
			j++;
		}
		for(int k=0;k<ans.length;k++) {
			System.out.println(ans[k]);
		}
	}

}
