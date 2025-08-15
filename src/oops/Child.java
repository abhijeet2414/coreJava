package oops;

public class Child extends Parent {
	
	public static void m3()
	{
		System.out.println("child static method");
	}
	public static void m1()
	{
		System.out.println("child static method");
	}
	public void m2()
	{
		System.out.println("child non-static method");
	}
	public void m4()
	{
		System.out.println("child non-static method");
	}
	public static void m4(int r)
	{
		System.out.println("hi");
	}
	public static void main(int num)
	{
		System.out.println("main method 1");
	}
	public static void main(char t)
	{
		System.out.println("main method 2");
	}
	
	public static void main(String[] arg)
	{
		Parent parent=new Child();
		Child child=new Child();
		parent.abhijeet();
		parent.ashok();
//		Parent.m1();
//		System.out.println("==========================");
//		Child child=new Child();
//		child.m1();
//		child.m2();
//		child.m3();
//		child.m4();
//		main('s');
//		main(200);
		
		
		
		
		
		
		
	}

}
