package basic;

public class Variabls {

	int a = 49;
	static int b = 50;
	String c = "Abhijeet";
	static float d = 876.7f;
	
	public Variabls(int d)
	{
		System.out.println("8");
	}
	
	public Variabls()
	{
		this(4);
	}
	
	public void m1()
	{
		
		int a=22;
		int b=65;
		String c="Patil";
		float d=56.9f;
		System.out.println(a);
		System.out.println(this.a);
		System.out.println(b);
		System.out.println(this.b);
		System.out.println(Variabls.b);
		System.out.println(c);
		System.out.println(this.c);
		System.out.println(d);
		System.out.println(Variabls.d);
		System.out.println("================================");
		System.out.println(this);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int a = 39;
//		String c = "Mohini";
//		float d = 48.5f;
//		System.out.println(a);
		Variabls v = new Variabls();
		v.m1();
		System.out.println("#######################");
		System.out.println(v);
		
		System.out.println();
//		System.out.println(v.a);
//		System.out.println(Variabls.b);
//		System.out.println(v.b);
//		System.out.println(c);
//		System.out.println(v.c);
//		System.out.println(d);
//		System.out.println(Variabls.d);
//		System.out.println("-----------------");
//		v.m1();
//		int a=-10;
////		System.out.println(++a); //11
//		System.out.println(-a);
		

	}

}
