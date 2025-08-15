package logicalPrograms;

public class Palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String org="eye";
		String rev="";
		
		for(int i=org.length()-1;i>=0;i--)
		{
			rev=rev+org.charAt(i);
		}
		System.out.println(rev);
		System.out.println(org);
		
		if(org.equals(rev))
		{
			System.out.println("palindrom string");
		}
		else {
			System.out.println("not palindrom");
		}

	}

}
