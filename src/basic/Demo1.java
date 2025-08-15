package basic;

public class Demo1 extends Demo{
	
	public void m2()
	{
		System.out.println("m2 child class");
	}
	
	public void m3()
	{
		System.out.println("m3 child class");
	}

	public static void main(String[] args) {
		// TODO Auto-g)enerated method stub
		
		Demo demo=new Demo1();
		Demo1 demo1=(Demo1)demo;
		

	}

}
