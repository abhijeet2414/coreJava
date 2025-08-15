package basic;

public class Son1 extends Father{

	public void Mobile()
	{
		System.out.println(" I phone 10");
	}
	
	public void car()
	{
		System.out.println("Tata");
	}
	
	public void land()
	{
		System.out.println("4 acre");
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Son1 son1=new Son1();
		son1.car();
		son1.land();
		son1.Mobile();
		System.out.println("############################");
		
		Father f1=new Son1();
		f1.car();
		f1.land();
		f1.Mobile();
		
		Father s1=new Father();
		s1.land();
		s1.Mobile();
		s1.car();

	}

}
