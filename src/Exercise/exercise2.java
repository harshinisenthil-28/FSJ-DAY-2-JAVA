package Exercise;
import java.util.*;
public class exercise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> arr=new ArrayList<>();
		arr.add(12);
		arr.add(45);
		arr.add(67);
		arr.add(23);
		arr.add(89);
		arr.add(89);
		arr.add(34);
		arr.add(56);
		Collections.sort(arr);
		int[] ans=new int[arr.size()];
		ans[0]=arr.get(0);
		int j=1;
			for(int i=1;i<arr.size();i++) {
				if(j<arr.size() && arr.get(i)!=ans[j-1] ) {
					ans[j]=arr.get(i);
					j++;
			}
				
			}
			System.out.println(ans[j-2]);

}
}
