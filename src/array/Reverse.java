package array;

import java.util.Arrays;

public class Reverse {

	public static void main(String[] args) {
//		reversing an array by changing its indexes
		String a[]= {"abhi","mohini","Appa","minu"};
		
		for(int i=0;i<=a.length-1;i++)
		{
			System.out.print(a[i]+",");
		}
		System.out.println();
		String b[]=new String[a.length];
		for(int j=0;j<b.length;j++)
		{
			b[j]=a[(a.length-1)-j];
		}
		a=b;
		
		for(int i=0;i<=a.length-1;i++)
		{
			System.out.print(a[i]+",");
		}
		
	}

}
