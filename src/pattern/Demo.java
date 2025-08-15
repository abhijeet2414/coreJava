package pattern;

public class Demo {

	public static void main(String []args)
	{
		
		int star=1;
		int space=4;
		int lines=9;
		for(int i=1;i<=lines;i++)
		{
			for(int k=1;k<=space;k++)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=star;j++)
			{
				System.out.print("*");
			}
			
			System.out.println();
			if(i<5)
			{
				star=star+2;
				space--;
			}
			else
			{
				star=star-2;
				space++;
			}
//			space++;
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
