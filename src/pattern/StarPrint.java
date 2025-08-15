package pattern;

public class StarPrint {

	public static void main(String[] args) {
//		System.out.println("@");
//		
//		for(int i=0;i<=4;i++)
//		{
//			System.out.println("*");
//		}
//		
//		for(int j=0;j<=4;j++)
//		{
//			System.out.print("#");
//		}
//		System.out.println();
//		
//		for(int k=0;k<=4;k++)
//		{
//			for(int l=0;l<=4;l++)
//			{
//				System.out.print("$");
//			}
//			System.out.println();
//		}
		
		int a=1;
		int space=4;
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<=space;k++)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=a;j++)                 
			{                                      
				System.out.print("*");
			}
			System.out.println();
			a++;
			space--;
		}

	}

}
