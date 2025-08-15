package logicalPrograms;

public class NoSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=5;
		int sum=0;
		
		for(int i=num;i>0;i=i/10)
		{
			int rem=i%10;
			sum=sum+rem;
		}
		System.out.println(sum);

	}

}
