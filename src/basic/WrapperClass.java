package basic;



public class WrapperClass {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		
		int a=40;
//		Integer bInteger=a;
//		System.out.println(bInteger);
//		char ab='t';
//		Character cd=ab;
//		System.out.println(cd);
//		int w=bInteger;
//		char y=cd;
//		System.out.println(w+" "+y );
//		Thread.sleep(2000);	
		
		
		
		try {
			System.out.println(a/0);
		} catch (Exception e) {
			System.out.println(e.getMessage());
//			e.printStackTrace();
		}
		finally {
			
		}
		
		

	}

}
