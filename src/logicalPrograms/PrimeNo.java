package logicalPrograms;

public class PrimeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 92;
		int diviser=0;

		for (int i = 2; i < a; i++) {
			if (a % i == 0) {
				diviser++;
				break;
			}

		}
		if(diviser==1)
		{
			System.out.println(a+" is not prime no");
		}
		else {
			System.out.println(a+" is prime no");
		}
		

	}

}
