package array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;



public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name="India is Great";
		String []a=name.split(" ");
		
		String reveString="";
		
		for(int i=a.length-1;i>=0;i--)
		{
			reveString=reveString+a[i]+" ";
		}
		
		System.out.println(reveString); //Great is India 
		
		
		
		
		
	
		
		
	}

}
