package basic;

import java.security.PublicKey;

public class ThisSuper {
	
	static int a=100;
	static String b="Patil";
	
	ThisSuper()
	{
		System.out.println("hi");
	}
	ThisSuper(int w)
	{
		this();
		System.out.println("hello");
	}
	
	 void m1()
	{
		int a=200;
		String b="karambalkar";
		System.out.println(a);
		System.out.println(ThisSuper.a);
		System.out.println(b);
		System.out.println(ThisSuper.b);
	}
	 
	 void m2()
	 {
		 System.out.println(this);
	 }

	public static void main(String[] args) {
		ThisSuper xSuper=new ThisSuper();
//		xSuper.m1();
		System.out.println(xSuper);
		xSuper.m2();
		ThisSuper ee=new ThisSuper( 10);

	}

}
