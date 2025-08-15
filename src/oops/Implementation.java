package oops;

public class Implementation implements Interface1,Interface2{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Implementation implementation=new Implementation();
		implementation.m1();
		implementation.m2();
		implementation.m3();
		
		Interface1 I1=new Implementation();
		I1.m1();
		I1.m2();
		
		Interface2 I2=new Implementation();
		I2.m2();
		I2.m3();

	}

	@Override
	public void m3() {
		System.out.println("m3");
		
	}

	@Override
	public void m1() {
		System.out.println("m1");		
	}

	@Override
	public void m2() {
		System.out.println("m2");		
	}

}
