package basic;

public class Demo {

	private int balance;

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		if (balance >= 1000) {
			this.balance = balance;
		} else {
			System.out.println("you have minimum balance");
		}
	}

	public static void main(String[] args) {
//		Demo demo = new Demo();
//		demo.setBalance(1100);
//		System.out.println(demo.getBalance());
//		System.out.println();
		int a[] = { 4, 7, 1, 7, 9 };
		boolean isPalindrom=true;
		
		for(int i=0;i<a.length/2;i++)
		{
			if(a[i]!=a[a.length-1-i])
			{
				isPalindrom=false;
				
			}
		}
		if(isPalindrom==true)
		{
			System.out.println("Given array is palindrom");
		}
		else {
			System.out.println("Given array is not palindrom");
		}
		

	}
}
