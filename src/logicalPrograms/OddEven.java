package logicalPrograms;

public class OddEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int no = 153;
		int sum = 0;

		for (int i = no; i > 0; i /= 10) // (i=i/10)=(i/=10)
		{
			int rem = i % 10;
			sum = sum + (rem * rem * rem); // sum+=rem*rem*rem;
		}
		if (sum == no) {
			System.out.println(no + " is amstrong number");
		} else {
			System.out.println(no + " is not amstrong number");
		}

	}

}
