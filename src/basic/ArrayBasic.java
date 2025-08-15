package basic;

import java.util.Arrays;
import java.util.Objects;



public class ArrayBasic {

	public static void main(String[] args) {
		
		int a[]=new int[4];
		System.out.println(a[2]);
		
		String b[]=new String[3];
		System.out.println(b[1]);
		
		Object obj[]=new Object[5];	
		obj[0]="Abhijeet";
		obj[1]=10;
		obj[2]=34.5f;
		obj[3]=true;
		System.out.println(obj[4]);
		
		int[] ar = new int[5];
		ar[0] = 200; // 100 
		ar[1]=300; //200
		ar[2] = 400; // 300
		ar[3] = 500; // 400
		ar[4] = 100; // 500
		for(int i=0;i<=ar.length-1;i++)
		{
			System.out.print(ar[i]+" ");
		}
		System.out.println();
		Arrays.sort(ar); //sorting array
		for(int j=0;j<=ar.length-1;j++)
		{
			System.out.print(ar[j]+" ");
		}
		System.out.println();
				
		int c[]= {37,75,352,75453,67,5,3638383};
		int max=c[0];
		
		for(int k=0;k<=c.length-1;k++)
		{
			if(c[k]>max)
			{
				max=c[k];
			}
		}
		System.out.println(max);

	}

}
