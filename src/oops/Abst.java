package oops;

public abstract class Abst {
	
	public abstract void demo();
	public abstract void demo1();
	public static void  demo3()
	{
		System.out.println("complete method");
	}
	
	Abst(int a)
	{
		System.out.println("hi");
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Abst.demo3();
//		Abst abst=new Abst(4);
		
		
		

	}

}
