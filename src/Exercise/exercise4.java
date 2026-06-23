package Exercise;
public class exercise4 {
	public static void main(String[] args) {
		int[][] mat= {
				{70,80,70,90},{90,100,100,100},{45,67,73,87}
	};
		int sum=0;
		int max=0;
		int i;
		for(i=0;i<mat.length;i++) {
			for(int j=0;j<mat.length;j++) {
				sum+=mat[i][j];
				if(sum>max) {
					max=sum;
				}
			}
			System.out.println("Mark of Student:"+i+" is "+sum);
		}
		System.out.println("avg mark of students: "+sum/i);
		System.out.println("topper student mark: "+max);
		
}
}