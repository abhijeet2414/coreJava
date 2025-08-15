package array;

public class ReverseArray {

	public static void main(String[] args)  {
		// Reversing array by printing it in reverse way
		
		int a[]= {35,76,23,02,54,34};
		
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+",");
		}
		System.out.println();
		
		for(int i=a.length-1;i>=0;i--)
		{
			System.out.print(a[i]+",");
		}
//		Thread.sleep(2000);
		

	}

}
