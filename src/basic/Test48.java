package basic;

public class Test48 {
	
	int a=12;
	static int b=14;
	
	String color;
    int speed;
    
    Test48(String color,int speed)
    {
    	this.color=color;
    	this.speed=speed;
    }

    // Method (behavior)
    void drive() {
        System.out.println("The car is driving. Color: " + color + ", Speed: " + speed);
    }
	
	void demo()
	{
		int a=40;
		int b=60;
		System.out.println(a);
		System.out.println(b);
		System.out.println(this.a);
		System.out.println(this.b);
		System.out.println(this);
		
	}
	
	static void demo1()
	{
		int a=89;
		int b=23;
		System.out.println(Test48.b);
////		Test48 test48=new Test48();
//		System.out.println(test48.a);
		System.out.println();
	}
	
	
	
//	Test48(int c,int d)
//	{
//		a=c;
//		b=d;
//		System.out.println(a+b);
//	}
	
//	public static void m1()
//	{
//		int a=10;
//		int b=45;
//		System.out.println(a);
//		System.out.println(b);
//		System.out.println(Test48.b);
//		Test48 jhk=new Test48();
//		System.out.println(jhk.a);
//		
//	}
//	
//	public void m2()
//	{
//		int a=23;
//		int b=65;
//		System.out.println(a);
//		System.out.println(b);
//		System.out.println(this.a);
//		System.out.println(Test48.b);
////		System.out.println(Test48.a);
//	}

	public final static  void main(String[] viraj) {
		// TODO Auto-generated method stub
//		m1();
//		System.out.println("-------------");
//		Test48 ss=new Test48();
////		ss.m2();
//		System.out.println(ss);
//		ss.demo();
//		Test48 test48=new Test48(45, 90);
		
//		String state="Maharashtra";
//		int age=30;
//		int height=172;
//		
//		if(state=="Maharashtra")
//		{
//			if(age<=30)
//			{
//				if(height>170)
//				{
//					System.out.println("Eligible for exam");
//				}
//				else {
//					System.out.println("Not eligible due to less height ");
//				}
//			}
//			else {
//				System.out.println("Not eligible due to age limit");
//			}
//		}
//		else {
//			System.out.println("Out of MH");
//		}
		
		Test48 mycar=new Test48("blue", 400);
//		mycar.color="red";
//		mycar.speed=140;
		mycar.drive();

	}

}
