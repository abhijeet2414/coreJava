package array;

public class ReverseArray1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a[]= {"abhi","mohini","Appa","minu","Kaka","Bapu"};
		
		for(int i=0;i<=a.length-1;i++)
		{
			System.out.print(a[i]+",");
		}
		System.out.println();
		
		for(int i=0;i<=(a.length-1)/2;i++)
		{
			String b;
			b=a[i];
			a[i]=a[(a.length-1)-i];
			a[(a.length-1)-i]=b;
			
		}
		for(int i=0;i<=a.length-1;i++)
		{
			System.out.print(a[i]+",");
		}

	}

}
