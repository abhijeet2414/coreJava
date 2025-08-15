package logicalPrograms;

public class ReverseNo {

	public static void main(String[] args) {
		int a=99887766;
		String org=Integer.toString(a);
		String rev="";
		
		for(int i=org.length()-1;i>=0;i--)
		{
			rev=rev+org.charAt(i);
		}
		System.out.println(rev);
		int revNum=Integer.parseInt(rev);
		System.out.println(revNum);

	}

}
