package exception;

public class TryCatch {

	public static void main(String[] args) {
		
		String a=null;
		
		try {
			System.out.println(a.charAt(25));
		} catch (NullPointerException e) {
			System.out.println(e.getMessage());
//			e.printStackTrace();
		}
		catch (StringIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
			System.out.println("done");

	}

}
	