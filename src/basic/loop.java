package basic;

public class loop {

	public static void main(String... raj) {

		AccessSpecifier.m1();
		AccessSpecifier.m5();
		AccessSpecifier.m7();
		
		AccessSpecifier accessSpecifier=new AccessSpecifier();
		accessSpecifier.m2();
		accessSpecifier.m6();
		accessSpecifier.m8();
		
		accessSpecifier.m1();
		accessSpecifier.m5();
		accessSpecifier.m7();
		
		
//		for (;;)// infinite loop
//		{
//			System.out.println("hi");
//		}

//		for(int i=0;true;i++)   infinite loop;
//		{
//			System.out.println("hello");
//		}

	}

}
