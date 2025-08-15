package logicalPrograms;

public class WhiteSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="abhi j e e t";
		int count=0;
		
		for(int i=0;i<=a.length()-1;i++)
		{
			char b=a.charAt(i);
			if(b==' ')
			{
				count++;
			}
		}
		System.out.println(count);
	}

}
